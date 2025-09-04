public class PrisonTest {
     public static void main(String[] args) {
        // 2 objek Prisoner
        Prisoner bubba = new Prisoner();
        bubba.name = "Bubba";
        bubba.height = 2.08;
        bubba.sentence = 4;

        Prisoner twitch = new Prisoner();
        twitch.name = "Twitch";
        twitch.height = 1.73;
        twitch.sentence = 3;
        
        // Menampilkan properti awal
        System.out.println("Bubba: " + bubba.name + ", " + bubba.height + "m, " + bubba.sentence + " years");
        System.out.println("Twitch: " + twitch.name + ", " + twitch.height + "m, " + twitch.sentence + " years");

        // Perbandingan referensi
        System.out.println("Apakah bubba == twitch? " + (bubba == twitch)); 

        // Menyamakan properti twitch dengan bubba
        twitch.name = "Bubba";
        twitch.height = 2.08;
        twitch.sentence = 4;

        System.out.println("Setelah properti disamakan:");
        System.out.println("Apakah bubba == twitch? " + (bubba == twitch));

        // Menyamakan referensi
        bubba = twitch;

        System.out.println("Setelah referensi disamakan:");
        System.out.println("Apakah bubba == twitch? " + (bubba == twitch)); 

        // Uji metode
        bubba.think();
        twitch.think();

        // Uji perubahan properti
        bubba.name = "Twitch";
        System.out.println("Nama bubba: " + bubba.name); 
        System.out.println("Nama twitch: " + twitch.name); 
    }
}

