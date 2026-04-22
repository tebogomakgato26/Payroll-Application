package za.ac.cput.domain;

import java.util.List;
import java.util.Objects;

public class Employee {

    private String empNo;
    private String name;
    private String empType;
    private String nationality;
    private Position position;
    private ContactDetails contactDetails;
    private Address address;
    private List<Identity> identities;

    public Employee() {
    }
    public Employee (Builder builder){
        this.empNo = builder.empNo;
        this.name = builder.name;
        this.empType = builder.empType;
        this.nationality = builder.nationality;
        this.position = builder.position;
        this.contactDetails = builder.contactDetails;
        this.address = builder.address;
        this.identities = builder.identities;
    }

    public String getEmpNo() {
        return empNo;
    }

    public String getName() {
        return name;
    }

    public List<Identity> getIdentities() {
        return identities;
    }

    public String getEmpType() {
        return empType;
    }

    public String getNationality() {
        return nationality;
    }

    public Position getPosition() {
        return position;
    }

    public ContactDetails getContactDetails() {
        return contactDetails;
    }

    public Address getAddress() {
        return address;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(empNo, employee.empNo) && Objects.equals(name, employee.name) && Objects.equals(empType, employee.empType) && Objects.equals(nationality, employee.nationality) && Objects.equals(position, employee.position) && Objects.equals(contactDetails, employee.contactDetails) && Objects.equals(address, employee.address) && Objects.equals(identities, employee.identities);
    }

    @Override
    public int hashCode() {
        return Objects.hash(empNo, name, empType, nationality, position, contactDetails, address, identities);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empNo='" + empNo + '\'' +
                ", name='" + name + '\'' +
                ", empType='" + empType + '\'' +
                ", nationality='" + nationality + '\'' +
                ", position=" + position +
                ", contactDetails=" + contactDetails +
                ", address=" + address +
                ", identities=" + identities +
                '}';
    }

    public static class Builder{
        private String empNo;
        private String name;
        private String empType;
        private String nationality;
        private Position position;
        private ContactDetails contactDetails;
        private Address address;
        private List<Identity> identities;

        public Builder setEmpNo(String empNo){
            this.empNo = empNo;
            return this;
        }
        public Builder setIdentities(List<Identity> identities){
            this.identities = identities;
            return this;
        }
        public Builder setName(String name){
            this.name = name;
            return this;
        }
        public Builder setEmpType(String empType){
            this.empType = empType;
            return this;
        }
        public Builder setNationality(String nationality){
            this.nationality = nationality;
            return this;
        }
        public Builder setPosition(Position position){
            this.position = position;
            return this;
        }
        public Builder setContactDetails(ContactDetails contactDetails){
            this.contactDetails =contactDetails;
            return this;
        }
        public Builder setAddress(Address address){
            this.address = address;
            return this;
        }
        public Builder copy(Employee emp){
            this.empNo = emp.empNo;
            this.name = emp.name;
            this.empType = emp.empType;
            this.nationality = emp.nationality;
            this.position = emp.position;
            this.contactDetails = emp.contactDetails;
            this.address = emp.address;
            this.identities = emp.identities;
            return this;
        }
        public Employee build(){
            return new Employee(this);
        }
    }
}
