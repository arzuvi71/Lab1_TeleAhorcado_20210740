package com.example.teleahorcado_20210740;

import android.content.Context;
import android.os.Bundle;
imoort android.menu.context
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.jetbrains.annotations.NotNull;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        registerForContextMenu((TextView)findViewById(R.id.nombreApp));
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo){
        super.onCreateContextMenu(menu, v,menuInfo);
        getMenuInflater().inflate(R.menu_context,menu);
    }

    @Override
    public boolean onContextItemSelected(@NotNull MenuItem item){
        if (item.getItemId()==R.id.action_context_azul){
            return true;
        }else if (item.getItemId()==R.id.action_context_verde) {
            return true;
        }else if (item.getItemId()==R.id.action_context_rojo) {
            return true;
        }else{
        return super.onContextItemSelected(item);}
    }
}