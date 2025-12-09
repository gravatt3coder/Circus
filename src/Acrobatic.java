public class Acrobatic extends Person {
    private String job;

    public Acrobatic(String name, int age, int yearsWorked, String job) { // constructor
        super(name, age, yearsWorked);
        this.job = job;
    }

    public String getJob() { // getter
        return job;
    }

    @Override
    public String toString() {
        return "Name: " + getName() + "\n"
                + "Age: " + getAge() + "\n"
                + "Years Worked: " + getYearsWorked() + "\n"
                + "Job: " + job;
    }
}
