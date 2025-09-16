/*
    https://www.vogella.com/tutorials/AndroidRecyclerView/article.html
    https://tutorialwing.com/android-glide-library-tutorial-example/
 */

package app.ubu.demorecyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.bumptech.glide.Glide;
// import com.squareup.picasso.Picasso;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import app.ubu.demorecyclerview.model.Anime;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.ViewHolder> {

    // ประกาศ global variables เพื่อใช้งาน
    //
    private List<Anime> values;
    private Context context;    // หมายถึง MainActivity context ที่ส่งมาตอนเรียกใช้ MyAdapter

    // constructor ของ MyAdapter ทำหน้าที่นำค่าที่ได้รับมาตอนถูกสร้างที่ MainActivity มาเก็บไว้ที่ global variables
    //
    public MyAdapter(List<Anime> values, Context context) {
        this.values = values;
        this.context = context;
    }

    // ********
    // INNER class ViewHolder extends RecyclerView.ViewHolder คือชิ้นส่วนแต่ละอันที่จะแสดงข้อมูลอาหาร 1 อย่าง
    //
    public class ViewHolder extends RecyclerView.ViewHolder {

        public ImageView imgView;
        public TextView txtHeader;
        public TextView txtFooter;
        public View layout;

        public ViewHolder(View v) {
            super(v);
            layout = v;
            imgView = (ImageView) v.findViewById(R.id.icon);
            txtHeader = (TextView) v.findViewById(R.id.firstLine);
            txtFooter = (TextView) v.findViewById(R.id.secondLine);
        }
    }

    // Create new views (invoked by the layout manager)
    @Override
    public MyAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        // create a new view
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View v = inflater.inflate(R.layout.row_layout, parent, false);
        // set the view's size, margins, paddings and layout parameters
        ViewHolder vh = new ViewHolder(v);
        return vh;
    }

    // เมื่อมีการ bind ViewHolder เข้ากับ RecyclerView ให้กำหนดค่าที่ ImageView และ 2 TextView เป็นภาพ ชื่อ และราคาอาหาร
    // Replace the contents of a view (invoked by the layout manager)
    @Override
    public void onBindViewHolder(ViewHolder holder, final int position) {

        final Anime anime = values.get(position);
        holder.txtHeader.setText(anime.getAnime_id() + ". " + anime.getAnime_Name());
        holder.txtFooter.setText("เรื่อง " + anime.getDescription());

        //ใช้ Glide ในการแสดงภาพบน ImageView  ซึ่งอาจจะใช้ Picasso แทนก็ได้ เร็วกว่า, รองรับ GIF/Video, จัดการ cache ฉลาด, เหมาะกับงานใหญ่
        Glide.with(context)
                .load(anime.getAnime_Image())
                .override(250, 250)
                .centerCrop()
                .into(holder.imgView);

        // จะแปลงเป้นรูปภาพเลย ไม่มีภาพเคลื่อนไหว ใช้ง่ายกว่า, เบากว่า
//        Picasso.get()
//                .load(anime.getAnime_Image())
//                .resize(250, 250)
//                .centerCrop()
//                .into(holder.imgView);
        holder.imgView.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                Toast toast = Toast.makeText(context,
                        anime.getAnime_id() +  ". " + anime.getAnime_Name(),
                        Toast.LENGTH_SHORT);
                Toast toast1 = Toast.makeText(context,
                        anime.getDescription(),
                        Toast.LENGTH_SHORT);
                toast.show();
                toast1.show();

            }
        });

    }

    // Return the size of your dataset (invoked by the layout manager)
    @Override
    public int getItemCount() {
        return values.size();
    }

}
