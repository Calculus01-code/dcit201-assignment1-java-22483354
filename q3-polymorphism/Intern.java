
/*
 * Name: Ofei Alexander Kwasi
 * Student ID: 22483354
 * Question 3: Polymorphism
 */

public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
