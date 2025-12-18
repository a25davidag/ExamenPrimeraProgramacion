public class Main {
    public static void main(String[] args) {
        System.out.println("Buena suerte cracks!");
    }



    public static double getPrice(int num, int age){
        int base = num*60;
        if(age >= 50){
            return base*0.60;
        }else if(age >= 35){
            return base*0.80;
        }
        return base;
    }

    public static int getTotalMul(int[] array){
        int mul = 1;
        for (int i = 0; i < array.length; i++) {
            mul *= array[i];
        }
        return mul;
    }

    public static int[] getEvenArray(int[] array){

        int contador = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                contador++;
            }
        }
        int x=0;
        int[] nuevaArray = new int[contador];
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                nuevaArray[x] = array[i];
                x++;
            }
        }
        return nuevaArray;
    }

    public static int[] mergeArrays(int[] array1, int[] array2){
        int n = array1.length;
        int x = array2.length;
        int[] nuevaArray = new int[n+x];
        for (int i = 0; i < n; i++) {
            nuevaArray[i] = array1[i];
        }
        for (int i = 0; i < x; i++) {
            nuevaArray[i+n] = array2[i];
        }
        return nuevaArray;
    }


    public static boolean isPrimeMatrix(int[][] matrix){
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[0].length; j++) {
                    for (int k = 2; k < matrix[i][j]; k++) {
                        if(matrix[i][j] % k == 0){
                            return false;
                        }
                    }
                }
            }
            return true;
        }

    public static int getMaxInvertedDiagonal(int[][] matrix){
        int maxNum =  matrix[0][matrix.length - 1];
        for (int i = 0; i < matrix.length; i++) {
            if(matrix[i][matrix.length - 1 - i] > maxNum){
                maxNum = matrix[i][matrix.length - 1 - i];
            }
        }
        return maxNum;
    }
//
}


