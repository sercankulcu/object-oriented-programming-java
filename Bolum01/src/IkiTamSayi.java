import java.util.Scanner;

// Iki Tam Sayi: sozde koddaki siralama algoritmasinin Java karsiligi.
// Sunumdaki iki izleme girdisiyle (4 11 ve 13 11) calisir.
public class IkiTamSayi {

	// Basla ... Bitir
	static void calistir(Scanner tarayici) {
		System.out.print("Birinci tam sayiyi girin: ");
		int birinciTamsayi = tarayici.nextInt();
		System.out.print("Ikinci tam sayiyi girin: ");
		int ikinciTamsayi = tarayici.nextInt();
		if (birinciTamsayi < ikinciTamsayi) {
			System.out.println(birinciTamsayi + " " + ikinciTamsayi);
		} else {
			System.out.println(ikinciTamsayi + " " + birinciTamsayi);
		}
	}

	public static void main(String[] args) {
		calistir(new Scanner("4 11"));   // Birinci tam sayiyi girin: Ikinci tam sayiyi girin: 4 11
		calistir(new Scanner("13 11"));  // Birinci tam sayiyi girin: Ikinci tam sayiyi girin: 11 13
	}
}

/* Beklenen cikti:
Birinci tam sayiyi girin: Ikinci tam sayiyi girin: 4 11
Birinci tam sayiyi girin: Ikinci tam sayiyi girin: 11 13
*/
