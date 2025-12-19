/// /TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
/// / click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TestMatrix {
    public static void main(String[] args) {
        Matrix newMatrix0 = new SimpleMatrix(4, 2);
        System.out.println(newMatrix0.toString());
        System.out.println("NumCols:" + newMatrix0.getNumCols());
        System.out.println("NumRows:" + newMatrix0.getNumRows());
        newMatrix0.set(newMatrix0.getNumRows() - 1, newMatrix0.getNumCols() - 1, 3);
        newMatrix0.set(0, 0, 9);
        System.out.println("[0][0] = " + newMatrix0.get(0, 0));
        System.out.println("[last][last] = " + newMatrix0.get(newMatrix0.getNumRows() - 1, newMatrix0.getNumCols() - 1));
        MatrixUtils.printMatrix(newMatrix0);

        System.out.println("");
        System.out.println("");
        System.out.println("");

        Matrix newMatrix1 = new SimpleMatrix(newMatrix0.transpose());
        System.out.println(newMatrix1.toString());
        System.out.println("NumCols:" + newMatrix1.getNumCols());
        System.out.println("NumRows:" + newMatrix1.getNumRows());
        newMatrix1.set(newMatrix1.getNumRows() - 1, newMatrix1.getNumCols() - 1, 3);
        newMatrix0.set(0, 0, 9);
        System.out.println("[0][0] = " + newMatrix1.get(0, 0));
        System.out.println("[last][last] = " + newMatrix1.get(newMatrix1.getNumRows() - 1, newMatrix1.getNumCols() - 1));
        MatrixUtils.printMatrix(newMatrix1);

        System.out.println("");
        System.out.println("");
        System.out.println("");

        double[][] mat = new double[3][5];
        Matrix newMatrix2 = new SimpleMatrix(mat);
        System.out.println(newMatrix2.toString());
        System.out.println("NumCols:" + newMatrix2.getNumCols());
        System.out.println("NumRows:" + newMatrix2.getNumRows());
        newMatrix2.set(newMatrix2.getNumRows() - 1, newMatrix2.getNumCols() - 1, 3);
        newMatrix2.set(0, 0, 9);
        System.out.println("[0][0] = " + newMatrix2.get(0, 0));
        System.out.println("[last][last] = " + newMatrix2.get(newMatrix2.getNumRows() - 1, newMatrix2.getNumCols() - 1));
        MatrixUtils.printMatrix(newMatrix2);

        Matrix newMatrix3 = new SimpleMatrix(newMatrix2);
        Matrix newMatrix4 = new SimpleMatrix(2,3);



        System.out.println("");
        System.out.println("");
        System.out.println("");

        System.out.println(newMatrix0.equals(newMatrix1));
        System.out.println(newMatrix1.equals(newMatrix2));
        System.out.println(newMatrix2.equals(newMatrix0));
        System.out.println(newMatrix2.equals(newMatrix3));


        System.out.println("");
        System.out.println("");
        System.out.println("");


        Matrix newMatrix5 = new SimpleMatrix(MatrixOperations.multiply(newMatrix0,newMatrix4));
        System.out.println(newMatrix5.toString());
        System.out.println("NumCols:" + newMatrix5.getNumCols());
        System.out.println("NumRows:" + newMatrix5.getNumRows());
        newMatrix5.set(newMatrix5.getNumRows() - 1, newMatrix5.getNumCols() - 1, 3);
        newMatrix5.set(0, 0, 9);
        System.out.println("[0][0] = " + newMatrix5.get(0, 0));
        System.out.println("[last][last] = " + newMatrix5.get(newMatrix5.getNumRows() - 1, newMatrix5.getNumCols() - 1));
        MatrixUtils.printMatrix(newMatrix5);

    }
}