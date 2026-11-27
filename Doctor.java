public class Doctor extends Person implements Schedulable {
    private String doctorId;
    private String specialty;

    public Doctor(String name, int age, String doctorId, String specialty) {
        super(name, age);
        this.doctorId = doctorId;
        this.specialty = specialty;
    }

    @Override
    public String getDetails() {
        return "Doctor: " + name + ", Age: " + age + ", ID: " + doctorId + ", Specialty: " + specialty;
    }

    @Override
    public void schedule(String time) {
        System.out.println("Appointment scheduled for Doctor " + name + " at " + time);
    }
}