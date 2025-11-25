package com.example.dnd.Ability;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.dnd.Ability.Ability;

import java.util.List;

@Dao
public interface A_Dao {
    @Insert
    long insertCharacters(Ability ability);

    @Query("SELECT * FROM ability")
    List<Ability> getAllAbilitis();

    @Query("SELECT name FROM ability")
    List<String> getName();

    @Query("DELETE FROM ability WHERE name = :name")
    void delete(String name);

}
