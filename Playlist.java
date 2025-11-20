import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
 
public class Playlist {

    private String name;

    private List<String> tracks;
    public Playlist(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom de la playlist ne peut pas être vide.");
        }

        this.name = name;
        this.tracks = new ArrayList<>();
    }
 
    public void addTrack(String track) {
        if (track == null || track.isBlank()) {
            throw new IllegalArgumentException("Le nom du morceau ne peut pas être vide.");
        }

        tracks.add(track);
    }
 
    public int size() {
        return tracks.size();
    }

 
    public List<String> getTracks() {
        // return List.copyOf(tracks);

        // Solution 2 : liste non modifiable
        return Collections.unmodifiableList(tracks);
    }
}
class main {
    public static void main(String[] arg){
        Playlist p = new Playlist("Mes hits");
        p.addTrack("Believer");
        p.addTrack("Shape of You");

        System.out.println(p.size());       
        System.out.println(p.getTracks()); 
    }
    
} 


 
    

