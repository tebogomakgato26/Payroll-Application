package za.ac.cput.domain;

import java.util.Objects;

public class Identity {

    private String type;
    private int value;

    public Identity() {
    }
    public Identity(Builder builder){
        this.type = builder.type;
        this.value = builder.value;
    }

    public String getType() {
        return type;
    }

    public int getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Identity identity = (Identity) o;
        return value == identity.value && Objects.equals(type, identity.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, value);
    }

    @Override
    public String toString() {
        return "Identity{" +
                "type='" + type + '\'' +
                ", value=" + value +
                '}';
    }
    public static class Builder{
        private String type;
        private int value;

        public Builder setType(String type){
            this.type = type;
            return this;
        }
        public Builder setValue(int value){
            this.value = value;
            return this;
        }
        public Builder copy(Identity identity){
            this.type = identity.type;
            this.value = identity.value;
            return this;
        }
        public Identity build(){
            return new Identity(this);
        }
    }
}
