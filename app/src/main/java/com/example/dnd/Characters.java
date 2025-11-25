package com.example.dnd;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "characters")
public class Characters {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String race;
    public String type;
    public String archetype;
    public String charnick;


    public class CharacterIdName {
        private Long id;
        private String name;

        public Long getId() { return id; }
        public String getName() { return name; }
    }
    Characters(String name, String race, String type, String archetype, String charnick){
        this.name=name;
        this.race=race;
        this.type=type;
        this.archetype=archetype;
        this.charnick=charnick;
    }
}