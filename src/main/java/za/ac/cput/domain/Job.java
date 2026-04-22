package za.ac.cput.domain;

import java.util.Objects;

public class Job {
    private String title;

    public Job() {
    }
    public Job(Builder builder){
        this.title = builder.title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Job job = (Job) o;
        return Objects.equals(title, job.title);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(title);
    }

    @Override
    public String toString() {
        return "Job{" +
                "title='" + title + '\'' +
                '}';
    }
    public static class Builder{
        private String title;

        public Builder setTitle(String title){
            this.title = title;
            return this;
        }
        public Builder copy(Job job){
            this.title = job.title;
            return this;
        }
        public Job build(){
            return new Job(this);
        }
    }
}
