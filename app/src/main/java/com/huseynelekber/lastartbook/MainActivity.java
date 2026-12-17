package com.huseynelekber.lastartbook;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.huseynelekber.lastartbook.databinding.ActivityMainBinding;
import com.huseynelekber.lastartbook.databinding.RecyclerRowBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    ArrayList<Art> artArrayList;
    ArtAdapter artAdapter;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        artArrayList = new ArrayList<>();



        binding.recyclerViewTextView.setLayoutManager(new LinearLayoutManager(this));
        artAdapter = new ArtAdapter(artArrayList);
        binding.recyclerViewTextView.setAdapter(artAdapter);

        getData();
    }



    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.menu_art, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.add_art){
            Intent intent = new Intent(this, ArtActivity.class);
            intent.putExtra("info" , "new");
            startActivity(intent);
        }
        return super.onOptionsItemSelected(item);
    }

        private void getData(){
            try {
                SQLiteDatabase database = this.openOrCreateDatabase("Arts" , MODE_PRIVATE , null);

                Cursor cursor = database.rawQuery("SELECT * FROM arts " , null);
                int artnameIx = cursor.getColumnIndex("artname");
                int idIx = cursor.getColumnIndex("id");

                while(cursor.moveToNext()){

                    String artname = cursor.getString(artnameIx);
                    int id = cursor.getInt(idIx);
                    Art art = new Art(artname, id);
                    artArrayList.add(art);
                }

                artAdapter.notifyDataSetChanged();

                cursor.close();
            }catch (Exception e){
                e.printStackTrace();
            }

        }
}