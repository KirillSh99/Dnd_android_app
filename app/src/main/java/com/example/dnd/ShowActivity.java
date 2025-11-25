package com.example.dnd;

import static com.example.dnd.File_read.type_opis;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import okhttp3.Callback;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;  // Добавьте этот импорт в начало файла
import android.content.DialogInterface;
import com.example.dnd.API_Client.API_Client;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;



public class ShowActivity extends AppCompatActivity {
    public interface OnNamesLoaded {
        void onLoaded(Map<Long, String> map);
        void onError(String errorMessage);
    }
    private TextView AOname, AOrace, AOtype, AOArchtype;
    private String Now_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show);
        AOname = findViewById(R.id.AOName);
        AOrace = findViewById(R.id.AORace);
        AOtype = findViewById(R.id.AOType);
        AOArchtype = findViewById(R.id.AOArchType);
        fillNames();


        Button beck = findViewById(R.id.start);
        beck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShowActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

        Button replace = findViewById(R.id.rep);
        replace.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intent = new Intent(ShowActivity.this, MainActivity.class);
//                intent.putExtra("name", Now_name);
//                if (!Now_name.isEmpty()) {
//                    DataBase db = DataBase.getInstance(ShowActivity.this);
//                    DAO dao = db.Dao();
//
//                    new Thread(() -> {
//                        dao.delete(Now_name);
//                    }).start();
//                }
//                startActivity(intent);

            }
        });


        Button delite = findViewById(R.id.delite);
        delite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!Now_name.isEmpty()) {
                    DataBase db = DataBase.getInstance(ShowActivity.this);
                    DAO dao = db.Dao();

                    new Thread(() -> {
                        dao.delete(Now_name);
                        runOnUiThread(() -> {
                            fillNames();
                        });
                    }).start();
                }
            }
        });


        ToggleButton race_b = findViewById(R.id.race_button);
        race_b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isChecked = race_b.isChecked(); // используйте переменную race_b
                if (isChecked) {
                    TextView t = findViewById(R.id.race_show);
                    t.setVisibility(View.VISIBLE);
                } else {
                    TextView t = findViewById(R.id.race_show);
                    t.setVisibility(View.INVISIBLE);
                }
            }
        });

        ToggleButton type_b = findViewById(R.id.type_button);
        type_b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isChecked = type_b.isChecked(); // используйте переменную race_b
                if (isChecked) {
                    TextView t = findViewById(R.id.type_show);
                    t.setVisibility(View.VISIBLE);
                } else {
                    TextView t = findViewById(R.id.type_show);
                    t.setVisibility(View.INVISIBLE);
                }
            }
        });


    }

    private String[] Name;

    private void fillNames() {
        String[] StartName = {"Выберите персонажа"};
        ArrayList<String> nameList = new ArrayList<>(Arrays.asList(StartName));

        findNames(new OnNamesLoaded() {
            @Override
            public void onLoaded(Map<Long, String> map) {
                map.forEach((id, name) -> {
                    nameList.add(name);
                });
                Name = nameList.toArray(new String[0]);

                showAlertDialog("Инфа", Arrays.toString(Name));

                // Устанавливаем адаптер и слушатель в UI-потоке после загрузки данных
                runOnUiThread(() -> {
                    Spinner spinner = findViewById(R.id.names);
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            ShowActivity.this,
                            R.layout.custom_spinner,
                            R.id.text1,
                            Name
                    );
                    adapter.setDropDownViewResource(R.layout.custom_spinner);
                    spinner.setAdapter(adapter);

                    spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                            String selectedItem = parent.getItemAtPosition(position).toString();
                            Now_name = selectedItem;
                            Fill(selectedItem);
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {
                            // Можно оставить пустым
                        }
                    });
                });
            }

            @Override
            public void onError(String errorMessage) {

            }
        });

        // Не создаём адаптер и не работаем с Name здесь — данные ещё не загружены!
    }

    private void findNames(OnNamesLoaded callback){

    }

    private void showAlertDialog(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title);  // Заголовок окна
        builder.setMessage(message);  // Сообщение
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();  // Закрыть диалог при нажатии OK
            }
        });
        builder.setCancelable(false);  // Запретить закрытие по клику вне диалога (опционально)
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    @SuppressLint("SetTextI18n")
    private void Fill(String name){

        if(name != "Выберите персонажа"){
            DataBase db = DataBase.getInstance(ShowActivity.this);
            DAO dao = db.Dao();
            TextView type_ops = findViewById(R.id.type_show);



            new Thread(() -> {
                Characters ch = dao.getone(name);
                runOnUiThread(() -> {
                    AOname.setText("Имя: " + name);
                    AOrace.setText("Раса: " + ch.race);
                    AOtype.setText("Класс: " + ch.type);
                    AOArchtype.setText("Архетип: " + ch.archetype);
                    type_ops.setText(type_opis(ShowActivity.this, ch.type));
                });
            }).start();


        }
        else{
            AOname.setText("Имя: ");
            AOrace.setText("Раса: ");
            AOtype.setText("Класс: ");
            AOArchtype.setText("Архетип: ");
        }







    }
}
