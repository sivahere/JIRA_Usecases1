package insurance;
public class InsuranceDomain {

	
    private String policyNumber;
    private String policyHolderName;
    private double premiumAmount;

    public InsuranceDomain() {
    	
    }

    public InsuranceDomain(String policyNumber, String policyHolderName, double premiumAmount) {
        this.policyNumber = policyNumber;
        this.policyHolderName = policyHolderName;
        this.premiumAmount = premiumAmount;
    }

    public void createPolicy(String policyNumber, String holderName, double premium) {
        this.policyNumber = policyNumber;
        this.policyHolderName = holderName;
        this.premiumAmount = premium;

        System.out.println("Policy created successfully!");
    }
    
    public void displayPolicy() {
        System.out.println("=== POLICY DETAILS ===");
        System.out.println("Policy Number: " + policyNumber);
        System.out.println("Policy Holder: " + policyHolderName);
        System.out.println("Premium Amount: " + premiumAmount);
    }

    
    
    public void updatePremium(double newPremium) {
        this.premiumAmount = newPremium;
        System.out.println("Premium updated to: " + newPremium);
    }

    
    public double calculateYearlyPremium() {
        return premiumAmount * 12;
    }

    
    public void cancelPolicy() {
        this.policyNumber = null;
        this.policyHolderName = null;
        this.premiumAmount = 0;
        System.out.println("Policy cancelled.");
    }
}