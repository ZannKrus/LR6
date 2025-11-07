package com.example.lr6;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;
import java.util.Locale;

public class ProductAdapter extends ArrayAdapter<Product> {

    public ProductAdapter(@NonNull Context context, List<Product> products) {
        super(context, 0, products);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // Получаем элемент данных для этой позиции
        Product product = getItem(position);

        // Проверяем, используется ли существующее представление, иначе создаем новое
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_product, parent, false);
        }

        // Находим View в макете
        TextView tvName = convertView.findViewById(R.id.productNameTextView);
        TextView tvDescription = convertView.findViewById(R.id.productDescriptionTextView);
        TextView tvPrice = convertView.findViewById(R.id.productPriceTextView);

        // Заполняем View данными из объекта
        tvName.setText(product.getName());
        tvDescription.setText(product.getDescription());
        // Форматируем цену для красивого вывода
        tvPrice.setText(String.format(Locale.getDefault(), "%.2f руб.", product.getPrice()));

        // Возвращаем готовое View для отображения на экране
        return convertView;
    }
}