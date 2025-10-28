package com.example.fragment;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends FragmentActivity implements MainCallbacks{
    FragmentTransaction ft;
    FragmentBlue blueFragment;
    FragmentRed redFragment;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ft = getSupportFragmentManager().beginTransaction();
        blueFragment = FragmentBlue.newInstance("first-blue");
        ft.replace(R.id.main_holder_blue, blueFragment);
        ft.commit();

        ft = getSupportFragmentManager().beginTransaction();
        redFragment = FragmentRed.newInstance("Mã số");
        ft.replace(R.id.main_holder_red, redFragment);
        ft.commit();

    }

    public void onMsgFromFragToMain(String sender, int position) {
        if (sender.equals("BLUE-FRAG")) {
            try {
                redFragment.onMsgFromMainToFragment(position);
            } catch (Exception e) {
                Log.e("ERROR", "onStrFromFragToMain " + e.getMessage());
            }
        }
        if (sender.equals("RED-FRAG")) {
            try {
                Log.d("TMP_MAIN", "Gọi onMsgFromMainToFragment với action");
                blueFragment.onMsgFromMainToFragment(position);
            } catch (Exception e) {
                Log.e("ERROR", "onStrFromFragToMain " + e.getMessage());
            }
        }

    }


}