package app.ubu.demorecyclerview.model;

public class Anime {
    private int anime_id;
    private String anime_image;
    private String anime_name;
    private String anime_description;

    public String getDescription() {return anime_description; }
    public void setDescription(String description) {this.anime_description = description;}

    public int getAnime_id() {return anime_id; }
    public void setAnime_id(int anime_id) {this.anime_id = anime_id; }

    public String getAnime_Image() {return anime_image; }
    public void setAnime_Image(String anime_image) {this.anime_image = anime_image; }
    public String getAnime_Name() {return anime_name;}
    public void setAnime_Name(String anime_name) {this.anime_name = anime_name; }

}