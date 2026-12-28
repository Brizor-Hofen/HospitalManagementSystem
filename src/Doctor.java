public class Doctor extends Person{
    private String Specialization;
    private double salary;

    public String getSpecialization() {
        return Specialization;
    }

    public double getSalary() {
        return salary;
    }

    public void setSpecialization(String specialization) {
        if(specialization != null && !specialization.isBlank()){
            this.Specialization = specialization;}
    }

    public void setSalary(double salary) {
        if(salary >= 0 && Double.isFinite(salary)){
            this.salary = salary;}
    }

    public Doctor(){
        super();
        Specialization = "Unknown";
        salary = 0.0;
    }
    public Doctor(String name, int age, String Specialization, double salary) {
        super(name, age);
        this.Specialization = "Unknown";
        this.salary = 0;
        setSpecialization(Specialization);
        setSalary(salary);
    }
    String getDepartmentSummary() {
        return "Dr. " + getName() + " [ID: " + id + "] - " + Specialization;
    }

    @Override
    public String displayinfo() {
        return super.displayinfo()+ " " + Specialization+ " " + salary;
    }

    @Override
    public String toString() {
        return super.toString() + " Specialization:" + Specialization + " Salary:" + salary;
    }
}
