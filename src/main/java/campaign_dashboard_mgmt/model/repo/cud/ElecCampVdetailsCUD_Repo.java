package campaign_dashboard_mgmt.model.repo.cud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import campaign_dashboard_mgmt.model.master.ElecCampVdetail;

@Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.READ_COMMITTED)
@Repository("votingCampaignVedtailsCUDRepo")
public interface ElecCampVdetailsCUD_Repo extends JpaRepository<ElecCampVdetail, Long> 
{
	@Modifying
	@Query(value = "update ELEC_CAMP_VDETAILS set VOTE_FLAG = 'Y' where voting_seq_no = :votingSeqNo", nativeQuery = true)
	void notifyVoteFlag(@Param("votingSeqNo") Long votingSeqNo);
	
	@Modifying
	@Query(value = "update ELEC_CAMP_VDETAILS set VOTE_FLAG = 'N' where voting_seq_no = :votingSeqNo", nativeQuery = true)
	void denotifyVoteFlag(@Param("votingSeqNo") Long votingSeqNo);
}