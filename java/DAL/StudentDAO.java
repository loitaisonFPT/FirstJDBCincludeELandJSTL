/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAL;

import java.util.List;
import model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author Admin
 */
public class StudentDAO extends DBcontext{
    private final String GET_STUDENT_SQL = "select * from STUDENT";
    private final String DELETE_STUDENT_SQL = "DELETE FROM STUDENT\n" +
                                              "WHERE id = ?";
    private final String INSERT_STUDENT_SQL =
                                                "INSERT INTO Student (Student_code, fullname, gender, dob, email, phone) " +
                                                "VALUES (?, ?, ?, ?, ?, ?)";
    private final String UPDATE_STUDENT_SQL =
    "UPDATE Student SET fullname=?, gender=?, dob=?, email=?, phone=? WHERE id=?";

    public List<Student> getListStudent(){
        List<Student> res = new ArrayList<>();
        try {
            PreparedStatement stm = c.prepareStatement(GET_STUDENT_SQL);
            ResultSet rs = stm.executeQuery();
            while(rs.next()){
                Student newstudent = new Student(rs.getString("id"),
                                          rs.getString("Student_code"),
                                             rs.getString("fullname"),
                                               rs.getString("gender"),
                                                 rs.getString("dob"),
                                               rs.getString("email"),
                                               rs.getString("phone"));
                res.add(newstudent);
            }
        } catch (Exception e) {
            return null;
        }
        return res;
    }
    public Student getStudentbyID(String id){
        List<Student> res = getListStudent();
        for (Student re : res) {
            if(id.equals(re.getId())){
                return re;
            }
        }
        return null;
    }
    public void deleteSTD(String id){
        try {
            PreparedStatement stm = c.prepareStatement(DELETE_STUDENT_SQL);
            stm.setString(1, id);
            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error SQL");
        }
    }
    public void updateStudent(Student std) {
        try {
            PreparedStatement stm = c.prepareStatement(UPDATE_STUDENT_SQL);
            stm.setString(1, std.getFullname());
            stm.setString(2, std.getGender());
            stm.setString(3, std.getDob());
            stm.setString(4, std.getEmail());
            stm.setString(5, std.getPhone());
            stm.setString(6, std.getId());
            stm.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addStudent(Student newstd) {
        try {
            PreparedStatement stm = c.prepareStatement(INSERT_STUDENT_SQL);
            //Student_code, fullname, gender, dob, email, phone
            stm.setString(1, newstd.getStudentcode());
            stm.setString(2, newstd.getFullname());
            stm.setString(3, newstd.getGender());
            stm.setString(4, newstd.getDob()); // dob là VARCHAR
            stm.setString(5, newstd.getEmail());
            stm.setString(6, newstd.getPhone());
            stm.executeUpdate();
        } catch (SQLException ex) {
        }
    }
    public static void main(String[] args) {
        StudentDAO NEWS = new StudentDAO();
        List<Student> rest = NEWS.getListStudent();
        for (Student student : rest) {
            System.out.println(student.toString());
        }
    }
}
