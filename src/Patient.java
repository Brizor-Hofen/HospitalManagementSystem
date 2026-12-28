public class Patient extends Person implements Billable{
    private String diagnosis;
    private double outstandingBalance;

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setDiagnosis(String diagnosis) {
        if(diagnosis != null && !diagnosis.isBlank()){
            this.diagnosis = diagnosis;}
    }

    public void setOutstandingBalance(double balance) {
        if(balance >= 0 && Double.isFinite(balance)){
            this.outstandingBalance = balance;}
    }

    public Patient(){
        super();
        this.diagnosis = "Unknown";
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance){
        super(name, age);
        this.diagnosis = "Unknown";
        this.outstandingBalance = 0;
        setDiagnosis(diagnosis);
        setOutstandingBalance(outstandingBalance);
    }

    public boolean addCharge(double amount){
        if (Double.isFinite(amount) && amount>0){
            outstandingBalance += amount;
            return true;
        }
        else{
            return false;
        }
    }
    public boolean payBill(double amount){
        if (outstandingBalance>=amount && amount>0){
            outstandingBalance -= amount;
            return true;}
        else{
            return false;
        }
    }
    public String getPatientBadge() {
        return "Patient #" + id + " - " + getName() + " (" + diagnosis + ")";
    }

    @Override
    public String displayinfo() {
        return super.displayinfo()+ " " + diagnosis+ " " + outstandingBalance;
    }

    @Override
    public String toString() {
        return super.toString() + " Diagnosis:" + diagnosis + " Outstanding Balance:" + outstandingBalance;
    }
}
