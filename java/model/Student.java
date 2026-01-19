/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Admin
 */
public class Student {
    private String id, Student_code, fullname, gender, dob, email,phone;

    public Student(String id, String Student_code, String fullname, String gender, String dob, String email, String phone) {
        this.id = id;
        this.Student_code = Student_code;
        this.fullname = fullname;
        this.gender = gender;
        this.dob = dob;
        this.email = email;
        this.phone = phone;
    }
    public Student( String Student_code, String fullname, String gender, String dob, String email, String phone) {
        this.Student_code = Student_code;
        this.fullname = fullname;
        this.gender = gender;
        this.dob = dob;
        this.email = email;
        this.phone = phone;
    }
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStudentcode() {
        return Student_code;
    }

    public void setStudentcode(String Student_code) {
        this.Student_code = Student_code;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", Student_code=" + Student_code + ", fullname=" + fullname + ", gender=" + gender + ", dob=" + dob + ", email=" + email + ", phone=" + phone + '}';
    }
    
}
