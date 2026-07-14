import java.util.Scanner;

public class sum {
public static void main(String args[]) {
    //  Scanner sc = new Scanner(System.in);
    //  int n = sc.nextInt();
    // // int sum = 0;
    // // for(int i = 0; i <= n; i++){
    // //     sum = sum + i;
    // //     System.out.println(sum);
    //  for( int i=1; i<11; i++ ){
    //     System.out.println(i*n);
    //  }
    int n = 4;
    int m = 5;
    //outer loop
    // for(int i=1; i<=n; i++){
    //     //inner loop
    //     for(int j=1; j<=m; j++){
    //         System.out.print("*");
    //     }
    //     System.out.println();
      //3 Hollow rectangle outer loop
      for(int i = 1; i<=n; i++){
        //inner loop
        for(int j=1; j<=m; j++){
            //cell -> (i,j)
            if(i == 1 || j == 1 || i == n || j == m) {
                System.out.print("*");
            }else{
                System.out.print(" ");
            }
        }
        System.out.println();
        // 4 half Pyramid 
    //     for(int i = 1; i<=n; i++){
    //     //inner loop
    //     for(int j=1; j<=i; j++){
    //         System.out.print("*");
    //     }
    //     System.out.println();
    //   }
    } 
} 
}
    

