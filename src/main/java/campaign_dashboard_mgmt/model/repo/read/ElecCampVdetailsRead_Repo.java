package campaign_dashboard_mgmt.model.repo.read;

import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import campaign_dashboard_mgmt.model.master.ElecCampVdetail;

@Repository("votingCampaignVdetailsReadRepo")
public interface ElecCampVdetailsRead_Repo extends JpaRepository<ElecCampVdetail, Long> 
{
	@Query(value = "select * from  ELEC_CAMP_VDETAILS where VOTE_FLAG IS NULL or upper(VOTE_FLAG) <> 'Y'", nativeQuery = true)
	CopyOnWriteArrayList<ElecCampVdetail> getVotesNotSourced();	
	
	@Query(value = "select coalesce(count(*),0) from ELEC_CAMP_VDETAILS where camp_pos_seq_no = :candidateSeqNo and candidate_seq_no = :positionSeqNo", nativeQuery = true)
	Float getVotesForCandidatesPosition(@Param("candidateSeqNo") Long candidateSeqNo, @Param("positionSeqNo") Long positionSeqNo);
}