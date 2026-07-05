package campaign_dashboard_mgmt.model.dto;

import java.io.Serializable;

public class ElecCandMaster_DTO implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -6126481809290021019L;
	private Long candidateSeqNo;
	private Long partySeqNo;
	private Long campaignSeqNo;
	private Long campPoseSeqNo;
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

	public ElecCandMaster_DTO(Long candidateSeqNo, Long partySeqNo, Long campaignSeqNo, Long campPoseSeqNo,
			Float voteCount) {
		super();
		this.candidateSeqNo = candidateSeqNo;
		this.partySeqNo = partySeqNo;
		this.campaignSeqNo = campaignSeqNo;
		this.campPoseSeqNo = campPoseSeqNo;
		this.voteCount = voteCount;
	}

	public ElecCandMaster_DTO() {
		super();
	}

}