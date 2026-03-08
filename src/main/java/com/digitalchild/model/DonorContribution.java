package com.digitalchild.model;

public class DonorContribution {
    private int id;
    private String donorName;
    private String donorType;
    private String contributionType;
    private String amountOrDescription;
    private String contributionDate;
    private String purpose;

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public String getDonorType() {
        return donorType;
    }

    public void setDonorType(String donorType) {
        this.donorType = donorType;
    }

    public String getContributionType() {
        return contributionType;
    }

    public void setContributionType(String contributionType) {
        this.contributionType = contributionType;
    }

    public String getAmountOrDescription() {
        return amountOrDescription;
    }

    public void setAmountOrDescription(String amountOrDescription) {
        this.amountOrDescription = amountOrDescription;
    }

    public String getContributionDate() {
        return contributionDate;
    }

    public void setContributionDate(String contributionDate) {
        this.contributionDate = contributionDate;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }
}
