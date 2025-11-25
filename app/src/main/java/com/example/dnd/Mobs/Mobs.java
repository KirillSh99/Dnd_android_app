package com.example.dnd.Mobs;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.List;

@Entity(tableName = "mobs")
public class Mobs {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String name;
    public String Hp;
    public String KD;

    public String abilities;
    public String description;

    public Mobs() {}
    public Mobs(String name, String Hp, String KD, List<String> abilities) {
        this.name = name;
        this.Hp = Hp;
        this.KD = KD;
        this.abilities = String.join(",", abilities);
    }
}
