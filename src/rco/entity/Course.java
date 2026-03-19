package rco.entity;

import java.util.Scanner;

public class Course {
    private String courseId;
    private String courseName;
    private int credit;
    private double tuitionFee;
    private String instructor;
    private boolean status;

    public Course(String courseId, String courseName, int credit, double tuitionFee, String instructor, boolean status) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credit = credit;
        this.tuitionFee = tuitionFee;
        this.instructor = instructor;
        this.status = status;
    }

    public Course() {
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public double getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(double tuitionFee) {
        this.tuitionFee = tuitionFee;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public static Course inputData(Scanner sc){
        String regex = "^CO[0-9]{3}";
        System.out.print("Nhập ID khoá học (CO + 3 số): ");
        String id = sc.nextLine();
        do {
            if(!id.matches(regex)){
                System.out.println("Định dang không hợp lệ vui lòng nhập lại");
                System.out.print("Nhập ID khoá học (CO + 3 số): ");
                id = sc.nextLine();
            }
            else {
                break;
            }
        }while(true);

        System.out.print("Nhập tên khoá học: ");
        String name = sc.nextLine();
        do {
            if(name.isBlank()){
                System.out.println("Tên khoá học không được để trống. Vui lòng nhập lại");
                System.out.print("Nhập tên khoá học: ");
                name = sc.nextLine();
            } else if (name.length() < 5) {
                System.out.println("Tên khoá học tối thiểu 5 ký tự. Vui lòng nhập lại");
                System.out.print("Nhập tên khoá học: ");
                name = sc.nextLine();
            }else {
                break;
            }
        }while(true);

        System.out.print("Nhập số tín chỉ khoá  học: ");
        int credit = Integer.parseInt(sc.nextLine());
        do {
            if(credit < 0 || credit > 10){
                System.out.println("Số tín chỉ phải > 0 và < 10. Vui lòng nhập lại");
                System.out.print("Nhập số tín chỉ khoá  học: ");
                credit = Integer.parseInt(sc.nextLine());
            }else {
                break;
            }
        }while(true);

        System.out.print("Nhập học phí khoá  học: ");
        double tuitionFee = Double.parseDouble(sc.nextLine());
        do {
            if(tuitionFee < 0){
                System.out.println("Số học phí phải > 0. Vui lòng nhập lại");
                System.out.print("Nhập học phí khoá  học: ");
                tuitionFee = Double.parseDouble(sc.nextLine());
            }else {
                break;
            }
        }while(true);

        System.out.print("Nhập giảng viên phụ trách: ");
        String instructor = sc.nextLine();
        do {
            if(instructor.isBlank()){
                System.out.println("Giảng viên không được để trống. Vui lòng nhập lại");
                System.out.print("Nhập giảng viên phụ trách: ");
                instructor = sc.nextLine();
            }
            else{
                break;
            }
        }while(true);

        System.out.print("Nhập trạng thái khoá học (true: đang mở, false: đã đóng): ");
        boolean status = Boolean.parseBoolean(sc.nextLine());

        Course newCourse = new Course(id, name, credit, tuitionFee, instructor, status);
        return newCourse;
    }

    public void displayData(){
        System.out.printf("| %-7s | %-20s | %-10s | %-12s | %-20s | %-8s |\n", courseId, courseName, credit, tuitionFee, instructor, status);
    }

}
