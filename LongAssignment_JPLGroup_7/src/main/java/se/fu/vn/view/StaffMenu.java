package se.fu.vn.view;

import se.fu.vn.controller.BookingManager;
import se.fu.vn.model.Appointment;
import se.fu.vn.model.Staff;

import java.util.List;
import java.util.Scanner;

public class StaffMenu {
    public static void manageStaff(BookingManager bookingManager, Scanner sc) {
        List<Staff> staffs = bookingManager.getAllStaff() ;
        List<Appointment> appointments = bookingManager.getAppointments() ;
        while(true) {
            System.out.println("\n--- Quản lý nhân viên ---");
            System.out.println("1. Thêm nhân viên");
            System.out.println("2. Hiển thị danh sách nhân viên");
            System.out.println("3. Gán nhân viên cho lịch hẹn");
            System.out.println("4. Hiển thị lịch hẹn kèm nhân viên");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            int c;
            try {
                String input = sc.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println(" Vui lòng nhập lựa chọn!");
                    continue;
                }
                c = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(" Vui lòng nhập số hợp lệ!");
                continue;
            }

            if (c == 0) break;

            switch (c) {
                case 1: {
                    int id = staffs.size() + 1;

                    System.out.print("Tên đăng nhập: ");
                    String username = sc.nextLine().trim();
                    if (username.isEmpty()) {
                        System.out.println(" Không được để trống!");
                        break;
                    }

                    System.out.print("Mật khẩu: ");
                    String password = sc.nextLine().trim();
                    if (password.isEmpty()) {
                        System.out.println(" Không được để trống!");
                        break;
                    }

                    System.out.print("Họ tên: ");
                    String fullName = sc.nextLine().trim();
                    System.out.print("Email: ");
                    String email = sc.nextLine().trim();
                    System.out.print("Số điện thoại: ");
                    String phone = sc.nextLine().trim();
                    System.out.print("Chức vụ: ");
                    String position = sc.nextLine().trim();

                    staffs.add(new Staff(id, username, password, fullName, email, phone, position));
                    System.out.println(" Đã thêm nhân viên!");
                    break;
                }
                case 2:
                    if (staffs.isEmpty()) {
                        System.out.println("Chưa có nhân viên nào!");
                    } else {
                        staffs.forEach(System.out::println);
                    }
                    break;

                case 3:
                    if (staffs.isEmpty() || appointments.isEmpty()) {
                        System.out.println("Cần có cả nhân viên và lịch hẹn để gán!");
                        break;
                    }

                    System.out.println("\nDanh sách lịch hẹn:");
                    appointments.forEach(System.out::println);
                    System.out.print("Nhập ID lịch hẹn: ");
                    int appointmentId;
                    try {
                        appointmentId = Integer.parseInt(sc.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("ID không hợp lệ!");
                        break;
                    }

                    System.out.println("\nDanh sách nhân viên:");
                    staffs.forEach(System.out::println);
                    System.out.print("Nhập ID nhân viên: ");
                    int staffId;
                    try {
                        staffId = Integer.parseInt(sc.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("⚠ ID không hợp lệ!");
                        break;
                    }

                    bookingManager.assignStaffToAppointment(appointmentId, staffId);
                    break;

                case 4:
                    if (appointments.isEmpty()) {
                        System.out.println("Chưa có lịch hẹn nào!");
                    } else {
                        for (Appointment a : appointments) {
                            System.out.println(a);
                        }
                    }
                    break;

                default:
                    System.out.println("Sai lựa chọn!");
                    break;
            }
        }
    }
}