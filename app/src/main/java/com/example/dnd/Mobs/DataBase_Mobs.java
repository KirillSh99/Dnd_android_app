package com.example.dnd.Mobs;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;


@Database(entities = {Mobs.class}, version = 1)
public abstract class DataBase_Mobs extends RoomDatabase {
    public abstract M_Dao Dao();

    private static volatile com.example.dnd.Mobs.DataBase_Mobs INSTANCE;

    public static com.example.dnd.Mobs.DataBase_Mobs getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (com.example.dnd.Mobs.DataBase_Mobs.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    com.example.dnd.Mobs.DataBase_Mobs.class, "mydatabase.db")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}