// Mohammed Mubarak Abdul-Nasir, 22439622, Question 3 - Polymorphism


public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
