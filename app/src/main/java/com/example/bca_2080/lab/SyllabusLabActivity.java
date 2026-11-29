package com.example.bca_2080.lab;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bca_2080.R;
import com.example.bca_2080.fragement.FragmentLabActivity;
import com.example.bca_2080.lifecycle.ActivityLifecycle;

import java.util.ArrayList;
import java.util.List;

public class SyllabusLabActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_syllabus_lab);

        TableLayout table = findViewById(R.id.tblSyllabus);
        List<SyllabusTopic> items = getSyllabusItems();

        for (SyllabusTopic item : items) {
            TableRow row = new TableRow(this);
            row.setPadding(8, 14, 8, 14);
            row.setClickable(true);
            row.setFocusable(true);
            row.setBackgroundResource(android.R.drawable.list_selector_background);

            TextView tvUnit = new TextView(this);
            tvUnit.setText(item.getUnit());
            tvUnit.setPadding(0, 0, 12, 0);
            tvUnit.setTextColor(Color.BLACK);

            TextView tvTopic = new TextView(this);
            tvTopic.setText(item.getTopic());
            tvTopic.setTextColor(Color.BLACK);

            row.addView(tvUnit);
            row.addView(tvTopic);

            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(SyllabusLabActivity.this, item.getTargetActivity());
                    startActivity(intent);
                }
            });

            table.addView(row);
        }
    }

    private List<SyllabusTopic> getSyllabusItems() {
        List<SyllabusTopic> list = new ArrayList<>();

        // Unit 3 labs currently in your project
        list.add(new SyllabusTopic("Unit 3", "Layouts & Attributes", LayoutsLabActivity.class));
        list.add(new SyllabusTopic("Unit 3", "Event Handling & Listeners", EventListenerLabActivity.class));
        list.add(new SyllabusTopic("Unit 3", "Strings & String Arrays", StringsLabActivity.class));

        // Unit 4 & Unit 5 labs currently in your project
        list.add(new SyllabusTopic("Unit 4", "Activity Lifecycle", ActivityLifecycle.class));
        list.add(new SyllabusTopic("Unit 5", "Fragments & FragmentManager", FragmentLabActivity.class));

        return list;
    }
}