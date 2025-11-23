public class Main {

    public static void main(String[] args) {

        RecordAlbums album1 = new RecordAlbums();
        album1.setArtistName("Marilyn Manson");
        album1.setAlbumName("Mechanical Animals");

        album1.getSongs().add("The Great Big White World");
        album1.getSongs().add("The Dope Show");
        album1.getSongs().add("Mechanical Animals");
        album1.getSongs().add("Rock Is Dead");
        album1.getSongs().add("Disassociative");
        album1.getSongs().add("The Speed Of Pain");
        album1.getSongs().add("Posthuman");
        album1.getSongs().add("I Want To Disappear");
        album1.getSongs().add("I Don't Like The Drugs (But The Drugs Like Me)");
        album1.getSongs().add("New Model No. 15");
        album1.getSongs().add("User Friendly");
        album1.getSongs().add("Fundamentally Loathsome");
        album1.getSongs().add("The Last Day On Earth");
        album1.getSongs().add("Coma White");


        // Print Artist Name:
        System.out.println("Artist Name: " + album1.getArtistName());

        // Print Album Name:
        System.out.println("Album Name: " + album1.getAlbumName());

        // set current song to "Disassociative"!
        album1.setCurrentSong(4);

        // print current song:
        System.out.println("Current song: " + album1.getCurrentSongName());


        // print next song:
        album1.nextSong();

        // print previous song:
        album1.previousSong();

        // print all songs!
        System.out.println("All songs: \n" + album1.getSongs());


    }

}
