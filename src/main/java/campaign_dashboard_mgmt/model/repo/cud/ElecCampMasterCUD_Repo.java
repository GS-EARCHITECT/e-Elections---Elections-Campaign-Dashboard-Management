package campaign_dashboard_mgmt.model.repo.cud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import campaign_dashboard_mgmt.model.master.ElecCampMaster;

@Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.READ_COMMITTED)
@Repository("campaignMasterCUDRepo")
public interface ElecCampMasterCUD_Repo extends JpaRepository<ElecCampMaster, Long> 
{
	@Modifying
	@Query(value = "update ELEC_CAMP_MASTER set VOTE_COUNT = VOTE_COUNT + :votes where campaign_seq_no = :campaignSeqNo", nativeQuery = true)
	int addVotesToCampaign(@Param("campaignSeqNo") Long campaignSeqNo, @Param("votes") Integer votes);
	
	@Modifying
	@Query(value = "update ELEC_CAMP_MASTER set VOTE_COUNT = VOTE_COUNT - :votes where campaign_seq_no = :campaignSeqNo", nativeQuery = true)
	int subVotesFromCampaign(@Param("campaignSeqNo") Long campaignSeqNo, @Param("votes") Integer votes);
	
	@Modifying
	@Query(value = "update ELEC_CAMP_MASTER set VOTE_COUNT = :votes where campaign_seq_no = :campaignSeqNo", nativeQuery = true)
	int updVotesCount(@Param("campaignSeqNo") Long campaignSeqNo, @Param("votes") Float votes);

}