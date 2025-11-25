package com.example.dnd;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GM_Activity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_gm);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button see = findViewById(R.id.mobs_see);
        Button create = findViewById(R.id.mobs_create);
        CardView B_see = findViewById(R.id.block_see);
        CardView B_create = findViewById(R.id.block_create);

        see.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                if (B_see != null) {
                    B_see.setVisibility(View.GONE);
                    B_create.setVisibility(View.VISIBLE);
                    see.setClickable(false);
                    see.setBackgroundTintList(getResources().getColorStateList(R.color.spechial_elem));
                    create.setBackgroundTintList(getResources().getColorStateList(R.color.back_elem));
                    create.setClickable(true);

                }
            }
        });


        create.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                if (B_see != null) {
                    B_see.setVisibility(View.VISIBLE);
                    B_create.setVisibility(View.GONE);
                    create.setClickable(false);
                    see.setClickable(true);
                    see.setBackgroundTintList(getResources().getColorStateList(R.color.back_elem));
                    create.setBackgroundTintList(getResources().getColorStateList(R.color.spechial_elem));
                }
            }
        });
    }
}
