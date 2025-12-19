public class MatrixOperations {

    // Task 3.9
    // 'm1' and 'm2' are not null. The number of columns of m1 equals the number of rows of m2.
    // Returns m1*m2
    public static Matrix multiply(Matrix m1, Matrix m2) {
        Matrix ans = null;
        // ---------------write your code BELOW this line only! ------------------
        if (m1 == null || m2 == null || m1.getNumCols() != m2.getNumRows())
            throw new IllegalArgumentException("Matrix M1 or Matrix M2 is null or undefined for multiplication ");
        ans = new SimpleMatrix(m1.getNumRows(), m2.getNumCols());
        for (int i = 0; i < ans.getNumRows(); i = i + 1) {
            for (int j = 0; j < ans.getNumCols(); j = j + 1) {
                double num = 0;
                for (int k = 0; k < m1.getNumCols(); k = k + 1) {
                    num = num + (m1.get(i, k) * m2.get(k, j));
                }
            }
        }
        // ---------------write your code ABOVE this line only! ------------------
        return ans;
    }

}
