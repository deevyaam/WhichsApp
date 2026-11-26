public class Person {
    private String id;
    private String fName;
    private String lName;
    private Date dob;
    private double height;
    private double weight;

    public Person(String id, String fName, String lName, Date dob, double height, double weight) {
        this.id = id;
        this.fName = fName;
        this.lName = lName;
        this.dob = dob;
        this.height = height;
        this.weight = weight;
    }

    public String getfName() {
        return fName;
    }

    public double calculateBMI() {
        return weight / (height * height);
    }

    @Override
    public String toString() {
        return fName + " " + lName;
    }
}