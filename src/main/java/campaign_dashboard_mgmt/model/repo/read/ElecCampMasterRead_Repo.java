package campaign_dashboard_mgmt.model.repo.read;

import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import campaign_dashboard_mgmt.model.master.ElecCampMaster;

@Repository("campaignMasterReadRepo")
public interface ElecCampMasterRead_Repo extends JpaRepository<ElecCampMaster, Long> 
{
	@Query(value = "select * FROM ELEC_CAMP_MASTER WHERE CAMPAIGN_SEQ_NO IN :campaignSeqNos", nativeQuery = true)
	CopyOnWriteArrayList<ElecCampMaster> getSelectCampaignMasters(@Param("campaignSeqNos") CopyOnWriteArrayList<Long> campaignSeqNos);

	@Query(value = "select * FROM ELEC_CAMP_MASTER WHERE ELECTION_PARTY_SEQ_NO = :electionPartySeqNo", nativeQuery = true)
	CopyOnWriteArrayList<ElecCampMaster> getSelectCampaignMastersForPartyElection(@Param("electionPartySeqNo") Long electionPartySeqNo);
	
	@Query(value = "select * FROM ELEC_CAMP_MASTER", nativeQuery = true)
	CopyOnWriteArrayList<ElecCampMaster> getAllCampaignMasters();
	
	@Query(value = "select * FROM ELEC_CAMP_MASTER order by campaign_seq_no",nativeQuery = true)
	Page<ElecCampMaster> getAllCampaignMasters(Pageable pageable);

}