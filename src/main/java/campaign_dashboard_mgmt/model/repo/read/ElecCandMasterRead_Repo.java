package campaign_dashboard_mgmt.model.repo.read;

import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import campaign_dashboard_mgmt.model.master.ElecCandMaster;

@Repository("candMasterReadRepo")
public interface ElecCandMasterRead_Repo extends JpaRepository<ElecCandMaster, Long> 
{
	@Query(value = "select * FROM ELEC_CAND_MASTER WHERE candidate_seq_no IN :candSeqNos", nativeQuery = true)
	CopyOnWriteArrayList<ElecCandMaster> getSelectCandidates(@Param("candSeqNos") CopyOnWriteArrayList<Long> candSeqNos);

	@Query(value = "select * FROM ELEC_CAND_MASTER WHERE campaign_seq_no = :campSeqNo", nativeQuery = true)
	CopyOnWriteArrayList<ElecCandMaster> getCandidatesForCampaign(@Param("campSeqNo") Long campSeqNo);
	
	@Query(value = "select * FROM ELEC_CAND_MASTER WHERE CAMP_POS_SEQ_NO = :posSeqNo", nativeQuery = true)
	CopyOnWriteArrayList<ElecCandMaster> getCandidatesForPosition(@Param("posSeqNo") Long posSeqNo);
	
	@Query(value = "select * FROM ELEC_CAND_MASTER", nativeQuery = true)
	CopyOnWriteArrayList<ElecCandMaster> getAllCandidates();
	
	@Query(value = "select * FROM ELEC_CAND_MASTER order by candidate_seq_no ", nativeQuery = true)
	Page<ElecCandMaster> getAllCandidates(Pageable pageable);

}