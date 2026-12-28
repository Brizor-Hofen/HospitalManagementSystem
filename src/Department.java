public class Department{
    private String DepartmentName;
    private Doctor[] doctors;

    public Department(String DepartmentName, Doctor[] doctors){
        if (DepartmentName != null && !DepartmentName.isBlank()) {
            this.DepartmentName = DepartmentName;
        } else {
            this.DepartmentName = "Unknown";
        }
        this.doctors = doctors;
    }
    public String displayinfo() {
        String info = "Department: " + DepartmentName;
        if (doctors != null) {
            for (int i = 0; i < doctors.length; i++) {
                if (doctors[i] != null) {
                    info += "\n  - " + doctors[i].getDepartmentSummary();}}}
        return info;
    }

}
