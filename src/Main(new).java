public class Main{
    Run|Debug
    public Main() {
    }

    public static void main(String[] args) {       
        MusicBox mbox = new MusicBox(songID: "S34TG65", premiumSong: 'Nand', songName: "Raindrops", artist: "Misty", album: "The path less traveled", genre: "Country", recordLabel: "BZEE Music", productionCompany: "Rhythm Divine");
        PlaySongs playsong = new PlaySongs();       
        playsong.playSong(mbox.getSongID(), mbox.getPremiumSong(), ads:1);
    }
}