import java.util.*;

class Matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] mat = new int[n][m];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                mat[i][j] = sc.nextInt();
            }
        }

        System.out.println("Choose Rotation:");
        System.out.println("1 -> 90 Clockwise");
        System.out.println("2 -> 90 Anti-Clockwise");
        System.out.println("3 -> 180 Clockwise");
        System.out.println("4 -> 180 Anti-Clockwise");

        int choice = sc.nextInt();

        switch(choice){

            case 1: 
                for(int i = 0 ; i < n ; i++){
                    for(int j = m-1 ; j >=0 ; j--){
                        System.out.print(mat[j][i]+" ");
                    }
                    System.out.println();
                }
                break;

            case 2: 
                for(int i = n-1 ; i >= 0 ; i--){
                    for(int j = 0 ; j < m ; j++){
                        System.out.print(mat[j][i] + " ");
                    }
                    System.out.println();
                }
                break;

            case 3: 
                for(int i = n-1 ; i >= 0 ; i--){
                    for(int j = m-1 ; j >= 0 ; j--){
                        System.out.print(mat[i][j] + " ");
                    }
                    System.out.println();
                }
                break;

            case 4: 
                for(int i = n-1 ; i >= 0 ; i--){
                    for(int j = m-1 ; j >= 0 ; j--){
                        System.out.print(mat[i][j] + " ");
                    }
                    System.out.println();
                }
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}
