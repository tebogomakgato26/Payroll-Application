package za.ac.cput.domain;

import java.util.Objects;

public class ContactDetails {

    private String cellNo;
    private String homeNo;
    private String email;

    public ContactDetails() {
    }

    public ContactDetails(Builder builder){
        this.cellNo = builder.cellNo;
        this.homeNo = builder.homeNo;
        this.email = builder.email;
    }

    public String getCellNo() {
        return cellNo;
    }

    public String getHomeNo() {
        return homeNo;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ContactDetails that = (ContactDetails) o;
        return Objects.equals(cellNo, that.cellNo) && Objects.equals(homeNo, that.homeNo) && Objects.equals(email, that.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cellNo, homeNo, email);
    }

    @Override
    public String toString() {
        return "ContactDetails{" +
                "cellNo='" + cellNo + '\'' +
                ", homeNo='" + homeNo + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
    public static class Builder{
        private String cellNo;
        private String homeNo;
        private String email;

        public Builder setCellNo(String cellNo){
            this.cellNo = cellNo;
            return this;
        }
        public Builder setHomeNo(String homeNo){
            this.homeNo = homeNo;
            return this;
        }
        public Builder setEmail(String email){
            this.email = email;
            return this;
        }
        public Builder copy(ContactDetails details){
            this.cellNo = details.cellNo;
            this.homeNo = details.homeNo;
            this.email = details.email;
            return this;
        }
        public ContactDetails build(){
            return new ContactDetails(this);
        }

    }
}
