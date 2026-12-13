package com.example.a31yirinskiy;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Адаптер для игрового поля Memoria.
 * Отвечает за хранение картинок, их перемешивание и отображение.
 * Создано: 10-05-2025
 * Автор: 31Yirinskiy
 */
public class GridAdapter extends BaseAdapter {

    private Context mContext;
    private Integer mCols, mRows;
    private ArrayList<String> arrPict;
    private String PictureCollection = "pict";
    private Resources mRes;

    private static enum Status { CELL_OPEN, CELL_CLOSE, CELL_DELETE };
    private ArrayList<Status> arrStatus;

    public GridAdapter(Context context, int cols, int rows) {
        mContext = context;
        mCols = cols;
        mRows = rows;
        arrPict = new ArrayList<>();
        arrStatus = new ArrayList<>();
        mRes = mContext.getResources();

        makePictArray();
        closeAllCells();
    }

    private void makePictArray() {
        arrPict.clear();
        int pairsCount = (mCols * mRows) / 2;
        for (int i = 0; i < pairsCount; i++) {
            arrPict.add(PictureCollection + i);
            arrPict.add(PictureCollection + i);
        }
        Collections.shuffle(arrPict);
    }

    private void closeAllCells() {
        arrStatus.clear();
        for (int i = 0; i < mCols * mRows; i++) {
            arrStatus.add(Status.CELL_CLOSE);
        }
    }

    @Override
    public int getCount() {
        return mCols * mRows;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view;
        // Используем наш новый layout item_cell
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            view = inflater.inflate(R.layout.item_cell, parent, false);
        } else {
            view = convertView;
        }

        ImageView imageView = (ImageView) view;

        switch (arrStatus.get(position)) {
            case CELL_OPEN:
                Integer drawableId = mRes.getIdentifier(arrPict.get(position), "drawable", mContext.getPackageName());
                imageView.setImageResource(drawableId);
                break;
            case CELL_CLOSE:
                imageView.setImageResource(R.drawable.close);
                break;
            default:
                imageView.setImageResource(R.drawable.none);
                break;
        }
        return view;
    }

    public void openCell(int position) {
        if (arrStatus.get(position) != Status.CELL_DELETE) {
            arrStatus.set(position, Status.CELL_OPEN);
        }
        notifyDataSetChanged();
    }

    public void checkOpenCells() {
        int first = arrStatus.indexOf(Status.CELL_OPEN);
        int second = arrStatus.lastIndexOf(Status.CELL_OPEN);

        if (first == second) return;

        if (arrPict.get(first).equals(arrPict.get(second))) {
            arrStatus.set(first, Status.CELL_DELETE);
            arrStatus.set(second, Status.CELL_DELETE);
        } else {
            arrStatus.set(first, Status.CELL_CLOSE);
            arrStatus.set(second, Status.CELL_CLOSE);
        }
    }

    public boolean checkGameOver() {
        return arrStatus.indexOf(Status.CELL_CLOSE) < 0;
    }
}
