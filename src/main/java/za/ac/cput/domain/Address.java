package za.ac.cput.domain;

import java.util.Objects;

public class Address {

    private String street;
    private String postal;

    public Address() {

    }
    public Address(Builder builder){
        this.street = builder.street;
        this.postal = builder.postal;
    }

    public String getStreet() {
        return street;
    }

    public String getPostal() {
        return postal;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return Objects.equals(street, address.street) && Objects.equals(postal, address.postal);
    }

    @Override
    public int hashCode() {
        return Objects.hash(street, postal);
    }

    @Override
    public String toString() {
        return "Address{" +
                "street='" + street + '\'' +
                ", postal='" + postal + '\'' +
                '}';
    }
    public static class Builder{
        private String street;
        private String postal;

        public Builder setStreet(String street){
            this.street = street;
            return this;
        }
        public Builder setPostal(String postal){
            this.postal = postal;
            return this;
        }
        public Builder copy(Address address){
            this.street = address.street;
            this.postal = address.postal;
            return this;
        }
        public Address build(){
            return new Address(this);
        }
    }
}
