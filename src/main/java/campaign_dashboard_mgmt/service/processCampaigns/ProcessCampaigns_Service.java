package campaign_dashboard_mgmt.service.processCampaigns;

import java.util.Iterator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import campaign_dashboard_mgmt.model.repo.cud.ElecCampMasterCUD_Repo;
import campaign_dashboard_mgmt.model.repo.read.ElecCampMasterRead_Repo;
import oracle.net.aso.e;
import campaign_dashboard_mgmt.model.master.*;
import campaign_dashboard_mgmt.model.dto.*;

@Service("processCampaignServ")
//@Scope(value = "prototype", proxyMode = ScopedProxyMode.INTERFACES)
//@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
public class ProcessCampaigns_Service implements I_ProcessCampaigns_Service {
	private static final Logger logger = LoggerFactory.getLogger(ProcessCampaigns_Service.class);

	@Autowired
	private ElecCampMasterRead_Repo campaignMasterReadRepo;
	
	@Autowired
	private ElecCampMasterCUD_Repo campaignMasterCUDRepo;

	@Autowired
	private Executor asyncExecutor;

	@Scheduled(fixedRate = 3000)
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void doProcess() {
		logger.info("Starting Campaign Scheduler");
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
			CopyOnWriteArrayList<ElecCampMaster> cList = campaignMasterReadRepo.getAllCampaignMasters();
			if (cList != null) 
			{
				Boolean loopFlag = true;
				Iterator<ElecCampMaster_DTO> iterator = null;
				Iterator<ElecCampMaster_DTO> iterator_seekparent = null;
				ElecCampMaster_DTO elecCampMaster_DTO = null;
				ElecCampMaster_DTO parElecCampMaster_DTO = null;
				Long parCampaignSeqNo = (long) 0;
				Float voteCount = (float) 0;
				Float parVoteCount = (float) 0;
				CopyOnWriteArrayList<ElecCampMaster_DTO> cDTOs = new CopyOnWriteArrayList<ElecCampMaster_DTO>();
				cDTOs = cList != null ? this.getElecCampMasterDtos(cList) : null;
				logger.info("DTOS Size  : "+cDTOs.size());

				while (loopFlag) 
				{
					loopFlag = false;
					iterator = cDTOs.iterator();

					while (iterator.hasNext()) 
					{
						elecCampMaster_DTO = iterator.next();

						if (!elecCampMaster_DTO.getVoteCountFlag()) 
						{
							//logger.info("camp seq no : " + elecCampMaster_DTO.getCampaignSeqNo()+"par camp seq no : " + elecCampMaster_DTO.getParCampaignSeqNo()+"count flag : "+ elecCampMaster_DTO.getVoteCountFlag()+"count : " + elecCampMaster_DTO.getVoteCount());
							voteCount = elecCampMaster_DTO.getVoteCount();
							loopFlag = true;
							parCampaignSeqNo = elecCampMaster_DTO.getParCampaignSeqNo();
							elecCampMaster_DTO.setVoteCountFlag(true);
							iterator_seekparent = cDTOs.iterator();

							//logger.info("------ checking parent for camp seq no : " + elecCampMaster_DTO.getCampaignSeqNo()+" -- par camp seq no : " + elecCampMaster_DTO.getParCampaignSeqNo());
							while (iterator_seekparent.hasNext()) 
							{
								parElecCampMaster_DTO = iterator_seekparent.next();								
								if(parCampaignSeqNo != null && parElecCampMaster_DTO.getCampaignSeqNo() != null)
								{
								if (parCampaignSeqNo.equals(parElecCampMaster_DTO.getCampaignSeqNo())) 
								{								
									parVoteCount = parElecCampMaster_DTO.getVoteCount();
								//	logger.info("found parent for camp seq no : " + elecCampMaster_DTO.getCampaignSeqNo()+" -- par camp seq no : " + elecCampMaster_DTO.getParCampaignSeqNo());
									parElecCampMaster_DTO.setVoteCount(parVoteCount + voteCount);
								}
								}
							}
						}
					}
				}
				
				logger.info("------------------ List Start ------ ");
				
				iterator = cDTOs.iterator();

				while (iterator.hasNext()) 
				{
				elecCampMaster_DTO = iterator.next();
				campaignMasterCUDRepo.updVotesCount(elecCampMaster_DTO.getCampaignSeqNo(), elecCampMaster_DTO.getVoteCount());	
				}
				logger.info("------------------ List End ------ ");
			}
			else
			{
				logger.info("Campaigns List Empty");
			}
			return;
		}, asyncExecutor);

		return;
	}

	private CopyOnWriteArrayList<ElecCampMaster_DTO> getElecCampMasterDtos(
			CopyOnWriteArrayList<ElecCampMaster> cPdetails) {
		ElecCampMaster_DTO cDTO = null;
		CopyOnWriteArrayList<ElecCampMaster_DTO> cDTOs = new CopyOnWriteArrayList<ElecCampMaster_DTO>();

		for (int i = 0; i < cPdetails.size(); i++) {
			cDTO = this.getElecCampMaster_DTO(cPdetails.get(i));
			cDTOs.add(cDTO);
		}
		return cDTOs;
	}

	private ElecCampMaster_DTO getElecCampMaster_DTO(ElecCampMaster cMaster) {
		ElecCampMaster_DTO cDTO = null;
		cDTO = new ElecCampMaster_DTO();
		cDTO.setCampaignSeqNo(cMaster.getCampaignSeqNo());
		cDTO.setParCampaignSeqNo(cMaster.getParCampaignSeqNo());
		cDTO.setVoteCount(cMaster.getVoteCount());
		cDTO.setVoteCountFlag(false);
		return cDTO;
	}

}