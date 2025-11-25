package com.example.dnd.Ability;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity(tableName = "ability")
public class Ability {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String name;
    public String stuff;
    public Ability() {}
    Ability(String name, String stuff){
        this.name=name;
        this.stuff=stuff;
    }
}
