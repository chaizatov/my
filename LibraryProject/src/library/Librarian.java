package library;

public class Librarian {
    private String name;
    private int experienceYears;
    private double salary;
    private boolean onDuty;

    public Librarian() {
        this.name = "Unknown";
        this.experienceYears = 0;
        this.salary = 0;
        this.onDuty = false;
    }

    public Librarian(String name, int experienceYears, double salary, boolean onDuty) {
        this.name = name;
        setExperienceYears(experienceYears);
        setSalary(salary);
        this.onDuty = onDuty;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        if (experienceYears >= 0) {
            this.experienceYears = experienceYears;
        } else {
            System.out.println("Error: experience cannot be negative. Old value is kept.");
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Error: salary cannot be negative. Old value is kept.");
        }
    }

    public boolean isOnDuty() {
        return onDuty;
    }

    public void setOnDuty(boolean onDuty) {
        this.onDuty = onDuty;
    }


    public String getInfo() {
        String status = onDuty ? "on duty" : "off duty";
        return name + ", " + getExperienceLevel() + " (" + experienceYears + " years), "
                + salary + " KZT, " + status;
    }

    public String getExperienceLevel() {
        if (experienceYears < 2) {
            return "Junior";
        } else if (experienceYears < 5) {
            return "Middle";
        } else {
            return "Senior";
        }
    }

    public void startShift() {
        if (onDuty) {
            System.out.println(name + " is already on duty.");
        } else {
            onDuty = true;
            System.out.println(name + " started the shift.");
        }
    }

    public void endShift() {
        if (onDuty) {
            onDuty = false;
            System.out.println(name + " finished the shift.");
        } else {
            System.out.println(name + " is not on duty now.");
        }
    }
}
