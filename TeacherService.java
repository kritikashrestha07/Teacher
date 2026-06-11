package service;

import db.DbConnection;
import model.Teacher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
public class TeacherService {

    public void createDatabase() throws Exception {

        Connection connection = DbConnection.getConnection();

        String sql = "create database teacher_management";

        Statement statement = connection.createStatement();

        boolean execute = statement.execute(sql);

        System.out.println(execute);
    }

    public void createTable() throws Exception {

        String sql = "create table teacher(id int,name varchar(50),subject varchar(50),gender varchar(50))";
        Connection connection = DbConnection.getConnection();
        Statement statement = connection.createStatement();
        statement.execute(sql);
        System.out.println("Table created successfully");
    }

    public void insert(Teacher teacher) throws Exception {

        Connection conn = DbConnection.getConnection();

        String sql = "insert into teacher values(?,?,?,?)";

        PreparedStatement preparedStatement = conn.prepareStatement(sql);

        preparedStatement.setInt(1, teacher.getId());
        preparedStatement.setString(2, teacher.getName());
        preparedStatement.setString(3, teacher.getSubject());
        preparedStatement.setString(4, teacher.getGender());

        int i = preparedStatement.executeUpdate();

        System.out.println("Inserted " + i + " rows into database");
    }

    public Teacher getTeacher(int id) throws Exception {

        Connection conn = DbConnection.getConnection();

        String sql = "select * from teacher where id=?";

        PreparedStatement preparedStatement = conn.prepareStatement(sql);

        preparedStatement.setInt(1, id);

        ResultSet resultSet = preparedStatement.executeQuery();

        while (resultSet.next()) {

            Teacher teacher = new Teacher();

            teacher.setId(resultSet.getInt("id"));
            teacher.setName(resultSet.getString("name"));
            teacher.setSubject(resultSet.getString("subject"));
            teacher.setGender(resultSet.getString("gender"));

            return teacher;
        }

        return null;
    }

    public void deleteTeacher(int id) throws Exception {

        Connection connection = DbConnection.getConnection();

        String sql = "delete from teacher where id=?";

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        preparedStatement.setInt(1, id);

        int i = preparedStatement.executeUpdate();

        System.out.println("Deleted " + i + " rows from database");
    }

    public void updateTeacher(Teacher teacher) throws Exception {

        String sql = "update teacher set name=?,subject=?,gender=? where id=?";

        Connection connection = DbConnection.getConnection();

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        preparedStatement.setString(1, teacher.getName());
        preparedStatement.setString(2, teacher.getSubject());
        preparedStatement.setString(3, teacher.getGender());
        preparedStatement.setInt(4, teacher.getId());

        int i = preparedStatement.executeUpdate();

        System.out.println("Updated " + i + " rows into database");
    }
}