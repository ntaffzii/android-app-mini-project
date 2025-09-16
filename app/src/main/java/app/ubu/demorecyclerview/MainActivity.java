package app.ubu.demorecyclerview;
;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.ArrayList;
import java.util.List;

import app.ubu.demorecyclerview.model.Anime;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private RecyclerView.Adapter mAdapter;
    private RecyclerView.LayoutManager layoutManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = (RecyclerView) findViewById(R.id.my_recycler_view);
        recyclerView.setHasFixedSize(true);
        layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        // เก็บ Anime 2 อย่างไว้ใน ArrayList<Anime> ชื่อว่า animes
        //
        List<Anime> animes = new ArrayList<Anime>();
        Anime anime = new Anime();
        anime.setAnime_id(1);
        anime.setAnime_Name("โกคู");
        anime.setAnime_Image("https://cdn.pixabay.com/photo/2024/07/24/11/50/ai-generated-8917889_1280.jpg");
        anime.setDescription("Dragon Ball");
        animes.add(anime);

        Anime anime1 = new Anime();
        anime1.setAnime_id(2);
        anime1.setAnime_Name("คาฟก้า");
        anime1.setAnime_Image("https://i.pinimg.com/1200x/15/a4/71/15a4712f91fe55cb8794c42648b683a2.jpg");
        anime1.setDescription("Kaiju No 8");
        animes.add(anime1);

        Anime anime2 = new Anime();
        anime2.setAnime_id(3);
        anime2.setAnime_Name("ริน");
        anime2.setAnime_Image("https://static.wikia.nocookie.net/aonoexorcist/images/f/f7/Rin_PP.png/revision/latest/scale-to-width-down/300?cb=20160112020018");
        anime2.setDescription("Blue Exorcist");
        animes.add(anime2);

        Anime anime3 = new Anime();
        anime3.setAnime_id(4);
        anime3.setAnime_Name("ลูลูช");
        anime3.setAnime_Image("https://i.pinimg.com/736x/67/a4/c5/67a4c56d3833ff5a78ecef3d3fe50341.jpg");
        anime3.setDescription("Code Geass");
        animes.add(anime3);

        Anime anime4 = new Anime();
        anime4.setAnime_id(5);
        anime4.setAnime_Name("ทันจิโร่");
        anime4.setAnime_Image("https://i.pinimg.com/736x/fb/6c/70/fb6c70673edc0c64f9f816696d97b57f.jpg");
        anime4.setDescription("Kimetsu No Yaiba");
        animes.add(anime4);

        Anime anime5 = new Anime();
        anime5.setAnime_id(6);
        anime5.setAnime_Name("ชาโดว์");
        anime5.setAnime_Image("https://i.pinimg.com/736x/47/b7/1d/47b71dba96005f3b1ebff7a781f3d981.jpg");
        anime5.setDescription("Eminence Shadow");
        animes.add(anime5);

//        Anime anime6 = new Anime();
//        anime6.setAnime_id(7);
//        anime6.setAnime_Name("จินอูแมว");
//        anime6.setAnime_Image("https://i.pinimg.com/originals/e8/13/07/e813077b1102e0f510d65d69a1ce2945.gif");
//        anime6.setDescription("Solo Leveling CAT");
//        animes.add(anime6);
//
//        Anime anime7 = new Anime();
//        anime7.setAnime_id(8);
//        anime7.setAnime_Name("ซาสึเกะแมว");
//        anime7.setAnime_Image("https://i.pinimg.com/736x/94/30/15/9430151b6ba2e9d30767246b58fcc3af.jpg");
//        anime7.setDescription("Naruto CAT");
//        animes.add(anime7);

        // ส่ง animes ไปให้ MyAdapter
        //
        MyAdapter adapter = new MyAdapter(animes, this); // this คือ Context ได้
        recyclerView.setAdapter(adapter);
    }
}
