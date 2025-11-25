package com.example.dnd.Ability;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;


@Database(entities = {Ability.class}, version = 1)
public abstract class DataBase_Ability extends RoomDatabase {
    public abstract A_Dao Dao();

    private static volatile com.example.dnd.Ability.DataBase_Ability INSTANCE;

    public static com.example.dnd.Ability.DataBase_Ability getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (com.example.dnd.Ability.DataBase_Ability.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    com.example.dnd.Ability.DataBase_Ability.class, "mydatabase.db")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}