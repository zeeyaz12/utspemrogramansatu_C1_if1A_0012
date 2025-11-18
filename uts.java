import java.util.Scanner;
public class uts{
    public static void main(String[] args) {

    Scanner ns = new Scanner(System.in);
        
        double gajiP, Trans, tunjanganM,biayaKes;

        System.out.println("masukkan gaji pokok: ");
        gajiP = ns.nextDouble();
        System.out.println("Masukkan tunjangan tranportas: ");
        Trans = ns.nextDouble();
        System.out.println("Masukkan tunjanga makam");
        tunjanganM = ns.nextDouble();

        System.out.print("Menghitung biaya kesehatan");
        biayaKes = ( gajiP ) / 0.01;

        double gajiBulan;
        System.out.print("Total gaji karyawan");
        gajiBulan = ( biayaKes + Trans + tunjanganM );

        String pilihan;
        System.out.print("masukkan pilihan: ");
         System.out.print("1.Hitung gaji per bulan");
         System.out.print("2.Hitung gaji per tahun");

         switch (pilihan)
            case 1:

            if(gajiBulan < 5000000 ){
            System.out.println("Pendapatan rendah");    
            } else if(gajiBulan < 100000000 ){
             System.out.println("Pendapatan sedang");
            }else {
                System.out.println("pendapatan besar");
            }
            case 2:
            if(gajiBulan < 5000000 ){
            System.out.println("Pendapatan rendah");    
            } else if(gajiBulan < 100000000 ){
             System.out.println("Pendapatan sedang");
            }else {
                System.out.println("pendapatan besar");
            }

            }

    

            }
            
         
            default:
                break;
    


        

    }
}

