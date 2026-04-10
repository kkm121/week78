public class ZaraBonus {
    public static void main(String[] args) {
        double[][] data = generateEmployeeData(10);
        double[][] updatedData = calculateBonusAndNewSalary(data);
        displayReport(data, updatedData);
    }

    public static double[][] generateEmployeeData(int n) {
        double[][] data = new double[n][2];
        for (int i = 0; i < n; i++) {
            data[i][0] = (Math.random() * 90000) + 10000;
            data[i][1] = (int) (Math.random() * 10);
        }
        return data;
    }

    public static double[][] calculateBonusAndNewSalary(double[][] data) {
        double[][] result = new double[data.length][2];
        for (int i = 0; i < data.length; i++) {
            double oldSalary = data[i][0];
            double years = data[i][1];
            double bonusPercent = years > 5 ? 0.05 : 0.02;
            double bonus = oldSalary * bonusPercent;
            result[i][0] = oldSalary + bonus;
            result[i][1] = bonus;
        }
        return result;
    }

    public static void displayReport(double[][] oldData, double[][] newData) {
        double totalOld = 0, totalNew = 0, totalBonus = 0;
        System.out.println("Emp\tOld Sal\tYears\tBonus\tNew Sal");
        for (int i = 0; i < oldData.length; i++) {
            System.out.printf("%d\t%.2f\t%.0f\t%.2f\t%.2f\n", (i+1), oldData[i][0], oldData[i][1], newData[i][1], newData[i][0]);
            totalOld += oldData[i][0];
            totalNew += newData[i][0];
            totalBonus += newData[i][1];
        }
        System.out.println("-------------------------------------------------");
        System.out.printf("Total\t%.2f\t\t%.2f\t%.2f\n", totalOld, totalBonus, totalNew);
    }
}
