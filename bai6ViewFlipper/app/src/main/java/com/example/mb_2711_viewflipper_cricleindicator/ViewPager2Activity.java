package com.example.mb_2711_viewflipper_cricleindicator;

import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

import me.relex.circleindicator.CircleIndicator3;

public class ViewPager2Activity extends AppCompatActivity {

    private ViewPager2 viewPager2;
    private CircleIndicator3 circleIndicator3;
    private List<ImagesSlider> imagesList;
    private ImagesViewPager2Adapter adapter;
    private Handler handler = new Handler();
    private Runnable runnable = new Runnable() {
        @Override
        public void run() {
            if (imagesList == null || imagesList.isEmpty()) {
                return;
            }
            if (viewPager2.getCurrentItem() == imagesList.size() - 1) {
                viewPager2.setCurrentItem(0);
            } else {
                viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_pager2);

        viewPager2 = findViewById(R.id.viewPager2);
        circleIndicator3 = findViewById(R.id.circle_indicator3);

        // Sử dụng dữ liệu giả lập thay vì gọi API
        setupViewPagerWithMockData();
    }

    private void setupViewPagerWithMockData() {
        imagesList = getMockedImages();
        adapter = new ImagesViewPager2Adapter(imagesList);
        viewPager2.setAdapter(adapter);
        circleIndicator3.setViewPager(viewPager2);

        // Áp dụng hiệu ứng chuyển trang
        viewPager2.setPageTransformer(new DepthPageTransformer());

        // Thiết lập tự động chạy
        handler.postDelayed(runnable, 3000);
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                handler.removeCallbacks(runnable);
                handler.postDelayed(runnable, 3000);
            }
        });
    }

    private List<ImagesSlider> getMockedImages() {
        List<ImagesSlider> mockList = new ArrayList<>();

        ImagesSlider img1 = new ImagesSlider();
        img1.setAvatar("https://picsum.photos/400/220?random=1");
        mockList.add(img1);

        ImagesSlider img2 = new ImagesSlider();
        img2.setAvatar("https://picsum.photos/400/220?random=2");
        mockList.add(img2);

        ImagesSlider img3 = new ImagesSlider();
        img3.setAvatar("https://picsum.photos/400/220?random=3");
        mockList.add(img3);

        ImagesSlider img4 = new ImagesSlider();
        img4.setAvatar("https://picsum.photos/400/220?random=4");
        mockList.add(img4);

        return mockList;
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacks(runnable);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (imagesList != null && !imagesList.isEmpty()) {
            handler.postDelayed(runnable, 3000);
        }
    }
}
