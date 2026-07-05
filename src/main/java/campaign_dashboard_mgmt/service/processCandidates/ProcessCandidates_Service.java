package campaign_dashboard_mgmt.service.processCandidates;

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
import campaign_dashboard_mgmt.model.repo.cud.ElecCandMasterCUD_Repo;
import campaign_dashboard_mgmt.model.repo.read.ElecCampVdetailsRead_Repo;
import campaign_dashboard_mgmt.model.repo.read.ElecCandMasterRead_Repo;
import campaign_dashboard_mgmt.model.master.*;

@Service("processCampaignServ")
@Scope(value = "prototype", proxyMode = ScopedProxyMode.INTERFACES)
@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
public class ProcessCandidates_Service implements I_ProcessCandidates_Service
{
	private static final Logger logger = LoggerFactory.getLogger(ProcessCandidates_Service.class);

	@Autowired
	private ElecCandMasterRead_Repo candMasterReadRepo;
	
	@Autowired
	private ElecCandMasterCUD_Repo candMasterCUDRepo;
		
	@Autowired
	private ElecCampVdetailsRead_Repo votingCampaignVdetailsReadRepo;

	@Autowired
	private Executor asyncExecutor;

	@Scheduled(fixedRate = 3000)
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void doProcess() 
	{
		logger.info("Starting Candidates Scheduler For Campaign");
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
			CopyOnWriteArrayList<ElecCandMaster> cList = candMasterReadRepo.getCandidatesForCampaign((long) 1001);
		
			if (cList != null) 
			{
				Iterator<ElecCandMaster> iterator = cList.iterator();				
				ElecCandMaster elecCandMaster = null;
				Float voteCount = (float) 0;								
				
				while (iterator.hasNext()) 
				{
				elecCandMaster = iterator.next();
				voteCount = votingCampaignVdetailsReadRepo.getVotesForCandidatesPosition(elecCandMaster.getCandidateSeqNo(), elecCandMaster.getCampPoseSeqNo());
				candMasterCUDRepo.updateCandidateVoteCount(elecCandMaster.getCandidateSeqNo(), voteCount);
				}				
			}
			else
			{
				logger.info("Campaigns List Empty");
			}
			return;
		}, asyncExecutor);

		return;
	}

}