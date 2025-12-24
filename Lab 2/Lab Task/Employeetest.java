class Date {
    private int day;
    private int month;
    private int year;

    Date() {
    }

    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}

class Employee {
    private String name;
    private Date dateOfJoining;
    private Date dateOfBirth;

    Employee(String name, Date doj, Date dob) {
        this.name = name;
        this.dateOfJoining = doj;
        this.dateOfBirth = dob;
    }

    public boolean joinedWithinLastFiveYears(int currentYear) {
        return dateOfJoining.getYear() >= currentYear - 5;
    }

    public boolean isAgeLessThan40(int currentYear) {
        int age = currentYear - dateOfBirth.getYear();
        return age < 40;
    }

    public String getName() {
        return name;
    }

    public Date getDateOfJoining() {
        return dateOfJoining;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public static void main(String[] args) {
        Date doj1 = new Date(15, 6, 2010);
        Date dob1 = new Date(12, 3, 1975);
        Employee emp1 = new Employee("Ahmed", doj1, dob1);

        Date doj2 = new Date(1, 1, 2009);
        Date dob2 = new Date(25, 7, 1978);
        Employee emp2 = new Employee("Fatima", doj2, dob2);

        int currentYear = 2012;

        Employee[] employees = {emp1, emp2};

        for (Employee e : employees) {
            System.out.println("Employee: " + e.getName());

            if (e.joinedWithinLastFiveYears(currentYear)) {
                System.out.println("Joined within last 5 years");
            } else {
                System.out.println("Joined more than 5 years ago");
            }

            if (e.isAgeLessThan40(currentYear)) {
                System.out.println("Age less than 40 years");
            } else {
                System.out.println("Age 40 years or more");
            }

            System.out.println();
        }
    }
}
