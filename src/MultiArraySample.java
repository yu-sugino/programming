public class MultiArraySample {
    public static void main(String[] args) {
        var matrix = new int[10][10];

        for (var i = 0; i < matrix.length; i++) {
            for (var j = 0; j < matrix.length; j++) {
                matrix[i][j] = (i*10 + j + 1)*3;
            }           
        }

        for (var i = 0; i < matrix.length; i++) {
            for (var j = 0; j < matrix[i].length; j++) {
                System.out.printf("%3d ", matrix[i][j]);
            }
            System.out.println();
        }
    }
    
}
