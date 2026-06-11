import model.Teacher;
import service.TeacherService;

import java.util.Scanner;

public class main {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        TeacherService teacherService = new TeacherService();

        while (true) {

            System.out.println("\n===== Teacher Management System =====");
            System.out.println("1. Add Teacher");
            System.out.println("2. View Teacher");
            System.out.println("3. Update Teacher");
            System.out.println("4. Delete Teacher");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {

                // ADD TEACHER
                case 1:

                    System.out.print("Enter Teacher Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Subject: ");
                    String subject = scanner.nextLine();

                    System.out.print("Enter Gender: ");
                    String gender = scanner.nextLine();

                    Teacher teacher = new Teacher();
                    teacher.setName(name);
                    teacher.setSubject(subject);
                    teacher.setGender(gender);

                    teacherService.insert(teacher);

                    System.out.println("Teacher added successfully!");
                    break;

                // VIEW TEACHER
                case 2:

                    System.out.print("Enter Teacher ID: ");
                    int teacherId = scanner.nextInt();

                    Teacher foundTeacher = teacherService.getTeacher(teacherId);

                    if (foundTeacher != null) {
                        System.out.println("\nTeacher Details:");
                        System.out.println(foundTeacher);
                    } else {
                        System.out.println("Teacher not found!");
                    }

                    break;

                // UPDATE TEACHER
                case 3:

                    System.out.print("Enter Teacher ID to Update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();

                    System.out.print("Enter New Subject: ");
                    String newSubject = scanner.nextLine();

                    System.out.print("Enter New Gender: ");
                    String newGender = scanner.nextLine();

                    Teacher updateTeacher = new Teacher(
                            updateId,
                            newName,
                            newSubject,
                            newGender
                    );

                    teacherService.updateTeacher(updateTeacher);

                    System.out.println("Teacher updated successfully!");
                    break;

                // DELETE TEACHER
                case 4:

                    System.out.print("Enter Teacher ID to Delete: ");
                    int deleteId = scanner.nextInt();

                    teacherService.deleteTeacher(deleteId);

                    System.out.println("Teacher deleted successfully!");
                    break;

                // EXIT
                case 5:
                    System.out.println("Exiting program...");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }
}