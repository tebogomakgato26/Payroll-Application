package za.ac.cput.domain;

import java.util.Objects;

public class Position {

    private int posCode;
    private String status;
    private String job;

    public Position() {
    }

    public Position(Builder builder) {
        this.posCode = builder.posCode;
        this.status = builder.status;
        this.job = builder.job;
    }

    public int getPosCode() {
        return posCode;
    }

    public String getStatus() {
        return status;
    }

    public String getJob() {
        return job;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return posCode == position.posCode && Objects.equals(status, position.status) && Objects.equals(job, position.job);
    }

    @Override
    public int hashCode() {
        return Objects.hash(posCode, status, job);
    }

    @Override
    public String toString() {
        return "Position{" +
                "posCode=" + posCode +
                ", status='" + status + '\'' +
                ", job='" + job + '\'' +
                '}';
    }

    public static class Builder {
        private int posCode;
        private String status;
        private String job;

        public Builder setPosCode(int posCode) {
            this.posCode = posCode;
            return this;
        }
        public Builder setStatus(String status) {
            this.status = status;
            return this;
        }
        public Builder setJob(String job){
            this.job = job;
            return this;
        }
        public Builder copy(Position pos){
            this.posCode = pos.posCode;
            this.status = pos.status;
            this.job = pos.job;
            return this;
        }
        public Position build(){
            return new Position(this);
        }
    }
}