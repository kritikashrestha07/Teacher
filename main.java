import service.TeacherService;
import model.Teacher;


public class main {

    public static void main(String[] args) throws Exception {

        TeacherService teacherService = new TeacherService();

        // CREATE TABLE
        //teacherService.createTable();

        // INSERT
        Teacher teacher = new Teacher(
                2,
                "Ram Sharma",
                "Java",
                "Male"
        );

        teacherService.insert(teacher);

        // GET
        Teacher t = teacherService.getTeacher(1);
        System.out.println(t);

        // UPDATE
//        Teacher updateTeacher = new Teacher(
//                1,
//                "Hari Sharma",
//                "Spring Boot",
//                "Male"
//        );

        //teacherService.updateTeacher(updateTeacher);

        // DELETE
        // teacherService.deleteTeacher(1);
    }
}
