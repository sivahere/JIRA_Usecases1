package insurance;

public class InsuranceDomainController {

    private final InsuranceDomain insurance;

    public InsuranceDomainController() {
        this.insurance = new InsuranceDomain();
    }

    public void createPolicy(String policyNumber, String holderName, double premium) {
        insurance.createPolicy(policyNumber, holderName, premium);
    }

    public void showPolicy() {
        insurance.displayPolicy();
    }

    
    public void updatePremium(double newPremium) {
        insurance.updatePremium(newPremium);
    }

    
    public double getYearlyPremium() {
        return insurance.calculateYearlyPremium();
    }

    
    public void cancelPolicy() {
        insurance.cancelPolicy();
    }

    
    public static void main(String[] args) {
        InsuranceDomainController controller = new InsuranceDomainController();

        controller.createPolicy("POL123", "SivaRam", 1500);
        controller.showPolicy();

        controller.updatePremium(1800);
        System.out.println("Yearly Premium: " + controller.getYearlyPremium());

        controller.cancelPolicy();
        controller.showPolicy();
    }
}
