package com.example.dnd;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
public class File_read {
    public static String readTextFile(Context context, String fileName){
        StringBuilder stringBuilder = new StringBuilder();
        AssetManager assetManager = context.getAssets();
        try{
            InputStream inputStream = assetManager.open(fileName);
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            String line;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line).append(";");
            }
            reader.close();

        }catch (IOException e){
            e.printStackTrace();
            return null;
        }
        return stringBuilder.toString();
    }

    public static String type_opis(Context context, String fileName){
        boolean is_opis = false;
        StringBuilder stringBuilder = new StringBuilder();
        AssetManager assetManager = context.getAssets();

        try{

            InputStream inputStream = assetManager.open("types/"+fileName);
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            String line="";

            while ((line = reader.readLine()) != null) {

                if(line.contains("Описание:")){
                    is_opis = true;
                    continue;
                }
                if(is_opis){
                    stringBuilder.append(line).append("\n");
                }
                Log.d("Teg", "------------------"+is_opis);


            }
            reader.close();

        }catch (IOException e){
            e.printStackTrace();
            return null;
        }
        String fin_string = stringBuilder.toString();
        fin_string = fin_string.substring(0, fin_string.length() - 1);
        return fin_string;
    }

    public static String findArchetype(Context context, String fileName){
        String finalLine="";
        AssetManager assetManager = context.getAssets();
        try{
            InputStream inputStream = assetManager.open(fileName);
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            String line;
            while ((line = reader.readLine()) != null) {
                if(line.contains("Выбор архетипа")){
                    finalLine=line;
                    break;
                }
            }
            reader.close();

        }catch (IOException e){
            e.printStackTrace();
            return null;
        }
        return finalLine;
    }


}
