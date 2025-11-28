package com.example.baitap6;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rclcon;
    private IconAdapter iconAdapter;
    private List<IconModel> arrayList1;
    private SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rclcon = findViewById(R.id.rclcon);
        searchView = findViewById(R.id.searchView);
        searchView.clearFocus();

        arrayList1 = new ArrayList<>();
        arrayList1.add(new IconModel(R.drawable.deal, "Deal 1k"));
        arrayList1.add(new IconModel(R.drawable.xuly, "Shopee xử lý"));
        arrayList1.add(new IconModel(R.drawable.voucher, "Shopee Voucher"));
        arrayList1.add(new IconModel(R.drawable.magiamgia, "Mã giảm giá"));
        arrayList1.add(new IconModel(R.drawable.khachhang, "Khách hàng thân thiết"));
        arrayList1.add(new IconModel(R.drawable.flashsale, "Sale giờ vàng"));

        rclcon.setLayoutManager(new LinearLayoutManager(this));

        iconAdapter = new IconAdapter(getApplicationContext(), arrayList1);
        rclcon.setAdapter(iconAdapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterListener(newText);
                return true;
            }
        });
    }

    private void filterListener(String text) {
        List<IconModel> list = new ArrayList<>();
        for (IconModel iconModel : arrayList1) {
            if (iconModel.getDesc().toLowerCase().contains(text.toLowerCase())) {
                list.add(iconModel);
            }
        }
        if (list.isEmpty()) {
            Toast.makeText(this, "Không có dữ liệu", Toast.LENGTH_SHORT).show();
        } else {
            iconAdapter.setListenerList(list);
        }
    }
}
