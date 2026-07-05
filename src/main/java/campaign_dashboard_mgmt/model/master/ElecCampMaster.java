package campaign_dashboard_mgmt.model.master;

import java.io.Serializable;
import javax.persistence.*;
import java.sql.Timestamp;

/**
 * The persistent class for the ELEC_CAMP_MASTER database table.
 * 
 */
@Entity
@Table(name = "ELEC_CAMP_MASTER")
public class ElecCampMaster implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CAMPAIGN_SEQUENCE")
	@SequenceGenerator(name = "CAMPAIGN_SEQUENCE", sequenceName = "CAMPAIGN_SEQUENCE", allocationSize = 1)
	@Column(name = "CAMPAIGN_SEQ_NO")
	private Long campaignSeqNo;

	@Column(name = "CAMPAIGN")
	private String campaign;

	@Column(name = "ELECTION_PARTY_SEQ_NO")
	private Long electionPartySeqNo;

	@Column(name = "FROM_DTTM")
	private Timestamp fromDttm;

	@Column(name = "TO_DTTM")
	private Timestamp toDttm;

	@Column(name = "PARENT_CAMPAIGN_SEQ_NO")
	private Long parCampaignSeqNo;

	@Column(name = "VOTE_COUNT")
	private Float voteCount;

	public ElecCampMaster() {
	}

	public Long getCampaignSeqNo() {
		return this.campaignSeqNo;
	}

	public void setCampaignSeqNo(Long campaignSeqNo) {
		this.campaignSeqNo = campaignSeqNo;
	}

	public String getCampaign() {
		return this.campaign;
	}

	public void setCampaign(String campaign) {
		this.campaign = campaign;
	}

	public Long getElectionPartySeqNo() {
		return this.electionPartySeqNo;
	}

	public void setElectionPartySeqNo(Long electionPartySeqNo) {
		this.electionPartySeqNo = electionPartySeqNo;
	}

	public Timestamp getFromDttm() {
		return this.fromDttm;
	}

	public void setFromDttm(Timestamp fromDttm) {
		this.fromDttm = fromDttm;
	}

	public Timestamp getToDttm() {
		return this.toDttm;
	}

	public void setToDttm(Timestamp toDttm) {
		this.toDttm = toDttm;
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

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + (int) (campaignSeqNo ^ (campaignSeqNo >>> 32));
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
		ElecCampMaster other = (ElecCampMaster) obj;
		if (campaignSeqNo != other.campaignSeqNo)
			return false;
		return true;
	}

	public ElecCampMaster(Long campaignSeqNo, String campaign, Long electionPartySeqNo, Timestamp fromDttm,
			Timestamp toDttm, Long parCampaignSeqNo, Float voteCount) {
		super();
		this.campaignSeqNo = campaignSeqNo;
		this.campaign = campaign;
		this.electionPartySeqNo = electionPartySeqNo;
		this.fromDttm = fromDttm;
		this.toDttm = toDttm;
		this.parCampaignSeqNo = parCampaignSeqNo;
		this.voteCount = voteCount;
	}

}