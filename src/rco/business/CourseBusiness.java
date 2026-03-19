package rco.business;

import rco.entity.Course;

import java.security.PublicKey;
import java.util.*;

public class CourseBusiness {
    private static List<Course> listCourse;

    private CourseBusiness() {
    }

    public static List<Course> getListCourse(){
        if(listCourse == null){
            listCourse = new ArrayList<>();
        }
        return listCourse;
    }

    public static void displayAll(){
        if(listCourse.isEmpty()){
            System.out.println("Danh sách trống");
            return;
        }

        System.out.println("------------------------------------------------------------------------------------------------");
        System.out.printf("| %-7s | %-20s | %-10s | %-12s | %-20s | %-8s |\n", "ID", "Name", "Credit", "TuitionFee", "Instructor", "Status");
        for(Course course: listCourse){
            course.displayData();
        }
        System.out.println("------------------------------------------------------------------------------------------------");
    }

    public static void addCourse(Scanner sc){
        Course newCourse = Course.inputData(sc);
        for(Course course: listCourse){
            if(course.getCourseId().equals(newCourse.getCourseId())){
                System.out.println("ID khoá học đã bị trùng vui lòng nhập lại");
                return;
            }
        }
        listCourse.add(newCourse);
    }

    public static void updateCourse(String id, Scanner sc){
        for(int i = 0; i < listCourse.size(); i++){
            if(listCourse.get(i).getCourseId().equals(id)){
                System.out.print("Nhập tên khoá học mới: ");
                String newName = sc.nextLine();
                do {
                    if(newName.isBlank()){
                        System.out.println("Tên khoá học không được để trống. Vui lòng nhập lại");
                        System.out.print("Nhập tên khoá học mới: ");
                        newName = sc.nextLine();
                    } else if (newName.length() < 5) {
                        System.out.println("Tên khoá học tối thiểu 5 ký tự. Vui lòng nhập lại");
                        System.out.print("Nhập tên khoá học: ");
                        newName = sc.nextLine();
                    }else {
                        listCourse.get(i).setCourseName(newName);
                        break;
                    }
                }while(true);

                System.out.print("Nhập số tín chỉ mới cho khoá  học: ");
                int newCredit = Integer.parseInt(sc.nextLine());
                do {
                    if(newCredit < 0 || newCredit > 10){
                        System.out.println("Số tín chỉ phải > 0 và < 10. Vui lòng nhập lại");
                        System.out.print("Nhập số tín chỉ mới cho khoá  học: ");
                        newCredit = Integer.parseInt(sc.nextLine());
                    }else {
                        listCourse.get(i).setCredit(newCredit);
                        break;
                    }
                }while(true);

                System.out.print("Nhập học phí mới cho khoá  học: ");
                double newTuitionFee = Double.parseDouble(sc.nextLine());
                do {
                    if(newTuitionFee < 0){
                        System.out.println("Số học phí phải > 0. Vui lòng nhập lại");
                        System.out.print("Nhập học phí mới khoá  học: ");
                        newTuitionFee = Double.parseDouble(sc.nextLine());
                    }else {
                        listCourse.get(i).setTuitionFee(newTuitionFee);
                        break;
                    }
                }while(true);

                System.out.print("Nhập giảng viên phụ trách mới: ");
                String newInstructor = sc.nextLine();
                do {
                    if(newInstructor.isBlank()){
                        System.out.println("Giảng viên không được để trống. Vui lòng nhập lại");
                        System.out.print("Nhập giảng viên phụ trách mới: ");
                        newInstructor = sc.nextLine();
                    }
                    else{
                        listCourse.get(i).setInstructor(newInstructor);
                        break;
                    }
                }while(true);

                System.out.print("Nhập trạng thái mới của khoá học (true: đang mở, false: đã đóng): ");
                boolean newStatus = Boolean.parseBoolean(sc.nextLine());
                listCourse.get(i).setStatus(newStatus);

                System.out.println("Cập nhật thông tin khoá học thành công");
                return;
            }
        }
        System.out.println("Không tìm thấy khoá học cần tìm");
    }

    public static void deleteCourse(String id){
        for(int i = 0; i < listCourse.size(); i++){
            if(listCourse.get(i).getCourseId().equals(id)){
                listCourse.remove(i);
                i--;
                return;
            }
        }
        System.out.println("Không tìm thấy khoá học cần tìm");
    }

    public static void searchByInstructor(String keyword){
        int count = 0;
        for(int i = 0; i < listCourse.size(); i++){
            if(listCourse.get(i).getInstructor().toLowerCase().contains(keyword.toLowerCase())){
                listCourse.get(i).displayData();
                count++;
            }
        }
        if(count == 0){
            System.out.println("Không tìm thấy khoá học nào");
        }else {
            System.out.printf("Tổng số kết quả tìm thấy: %d", count);
        }

    }

    public static void filterActiveCourses(){
        boolean flag = false;
        for(int i = 0; i < listCourse.size(); i++){
            if(listCourse.get(i).isStatus()){
                listCourse.get(i).displayData();
                flag = true;
            }
        }
        if(!flag){
            System.out.println("Không có khoá học nào đang mở");
        }
    }

    public static void sortByFeeDesc (){
        listCourse.sort(Comparator.comparing(Course::getTuitionFee).reversed());
        System.out.println("Đã sắp xếp học phí giảm dần.");
        displayAll();
    }


}
