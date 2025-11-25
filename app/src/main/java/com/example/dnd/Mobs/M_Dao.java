package com.example.dnd.Mobs;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.dnd.Mobs.Mobs;

import java.util.List;

@Dao
public interface M_Dao {
    @Insert
    long insertCharacters(Mobs mobs);

    @Query("SELECT * FROM mobs")
    List<Mobs> getAllCharacters();

    @Query("SELECT name FROM mobs")
    List<String> getName();

    @Query("DELETE FROM mobs WHERE name = :name")
    void delete(String name);

}
