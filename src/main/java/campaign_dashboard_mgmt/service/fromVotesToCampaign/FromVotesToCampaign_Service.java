package campaign_dashboard_mgmt.service.fromVotesToCampaign;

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
import campaign_dashboard_mgmt.model.repo.cud.ElecCampVdetailsCUD_Repo;
import campaign_dashboard_mgmt.model.repo.read.ElecCampVdetailsRead_Repo;
import campaign_dashboard_mgmt.model.master.*;

@Service("fromVotesToCampaignServ")
@Scope(value = "prototype", proxyMode = ScopedProxyMode.INTERFACES)
@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
public class FromVotesToCampaign_Service implements I_fromVotesToCampaign_Service 
{
	 private static final Logger logger = LoggerFactory.getLogger(FromVotesToCampaign_Service.class);

	@Autowired
	private	ElecCampMasterCUD_Repo campaignMasterCUDRepo;
	
	@Autowired
	private	ElecCampVdetailsCUD_Repo votingCampaignVedtailsCUDRepo;
	
	@Autowired
	private	ElecCampVdetailsRead_Repo votingCampaignVdetailsReadRepo;	
	
	@Autowired
	private Executor asyncExecutor;

	//@Scheduled(fixedRate = 3000)
//	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void doProcess() 
	{
		logger.info("Starting Vote Scheduler");
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> 
		{
			CopyOnWriteArrayList<ElecCampVdetail> vList = votingCampaignVdetailsReadRepo.getVotesNotSourced();
			if(vList != null)
			{				
			Iterator<ElecCampVdetail> iterator = vList.iterator();
			ElecCampVdetail elecCampVdetail = null;
			Long campaignSeqNo = (long) 0;
			Long votingSeqNo = (long) 0;
			
			while (iterator.hasNext()) 
			{					
			elecCampVdetail = iterator.next(); 	
			campaignSeqNo = elecCampVdetail.getCampaignSeqNo();
			votingSeqNo = elecCampVdetail.getVotingSeqNo();			
			campaignMasterCUDRepo.addVotesToCampaign(campaignSeqNo, 1);
			votingCampaignVedtailsCUDRepo.notifyVoteFlag(votingSeqNo);
			}
			}						
			return;
		}, asyncExecutor);
		return;
	}
}