// Name: REGINALD FIIFI OSEI-BONSU
// Student ID: 22492383
// Question 3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200); // fixed stipend of GHS 1,200
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
