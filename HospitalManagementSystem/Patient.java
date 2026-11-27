public class Patient extends Person implements Schedulable {
    private String patientId;
    private String condition;

    public Patient(String name, int age, String patientId, String condition) {
        super(name, age);
        this.patientId = patientId;
        this.condition = condition;
    }

    @Override
    public String getDetails() {
        return "Patient: " + name + ", Age: " + age + ", ID: " + patientId + ", Condition: " + condition;
    }

    @Override
    public void schedule(String time) {
        System.out.println("Appointment scheduled for Patient " + name + " at " + time);
    }
}