package campaign_dashboard_mgmt.model.master;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

/**
 * The persistent class for the ELEC_CAND_MASTER database table.
 * 
 */
@Entity
@Table(name = "ELEC_CAND_MASTER")
public class ElecCandMaster implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7503083514667473297L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CANDIDATE_SEQUENCE")
	@SequenceGenerator(name = "CANDIDATE_SEQUENCE", sequenceName = "CANDIDATE_SEQUENCE", allocationSize = 1)
	@Column(name = "CANDIDATE_SEQ_NO")
	private Long candidateSeqNo;

	@Column(name = "PARTY_SEQ_NO")
	private Long partySeqNo;

	@Column(name = "CAMPAIGN_SEQ_NO")
	private Long campaignSeqNo;

	@Column(name = "CAMP_POS_SEQ_NO")
	private Long campPoseSeqNo;

	@Column(name = "VOTE_COUNT")
	private Float voteCount;

	public Long getCandidateSeqNo() {
		return candidateSeqNo;
	}

	public void setCandidateSeqNo(Long candidateSeqNo) {
		this.candidateSeqNo = candidateSeqNo;
	}

	public Long getPartySeqNo() {
		return partySeqNo;
	}

	public void setPartySeqNo(Long partySeqNo) {
		this.partySeqNo = partySeqNo;
	}

	public Long getCampaignSeqNo() {
		return campaignSeqNo;
	}

	public void setCampaignSeqNo(Long campaignSeqNo) {
		this.campaignSeqNo = campaignSeqNo;
	}

	public Long getCampPoseSeqNo() {
		return campPoseSeqNo;
	}

	public void setCampPoseSeqNo(Long campPoseSeqNo) {
		this.campPoseSeqNo = campPoseSeqNo;
	}

	public Float getVoteCount() {
		return voteCount;
	}

	public void setVoteCount(Float voteCount) {
		this.voteCount = voteCount;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((candidateSeqNo == null) ? 0 : candidateSeqNo.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ElecCandMaster other = (ElecCandMaster) obj;
		if (candidateSeqNo == null) {
			if (other.candidateSeqNo != null)
				return false;
		} else if (!candidateSeqNo.equals(other.candidateSeqNo))
			return false;
		return true;
	}

	public ElecCandMaster(Long candidateSeqNo, Long partySeqNo, Long campaignSeqNo, Long campPoseSeqNo,
			Float voteCount) {
		super();
		this.candidateSeqNo = candidateSeqNo;
		this.partySeqNo = partySeqNo;
		this.campaignSeqNo = campaignSeqNo;
		this.campPoseSeqNo = campPoseSeqNo;
		this.voteCount = voteCount;
	}

	public ElecCandMaster() {
		super();
	}

}