import java.util.Scanner;

public class Atm {
    public static void main(String[] args) {
        int bakiye = 1000;
        Scanner scanner = new Scanner(System.in);

        System.out.println("ATM'ye Hoş Geldiniz!");
        System.out.println("Mevcut Bakiyeniz: " + bakiye + " TL");
        System.out.println("---------------------");
        System.out.println("1. Para Yatır");
        System.out.print("Lütfen yapmak istediğiniz işlemi seçin (1-2): ");

        int secim = scanner.nextInt();

        
        switch (secim) {
            case 1:
                
                System.out.print("Yatırmak istediğiniz miktar: ");
                
                int yatirilanMiktar = scanner.nextInt();
                bakiye += yatirilanMiktar; 
                System.out.println("Para yatırma işlemi başarılı.");
                break;
            
               case 2:
    
        System.out.print("Çekmek istediğiniz miktar: ");
        int cekilenMiktar = scanner.nextInt();

        if (cekilenMiktar > bakiye) {
        System.out.println("Yetersiz bakiye! İşlem gerçekleştirilemedi.");
        } else {
        bakiye -= cekilenMiktar; 
        System.out.println("Para çekme işlemi başarılı.");
    }
    break;
            default:
              
            System.out.println("Geçersiz bir seçim yaptınız.");
                break;

        }

        System.out.println(" güncel bakiyeniz: " + bakiye + " TL");
        scanner.close();
    }
}
    

