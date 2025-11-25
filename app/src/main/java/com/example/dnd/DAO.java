package com.example.dnd;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface DAO {
    @Insert
    long insertCharacters(Characters characters);

    @Query("SELECT * FROM characters")
    List<Characters> getAllCharacters();

    @Query("SELECT name FROM characters")
    List<String> getName();

    @Query("SELECT * FROM characters WHERE name = :name LIMIT 1")
    Characters getone(String name);

    @Query("DELETE FROM characters WHERE name = :name")
    void delete(String name);



    // Можно добавлять другие методы — обновление, удаление
}