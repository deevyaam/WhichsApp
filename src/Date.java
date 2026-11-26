public class Date {
    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public String horoscopeSign() {
        // Implement horoscope sign calculation based on date of birth
        return "Horoscope Sign";
    }

    @Override
    public String toString() {
        return day + "/" + month + "/" + year;
    }
}