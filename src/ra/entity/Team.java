package ra.entity;

import java.util.Scanner;

public class Team {
    private String teamId;
    private String teamName;
    private int memberCount;
    private double averageWeight;
    public Team() {
    }

    public Team(String teamId, String teamName, int memberCount, double averageWeight) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.memberCount = memberCount;
        this.averageWeight = averageWeight;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }

    public double getAverageWeight() {
        return averageWeight;
    }

    public void setAverageWeight(double averageWeight) {
        this.averageWeight = averageWeight;
    }

    public void inputData(Scanner scanner) {
        this.teamId = inputNonBlank(scanner, "Nhập mã đội thi: ");
        this.teamName = inputNonBlank(scanner, "Nhập tên lớp/đội thi: ");
        this.memberCount = inputMemberCount(scanner);
        this.averageWeight = inputAverageWeight(scanner);
    }

    public void displayData() {
        System.out.printf(
                "| %-10s | %-30s | %-15d | %-20.2f |%n",
                this.teamId,
                this.teamName,
                this.memberCount,
                this.averageWeight
        );
    }

    public static void printHeader() {
        System.out.println("------------------------------------------------------------------------------------------");
        System.out.printf(
                "| %-10s | %-30s | %-15s | %-20s |%n",
                "Mã đội",
                "Tên đội",
                "Số thành viên",
                "Cân nặng trung bình"
        );
        System.out.println("------------------------------------------------------------------------------------------");
    }

    public static void printFooter() {
        System.out.println("------------------------------------------------------------------------------------------");
    }

    public static String inputNonBlank(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.err.println("Dữ liệu không được để trống, vui lòng nhập lại.");
        }
    }

    public static int inputMemberCount(Scanner scanner) {
        while (true) {
            int value = inputInt(scanner, "Nhập số lượng thành viên (>= 10): ");
            if (value >= 10) {
                return value;
            }
            System.err.println("Số lượng thành viên phải từ 10 trở lên.");
        }
    }

    public static double inputAverageWeight(Scanner scanner) {
        while (true) {
            double value = inputDouble(scanner, "Nhập cân nặng trung bình (> 0): ");
            if (value > 0) {
                return value;
            }
            System.err.println("Cân nặng trung bình phải lớn hơn không 0.");
        }
    }

    public static int inputInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.err.println("Gía trị không hợp lệ. Vui lòng nhập số nguyên.");
            }
        }
    }

    public static double inputDouble(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();
            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException exception) {
                System.err.println("Gía trị không hợp lệ. Vui lòng nhập số thực.");
            }
        }
    }
}
