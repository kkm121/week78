public class AdvancedMatrix {
    public static void main(String[] args) {
        double[][] m2 = {{1, 2}, {3, 4}};
        double[][] m3 = {{1, 2, 3}, {0, 1, 4}, {5, 6, 0}};

        System.out.println("2x2 Determinant: " + determinant2x2(m2));
        System.out.println("3x3 Determinant: " + determinant3x3(m3));

        System.out.println("2x2 Inverse:");
        displayMatrix(inverse2x2(m2));

        System.out.println("3x3 Inverse:");
        displayMatrix(inverse3x3(m3));
    }

    public static double[][] transpose(double[][] m) {
        int r = m.length, c = m[0].length;
        double[][] res = new double[c][r];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                res[j][i] = m[i][j];
            }
        }
        return res;
    }

    public static double determinant2x2(double[][] m) {
        return (m[0][0] * m[1][1]) - (m[0][1] * m[1][0]);
    }

    public static double determinant3x3(double[][] m) {
        return m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
             - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
             + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
    }

    public static double[][] inverse2x2(double[][] m) {
        double det = determinant2x2(m);
        if (det == 0) {
            return null;
        }
        return new double[][]{
            {m[1][1] / det, -m[0][1] / det},
            {-m[1][0] / det, m[0][0] / det}
        };
    }

    public static double[][] inverse3x3(double[][] m) {
        double det = determinant3x3(m);
        if (det == 0) {
            return null;
        }
        double[][] inv = new double[3][3];
        inv[0][0] = (m[1][1] * m[2][2] - m[1][2] * m[2][1]) / det;
        inv[0][1] = (m[0][2] * m[2][1] - m[0][1] * m[2][2]) / det;
        inv[0][2] = (m[0][1] * m[1][2] - m[0][2] * m[1][1]) / det;
        inv[1][0] = (m[1][2] * m[2][0] - m[1][0] * m[2][2]) / det;
        inv[1][1] = (m[0][0] * m[2][2] - m[0][2] * m[2][0]) / det;
        inv[1][2] = (m[1][0] * m[0][2] - m[0][0] * m[1][2]) / det;
        inv[2][0] = (m[1][0] * m[2][1] - m[1][1] * m[2][0]) / det;
        inv[2][1] = (m[2][0] * m[0][1] - m[0][0] * m[2][1]) / det;
        inv[2][2] = (m[0][0] * m[1][1] - m[1][0] * m[0][1]) / det;
        return inv;
    }

    public static void displayMatrix(double[][] m) {
        if (m == null) {
            System.out.println("Inverse does not exist");
            return;
        }
        for (double[] row : m) {
            for (double x : row) {
                System.out.printf("%.2f ", x);
            }
            System.out.println();
        }
    }
}
