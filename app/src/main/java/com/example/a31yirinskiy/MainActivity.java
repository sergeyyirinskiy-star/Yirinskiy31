package com.example.a31yirinskiy;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Главный класс игры Memoria.
 * Инициализирует GridView и обрабатывает нажатия на ячейки.
 * Создано: 10-05-2025
 * Автор: 31Yirinskiy
 */
public class MainActivity extends AppCompatActivity {

    private GridView mGrid;
    private GridAdapter mAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mGrid = findViewById(R.id.field);
        mGrid.setNumColumns(4);

        // Создаем адаптер: 6 столбцов, 6 строк = 36 ячеек
        mAdapter = new GridAdapter(this, 4, 4);
        mGrid.setAdapter(mAdapter);

        mGrid.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View v, int position, long id) {
                // Сначала проверяем, есть ли уже открытые ячейки
                mAdapter.checkOpenCells();
                // Затем открываем новую ячейку
                mAdapter.openCell(position);

                // Проверяем, не закончилась ли игра
                if (mAdapter.checkGameOver()) {
                    Toast.makeText(getApplicationContext(), "Игра закончена!", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}