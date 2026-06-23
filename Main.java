import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        System.out.printf("Hesap Makinesi Programı\n" +
                "Toplama: +\n" +
                "Çıkarma: -\n" +
                "Çarpma: *\n" +
                "Bölme: /\n" +
                "Kök: _\n" +
                "Üs: ^\n" +
                "İşlem: ");
        Scanner scan = new Scanner(System.in);
        CalcDLL calc = new CalcDLL();
        String c = scan.nextLine();
        calc.destring(c);
        calc.depHelp();
        System.out.println("End");
        calc.print();
        //2+(3+((5-2)*(2+1))-2)
        //3+((5-2)*(2+1+1-1))-2
        //3+((5-2)*(2+1))-2
        //2*(2+(3+((5-2)*(2+1))-2))
        //1024_(2*(2+(3+((5-2)*(2+1))-2)))
        //2^(((2*(2+(3+((5-2*4/2)*(2/2*8+1))-2+4)))))
        //-3*-3*-3*-3
        //(-3)*(-2)
        //-2-2-2
        //-2--2
        //2+3*4^2/8-1
        //-(5+2)
        //2.5*4.2
        //16_4_2
        //-27_3
    }
}