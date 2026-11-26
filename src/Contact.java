public class Contact extends Person {
    private String addressType;
    private String mobile;
    private String email;
    private String street;
    private String city;
    private String country;
    private String postalCode;

    public Contact(String id, String fName, String lName, Date dob, double height, double weight, String addressType, String mobile, String email, String street, String city, String country, String postalCode) {
        super(id, fName, lName, dob, height, weight);
        this.addressType = addressType;
        this.mobile = mobile;
        this.email = email;
        this.street = street;
        this.city = city;
        this.country = country;
        this.postalCode = postalCode;
    }

    public String getPostalAdd() {
        return street + ", " + city + ", " + country + " - " + postalCode;
    }

    @Override
    public String toString() {
        return super.toString() + " (" + mobile + ")";
    }
}