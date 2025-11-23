/*
    🎵 Lab 2: Create a RecordAlbums Class
    ⏱️ Estimated Time: 30 minutes

    You will build a class to model a music album and navigate through its songs.

    🔧 Properties
    artistName (string)
    albumName (string)
    songs (array/list of strings)
    currentSong (one of the songs)
    🛠️ Methods
    nextSong() → prints the next song
    previousSong() → prints the previous song
    🧩 Getters & Setters
    Create getters and setters for:

    artistName
    albumName
    songs
*/

import java.util.ArrayList;

public class RecordAlbums {

    private String artistName;
    private String albumName;
    private ArrayList<String> songs = new ArrayList<>();
    // public ArrayList<String> songs = new ArrayList<>();
    private int currentSong = 0;

    public ArrayList<String> getSongs() {
        return songs;
    }

    public void setSongs(ArrayList<String> songs) {
        this.songs = songs;
    }

    public RecordAlbums() {
        // Default constructor
    }

//    public RecordAlbums(String artistName, String albumName, ArrayList<String> songs, int currentSong) {
//        this.artistName = artistName;
//        this.albumName = albumName;
//        this.songs = songs;
//        this.currentSong = currentSong;
//    }


    public void setCurrentSong(int currentSong) {
        if (currentSong >= 0 && currentSong < songs.size()) {
            this.currentSong = currentSong;
        } else {
            System.out.println("Invalid song index!");
        }
    }

    public String getCurrentSongName() {
        if (songs.isEmpty()) return "No songs in album";
        return songs.get(currentSong);
    }

    public int getCurrentSong() {
        return currentSong;
    }

    public void nextSong() {
        if (currentSong < songs.size() - 1) {
            System.out.println("Next song: " + songs.get(currentSong + 1));
        } else {
            System.out.println("You are at the last song: " + songs.get(currentSong));
        }
    }


    public void previousSong() {
        if (currentSong > 0) {
            System.out.println("Previous song: " + songs.get(currentSong - 1));
        } else {
            System.out.println("You are at the first song: " + songs.get(currentSong));
        }
    }




    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public String getAlbumName() {
        return albumName;
    }

    public void setAlbumName(String albumName) {
        this.albumName = albumName;
    }


}
