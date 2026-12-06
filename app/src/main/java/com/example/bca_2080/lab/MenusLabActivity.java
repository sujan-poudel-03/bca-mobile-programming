package com.example.bca_2080.lab;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;

import com.example.bca_2080.R;

public class MenusLabActivity extends AppCompatActivity {

    private TextView tvMenuStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menus_lab);

        TextView tvContextTarget = findViewById(R.id.tvContextTarget);
        Button btnShowPopup = findViewById(R.id.btnShowPopup);
        tvMenuStatus = findViewById(R.id.tvMenuStatus);

        // 1. Register target view for Context Menu
        registerForContextMenu(tvContextTarget);

        // 2. Setup Popup Menu on Button Click
        btnShowPopup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPopupMenu(v);
            }
        });
    }

    // --- CONTEXT MENU HANDLERS ---
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Select Context Action");
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.ctx_edit) {
            updateStatus("Context Menu: Edit selected");
            return true;
        } else if (itemId == R.id.ctx_delete) {
            updateStatus("Context Menu: Delete selected");
            return true;
        } else if (itemId == R.id.ctx_share) {
            updateStatus("Context Menu: Share selected");
            return true;
        }
        return super.onContextItemSelected(item);
    }

    // --- POPUP MENU HANDLER ---
    private void showPopupMenu(View anchorView) {
        PopupMenu popup = new PopupMenu(this, anchorView);
        popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());

        popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.pop_reply) {
                    updateStatus("Popup Menu: Reply selected");
                    return true;
                } else if (itemId == R.id.pop_forward) {
                    updateStatus("Popup Menu: Forward selected");
                    return true;
                } else if (itemId == R.id.pop_archive) {
                    updateStatus("Popup Menu: Archive selected");
                    return true;
                }
                return false;
            }
        });

        popup.show();
    }

    private void updateStatus(String message) {
        tvMenuStatus.setText(message);
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}