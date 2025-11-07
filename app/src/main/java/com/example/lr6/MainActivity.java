package com.example.lr6;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView categoriesListView;
    private DatabaseHelper mDBHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        categoriesListView = findViewById(R.id.categoriesListView);
        mDBHelper = new DatabaseHelper(this);

        List<Category> categoryList = mDBHelper.getAllCategories();

        ArrayAdapter<Category> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, categoryList);
        categoriesListView.setAdapter(adapter);

        categoriesListView.setOnItemClickListener((parent, view, position, id) -> {
            Category selectedCategory = (Category) parent.getItemAtPosition(position);

            Intent intent = new Intent(MainActivity.this, ProductsActivity.class);

            intent.putExtra("CATEGORY_ID", selectedCategory.getId());
            intent.putExtra("CATEGORY_NAME", selectedCategory.getName());

            startActivity(intent);
        });
    }
}