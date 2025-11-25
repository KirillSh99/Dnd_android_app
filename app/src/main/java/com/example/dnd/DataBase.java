package com.example.dnd;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import android.content.Context;

@Database(entities = {Characters.class}, version = 1)
public abstract class DataBase extends RoomDatabase {
    public abstract DAO Dao();

    private static volatile DataBase INSTANCE;

    public static DataBase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (DataBase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    DataBase.class, "mydatabase.db")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}