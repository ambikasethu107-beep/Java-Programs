
import java.util.*;

class Patient {
    private int id;
    private String name;
    private int age;

    Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    int getId() {
        return id;
    }

    int getAge() {
        return age;
    }

    void setAge(int age) {
        this.age = age;
    }

    String getName() {
        return name;
    }
}

public class HospitalManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Patient> patients = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            int age = sc.nextInt();

            patients.add(new Patient(id, name, age));
        }

        int search = sc.nextInt();
        int update = sc.nextInt();
        int newAge = sc.nextInt();
        int delete = sc.nextInt();

        boolean found = false;

        // Search Patient
        for (Patient p : patients) {
            if (p.getId() == search) {
                System.out.println("Patient Found: "
                        + p.getId() + " "
                        + p.getName() + " "
                        + p.getAge());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Patient Not Found: " + search);
        }

        // Update Patient Age
        found = false;

        for (Patient p : patients) {
            if (p.getId() == update) {
                p.setAge(newAge);

                System.out.println("Patient Age Updated Successfully");

                found = true;
                break;
            }
        }

        // Remove Patient
        found = false;

        Iterator<Patient> it = patients.iterator();

        while (it.hasNext()) {
            Patient p = it.next();

            if (p.getId() == delete) {
                it.remove();

                System.out.println("Patient Removed Successfully");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Patient Not Found: " + delete);
        }

        // Display Patients
        System.out.println("Final Patient List:");

        for (Patient p : patients) {
            System.out.println(
                p.getId() + " "
                + p.getName() + " "
                + p.getAge()
            );
        }
    }
}
