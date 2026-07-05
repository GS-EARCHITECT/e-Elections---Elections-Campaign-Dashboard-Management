package campaign_dashboard_mgmt.model.repo.cud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import campaign_dashboard_mgmt.model.master.ElecCandMaster;

@Repository("candMasterCUDRepo")
public interface ElecCandMasterCUD_Repo extends JpaRepository<ElecCandMaster, Long> 
{
	@Modifying
	@Query(value = "update ELEC_CAND_MASTER set VOTE_COUNT = :voteCount where candidate_seq_no = :candidateSeqNo", nativeQuery = true)
	void updateCandidateVoteCount(@Param("candidateSeqNo") Long candidateSeqNo, @Param("votingCount") Float votingCount);
}