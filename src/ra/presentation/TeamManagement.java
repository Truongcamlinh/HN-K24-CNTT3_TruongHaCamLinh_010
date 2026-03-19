package ra.presentation;

import ra.business.TeamBusiness;
import ra.entity.Team;

import java.util.Scanner;

public class TeamManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TeamBusiness teamBusiness = TeamBusiness.getInstance();

        while (true) {
            showMenu();
            int choice = Team.inputInt(scanner, "Nhập lựa chọn của bạn: ");
            switch (choice) {
                case 1:
                    teamBusiness.displayTeams();
                    break;
                case 2:
                    teamBusiness.addTeams(scanner);
                    break;
                case 3:
                    teamBusiness.updateTeam(scanner);
                    break;
                case 4:
                    teamBusiness.deleteTeam(scanner);
                    break;
                case 5:
                    teamBusiness.searchTeams(scanner);
                    break;
                case 6:
                    teamBusiness.displayChampionCandidates();
                    break;
                case 7:
                    teamBusiness.sortByAverageWeightDesc();
                    break;
                case 8:
                    System.out.println("Đang thoát chương trình.");
                    scanner.close();
                    return;
                default:
                    System.err.println("Lựa chọn không hợp lệ. Vui lòng nhập từ 1 đến 8.");
            }
        }
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("*********************** QUAN LY DOI THI KEO CO ***********************");
        System.out.println("1. Hiển thị danh sách đội thi");
        System.out.println("2. Thêm mới đội thi");
        System.out.println("3. Cập nhập thông thi đội thi theo mã đội");
        System.out.println("4. Xoá đội thi theo mã đội");
        System.out.println("5. Tìm kiếm đội thi theo mã đội hoặc tên");
        System.out.println("6. Tìm ứng cử viên vô định dựa trên cân nặng trung bình");
        System.out.println("7. Sắp xếp danh sách đội thi theo cân nặng trung bình");
        System.out.println("8. Thoát");
    }
}
