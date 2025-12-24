class Address {
    private String street;
    private String house;
    private String city;
    private String code;

    Address() {
    }

    Address(String street, String house, String city, String code) {
        this.street = street;
        this.house = house;
        this.city = city;
        this.code = code;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getHouse() {
        return house;
    }

    public void setHouse(String house) {
        this.house = house;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}

class Person {
    private String name;
    private Address address;

    Person() {
    }

    Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public static void main(String[] args) {
        Address addr = new Address("Sahebzada Scheme Street No 1", "House 1", "Quetta", "87300");
        Person p = new Person("Jalil Ahmed", addr);

        System.out.println("Name: " + p.getName());
        System.out.println("Street: " + p.getAddress().getStreet());
        System.out.println("House: " + p.getAddress().getHouse());
        System.out.println("City: " + p.getAddress().getCity());
        System.out.println("Code: " + p.getAddress().getCode());
    }
}
