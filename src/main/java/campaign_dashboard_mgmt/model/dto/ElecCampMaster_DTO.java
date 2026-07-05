package campaign_dashboard_mgmt.model.dto;

import java.io.Serializable;

public class ElecCampMaster_DTO implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 221269499988483288L;

	private Long campaignSeqNo;
	private Long parCampaignSeqNo;
	private Float voteCount;
	private Boolean voteCountFlag;

	public Long getCampaignSeqNo() {
		return campaignSeqNo;
	}

	public void setCampaignSeqNo(Long campaignSeqNo) {
		this.campaignSeqNo = campaignSeqNo;
	}

	public Long getParCampaignSeqNo() {
		return parCampaignSeqNo;
	}

	public void setParCampaignSeqNo(Long parCampaignSeqNo) {
		this.parCampaignSeqNo = parCampaignSeqNo;
	}

	public Float getVoteCount() {
		return voteCount;
	}

	public void setVoteCount(Float voteCount) {
		this.voteCount = voteCount;
	}

	public Boolean getVoteCountFlag() {
		return voteCountFlag;
	}

	public void setVoteCountFlag(Boolean voteCountFlag) {
		this.voteCountFlag = voteCountFlag;
	}

	public ElecCampMaster_DTO(Long campaignSeqNo, Long parCampaignSeqNo, Float voteCount, Boolean voteCountFlag) {
		super();
		this.campaignSeqNo = campaignSeqNo;
		this.parCampaignSeqNo = parCampaignSeqNo;
		this.voteCount = voteCount;
		this.voteCountFlag = voteCountFlag;
	}

	public ElecCampMaster_DTO() {
		super();
	}

}