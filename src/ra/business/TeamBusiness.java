package ra.business;

import ra.entity.Team;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class TeamBusiness {
    private static final double CHAMPION_WEIGHT_THRESHOLD = 60.0;
    private static final TeamBusiness INSTANCE = new TeamBusiness();
    private final List<Team> teams;

    private TeamBusiness() {
        this.teams = new ArrayList<Team>();
    }
    public static TeamBusiness getInstance() {
        return INSTANCE;
    }
    public void displayTeams() {
        if (teams.isEmpty()) {
            System.err.println("Danh sách đang trống.");
            return;
        }
        printTeamTable(teams);
    }

    public void addTeams(Scanner scanner) {
        boolean continueAdding = true;
        while (continueAdding) {
            Team team = new Team();
            team.setTeamId(inputUniqueTeamId(scanner));
            team.setTeamName(Team.inputNonBlank(scanner, "Nhập tên lớp/đội thi: "));
            team.setMemberCount(Team.inputMemberCount(scanner));
            team.setAverageWeight(Team.inputAverageWeight(scanner));
            teams.add(team);
            System.out.println("Thêm mới thành công.");
            continueAdding = askToContinue(scanner, "Bạn có muốn thêm tiếp không? (Y/N): ");
        }
    }

    public void updateTeam(Scanner scanner) {
        Optional<Team> optionalTeam = findTeamByIdPrompt(scanner);
        if (!optionalTeam.isPresent()) {
            System.err.println("Mã đội thi không tồn tại trong hệ thống.");
            return;
        }

        Team team = optionalTeam.get();
        boolean updating = true;
        while (updating) {
            showUpdateMenu(team);
            int choice = Team.inputInt(scanner, "Nhập lựa chọn của bạn: ");
            switch (choice) {
                case 1:
                    team.setTeamName(Team.inputNonBlank(scanner, "Nhập tên đội mới: "));
                    System.out.println("Cập nhập tên đội thành công.");
                    break;
                case 2:
                    team.setMemberCount(Team.inputMemberCount(scanner));
                    System.out.println("Cập nhập số lượng thành viên thành công.");
                    break;
                case 3:
                    team.setAverageWeight(Team.inputAverageWeight(scanner));
                    System.out.println("Cập nhập cân nặng trung bình thành công.");
                    break;
                case 4:
                    team.setTeamName(Team.inputNonBlank(scanner, "Nhập tên đội mới: "));
                    team.setMemberCount(Team.inputMemberCount(scanner));
                    team.setAverageWeight(Team.inputAverageWeight(scanner));
                    System.out.println("Cập nhập thông tin đội thành công.");
                    break;
                case 5:
                    updating = false;
                    break;
                default:
                    System.err.println("Lựa chọn không hợp lệ. Vui lòng nhập lại.");
            }
        }
    }

    public void deleteTeam(Scanner scanner) {
        String teamId = Team.inputNonBlank(scanner, "Nhập mã đội thi cần xoá: ");
        int oldSize = teams.size();
        teams.removeIf(team -> team.getTeamId().equalsIgnoreCase(teamId));
        if (oldSize == teams.size()) {
            System.err.println("Mã đội thị không tồn tại trong hệ thống.");
            return;
        }
        System.out.println("Xoá đội thi thành công.");
    }

    public void searchTeams(Scanner scanner) {
        if (teams.isEmpty()) {
            System.err.println("Danh sách đội thi trống.");
            return;
        }
        String keyword = Team.inputNonBlank(scanner, "Nhập mã đội hoặc tên đội cần tìm: ");
        String normalizedKeyword = keyword.toLowerCase();
        List<Team> result = teams.stream().filter(team -> team.getTeamId().equalsIgnoreCase(keyword) || team.getTeamName().toLowerCase().contains(normalizedKeyword)).collect(Collectors.toList());
        if (result.isEmpty()) {
            System.err.println("Không tìm thấy đội phù hợp.");
            return;
        }
        printTeamTable(result);
        System.out.printf("Tổng số đội thi tìm thấy: %d%n", result.size());
    }

    public void sortByAverageWeightDesc() {
        if (teams.isEmpty()) {
            System.err.println("Danh sách đội thi trống.");
            return;
        }

        teams.sort(Comparator.comparingDouble(Team::getAverageWeight).reversed());
        System.out.println("Danh sách đội thi sau khi sắp xếp giảm dần theo cân nặng trung bình:");
        printTeamTable(teams);
    }

    public void displayChampionCandidates() {
        if (teams.isEmpty()) {
            System.err.println("Danh sách đội thi đang trống");
            return;
        }
        List<Team> result = teams.stream().filter(team -> team.getAverageWeight() >= CHAMPION_WEIGHT_THRESHOLD).sorted(Comparator.comparingDouble(Team::getAverageWeight).reversed()).collect(Collectors.toList());
        if (result.isEmpty()) {
            System.err.printf(
                    "Không có đội thi nào đặt ngưỡng ứng cử viên vô địch (>= %.1f kg).%n", CHAMPION_WEIGHT_THRESHOLD
            );
            return;
        }

        System.out.printf("Danh sách ứng cử viên vô địch (>= %.1f kg):%n", CHAMPION_WEIGHT_THRESHOLD);
        printTeamTable(result);
    }

    private Optional<Team> findTeamByIdPrompt(Scanner scanner) {
        String teamId = Team.inputNonBlank(scanner, "Nhập mã đội thi: ");
        return teams.stream().filter(team -> team.getTeamId().equalsIgnoreCase(teamId)).findFirst();
    }

    private String inputUniqueTeamId(Scanner scanner) {
        while (true) {
            String teamId = Team.inputNonBlank(scanner, "Nhập mã đội thi: ");
            if (teams.stream().noneMatch(team -> team.getTeamId().equalsIgnoreCase(teamId))) {
                return teamId;
            }
            System.err.println("Mã đội thi đã tồn tại. Vui lòng nhập lại");
        }
    }

    private boolean askToContinue(Scanner scanner, String message) {
        while (true) {
            String answer = Team.inputNonBlank(scanner, message);
            if ("Y".equalsIgnoreCase(answer)) {
                return true;
            }
            if ("N".equalsIgnoreCase(answer)) {
                return false;
            }
            System.err.println("Chỉ được nhập Y và N.");
        }
    }

    private void printTeamTable(List<Team> teamList) {
        Team.printHeader();
        teamList.forEach(Team::displayData);
        Team.printFooter();
    }

    private void showUpdateMenu(Team team) {
        System.out.printf("Đang cập nhập thong tin: %s - %s%n", team.getTeamId(), team.getTeamName());
        System.out.println("1. Cập nhập tên đội");
        System.out.println("2. Cập nhập số lượng thành viên");
        System.out.println("3. Cập nhập cân nặng trung bình");
        System.out.println("4. Cập nhập toàn bộ thông tin(trừ mã đội)");
        System.out.println("5. Quay lại menu chính");
    }
}
