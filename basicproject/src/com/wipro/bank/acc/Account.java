package com.wipro.bank.acc;

public abstract class Account {
    protected int tenure;
    protected float principle;
    protected float rateOfInterest;

    public void setInterest(int age, String gender) {
        if (gender == null) {
            return;
        }

        if (gender.equalsIgnoreCase("male")) {
            if (age < 60) {
                this.rateOfInterest = 9.8f;
            } else {
                this.rateOfInterest = 10.5f;
            }
        } else if (gender.equalsIgnoreCase("female")) {
            if (age < 58) {
                this.rateOfInterest = 10.2f;
            } else {
                this.rateOfInterest = 10.8f;
            }
        }
    }

    public float calculateMaturityAmount(float totalPrincipleDeposited, float maturityInterest) {
        return totalPrincipleDeposited + maturityInterest;
    }

    public abstract float calculateInterest();

    public abstract float calculateAmountDeposited();
}
