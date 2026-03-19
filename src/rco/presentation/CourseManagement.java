package rco.presentation;

import rco.business.CourseBusiness;
import rco.entity.Course;

import java.util.List;
import java.util.Scanner;

public class CourseManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Course> listCourse = CourseBusiness.getListCourse();
        int choice;
        do {
            System.out.print("""
                ****************QUẢN LÝ KHOÁ HỌC****************
                1. Hiển thị danh sách toàn bộ khoá học
                2. Thêm mới khoá học
                3. Cập nhật thông tin khoá học theo mã
                4. Xóa khoá học theo mã
                5. Tìm kiếm khoá học theo tên giảng viên
                6. Lọc khoá học đang mở
                7. Sắp xếp khoá học theo học phí giảm dần
                8. Thoát
           
                """);
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    CourseBusiness.displayAll();
                    break;
                case 2:
                    CourseBusiness.addCourse(sc);
                    break;
                case 3:
                    System.out.print("Nhập vào ID cần sửa: ");
                    String id = sc.nextLine();
                    CourseBusiness.updateCourse(id, sc);
                    break;
                case 4:
                    System.out.print("Nhập vào ID cần xoá: ");
                    String idDelete = sc.nextLine();
                    CourseBusiness.deleteCourse(idDelete);
                    break;
                case 5:
                    System.out.print("Nhập tên giảng viên: ");
                    String keyword = sc.nextLine();
                    CourseBusiness.searchByInstructor(keyword);
                    break;
                case 6:
                    CourseBusiness.filterActiveCourses();
                    break;
                case 7:
                    CourseBusiness.sortByFeeDesc();
                    break;
                case 8:
                    break;
            }
        }while(choice != 8);
    }
}
