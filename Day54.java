import java.util.Scanner;

public class Day54 {
    public static void main(String[] args) {
       Scanner n = new Scanner(System.in);
        System.out.print("masukkan angka\t:");
        int m = n.nextInt();
        
        int i = 0;
        while (i <= m){
            i++;
            if (i == 2){
                continue;
            }
            System.out.println("angka ke "+ i);
           
        }
        
    }
    
}
