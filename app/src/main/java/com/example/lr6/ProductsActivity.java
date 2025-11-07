package com.example.lr6;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import java.util.List;

public class ProductsActivity extends AppCompatActivity {

    private ListView productsListView;
    private DatabaseHelper mDBHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_products);

        productsListView = findViewById(R.id.productsListView);
        mDBHelper = new DatabaseHelper(this);

        Intent intent = getIntent();
        int categoryId = intent.getIntExtra("CATEGORY_ID", -1);
        String categoryName = intent.getStringExtra("CATEGORY_NAME");

        if (getSupportActionBar() != null && categoryName != null) {
            getSupportActionBar().setTitle(categoryName);
        }

        if (categoryId != -1) {
            List<Product> productList = mDBHelper.getProductsByCategory(categoryId);

            ProductAdapter adapter = new ProductAdapter(this, productList);
            productsListView.setAdapter(adapter);
        }
    }
}