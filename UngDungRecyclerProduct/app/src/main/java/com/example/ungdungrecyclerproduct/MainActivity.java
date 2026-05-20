package com.example.ungdungrecyclerproduct;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends Activity {

    private RecyclerView recyclerViewProducts;
    private TextView tvTotalProduct;

    private ArrayList<Product> productList;
    private ProductAdapter productAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        createProductData();
        setupRecyclerView();
        updateTotalProduct();
    }

    private void initViews() {
        recyclerViewProducts = findViewById(R.id.recyclerViewProducts);
        tvTotalProduct = findViewById(R.id.tvTotalProduct);
    }

    private void createProductData() {
        productList = new ArrayList<>();

        productList.add(new Product(
                "iPhone 15 Pro Max",
                "29.990.000đ",
                "Điện thoại cao cấp, camera đẹp, hiệu năng mạnh mẽ."
        ));

        productList.add(new Product(
                "Samsung Galaxy S24 Ultra",
                "26.990.000đ",
                "Màn hình sắc nét, bút S-Pen tiện lợi, pin sử dụng lâu."
        ));

        productList.add(new Product(
                "OPPO Reno 11",
                "9.490.000đ",
                "Thiết kế trẻ trung, camera chân dung đẹp, sạc nhanh."
        ));

        productList.add(new Product(
                "Xiaomi Redmi Note 13",
                "5.290.000đ",
                "Giá tốt, pin khỏe, màn hình lớn phù hợp học tập và giải trí."
        ));

        productList.add(new Product(
                "Laptop ASUS Vivobook",
                "13.990.000đ",
                "Laptop mỏng nhẹ, phù hợp học lập trình và làm việc văn phòng."
        ));

        productList.add(new Product(
                "Tai nghe Bluetooth Sony",
                "1.490.000đ",
                "Âm thanh rõ, kết nối ổn định, thời lượng pin tốt."
        ));

        productList.add(new Product(
                "Chuột Logitech M331",
                "390.000đ",
                "Chuột không dây yên tĩnh, nhỏ gọn, dễ sử dụng."
        ));

        productList.add(new Product(
                "Bàn phím cơ DareU EK87",
                "690.000đ",
                "Gõ êm, phản hồi tốt, phù hợp học tập và chơi game."
        ));

        productList.add(new Product(
                "Màn hình LG 24 inch",
                "2.790.000đ",
                "Màn hình Full HD, hiển thị rõ, phù hợp học tập và làm việc."
        ));

        productList.add(new Product(
                "Sạc dự phòng Anker",
                "890.000đ",
                "Dung lượng cao, thiết kế chắc chắn, hỗ trợ sạc nhanh."
        ));

        productList.add(new Product(
                "Ổ cứng SSD Kingston 500GB",
                "1.150.000đ",
                "Tốc độ đọc ghi nhanh, giúp máy tính khởi động mượt hơn."
        ));

        productList.add(new Product(
                "USB Sandisk 64GB",
                "190.000đ",
                "Nhỏ gọn, tiện lưu trữ tài liệu học tập và dữ liệu cá nhân."
        ));
    }

    private void setupRecyclerView() {
        productAdapter = new ProductAdapter(productList);

        recyclerViewProducts.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewProducts.setHasFixedSize(true);
        recyclerViewProducts.setAdapter(productAdapter);
    }

    private void updateTotalProduct() {
        tvTotalProduct.setText("Tổng số: " + productList.size() + " sản phẩm");
    }
}