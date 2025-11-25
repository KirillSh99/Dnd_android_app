package com.example.dnd;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.dnd.Ability.A_Dao;
import com.example.dnd.Ability.Ability;
import com.example.dnd.Ability.DataBase_Ability;
import com.example.dnd.Mobs.DataBase_Mobs;
import com.example.dnd.Mobs.M_Dao;
import com.example.dnd.Mobs.Mobs;

import java.util.List;

public class Mobs_activity extends AppCompatActivity {
    private List<Ability> Ab;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);



//        CheckBox option1 = findViewById(R.id.option1);
//        CheckBox option2 = findViewById(R.id.option2);
//        CheckBox option3 = findViewById(R.id.option3);
//
//        if (option1.isChecked()) {
//            // выбран вариант 1
//        }
//        if (option2.isChecked()) {
//            // выбран вариант 2
//        }
//        if (option3.isChecked()) {
//            // выбран вариант 3
//        }

    }
    public void setAbilitis(){
        DataBase_Ability db = DataBase_Ability.getInstance(Mobs_activity.this);
        A_Dao dao = db.Dao();

        new Thread(() -> {
            Ab = dao.getAllAbilitis();
            runOnUiThread(() -> {
            //Установка в спинер или что-то подобное
            });
        }).start();
    }

    public void addMob(String Name, String Hp, String KD, List<String> Abilitis){
        DataBase_Mobs db = DataBase_Mobs.getInstance(Mobs_activity.this);
        M_Dao dao = db.Dao();
        new Thread(()->{
            Mobs mobs = new Mobs(Name, Hp, KD, Abilitis);
            long id = dao.insertCharacters(mobs);
            runOnUiThread(()->{
            //Очистить поля
            });
        }).start();


    }
}
