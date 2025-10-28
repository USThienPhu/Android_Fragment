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

import com.example.fragment.Repository.DataProvider;
import com.example.fragment.Repository.IRepository;
import com.example.fragment.Repository.MockData;

import java.util.ArrayList;

public class MainActivity extends FragmentActivity implements MainCallbacks, DataProvider {
    FragmentTransaction ft;
    FragmentBlue blueFragment;
    FragmentRed redFragment;
    IRepository _repo;
    ArrayList<Employee> emList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        _repo = new MockData();
        emList = _repo.getAll();

        ft = getSupportFragmentManager().beginTransaction();
        blueFragment = FragmentBlue.newInstance("first-blue");
        ft.replace(R.id.main_holder_blue, blueFragment);
        ft.commit();

        ft = getSupportFragmentManager().beginTransaction();
        redFragment = FragmentRed.newInstance("Mã số");
        ft.replace(R.id.main_holder_red, redFragment);
        ft.commit();

    }

    public void onMsgFromFragToMain(String sender, Object data) {
        if (sender.equals("BLUE-FRAG")) {
            try {
                if (data instanceof Employee ) {
                    Employee em = (Employee) data;
                    redFragment.onMsgFromMainToFragment(em);
                }
            } catch (Exception e) {
                Log.e("ERROR", "onStrFromFragToMain " + e.getMessage());
            }
        }
        if (sender.equals("RED-FRAG")) {
            try {
                Log.d("TMP_MAIN", "Gọi onMsgFromMainToFragment với action");
                if (data instanceof ActionType ) {
                    ActionType action = (ActionType) data;
                    blueFragment.onMsgFromMainToFragment(action);
                }
            } catch (Exception e) {
                Log.e("ERROR", "onStrFromFragToMain " + e.getMessage());
            }
        }

    }
    @Override
    public boolean isFirst(Employee e) {
        return emList.indexOf(e) == 0;
    }

    @Override
    public boolean isLast(Employee e) {
        return emList.indexOf(e) == emList.size() - 1;
    }


}