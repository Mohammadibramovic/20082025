import java.util.Scanner;


public class percabanganSwitchCase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("masukan nama lampu");
        String lampu = input.next();

        switch (lampu) {
            case "merah":
                System.out.println("anda harus berhenti");
                break;
            case "kuning":
                System.out.println("anda harus siap siap");
                break;
            case "hijau":
                System.out.println("anda harus jalan");
                break;
            default:
            System.out.println("ketikan anda salah");
                break;
        }
    
      
    }
}
