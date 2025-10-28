package com.example.fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import com.example.fragment.Repository.MockData;
import com.example.fragment.Repository.IRepository;
import java.util.ArrayList;

public class FragmentBlue extends Fragment implements FragmentCallbacks{
    MainActivity main;
    Context context = null;
    TextView txtMsg;
    ListView lstView;

    int currentPosition = 0;

    public static FragmentBlue newInstance(String strArg) {
        FragmentBlue fragment = new FragmentBlue();
        Bundle args = new Bundle();
        args.putString("strArg1", strArg);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            context = getActivity();
            main = (MainActivity) getActivity();
        } catch (IllegalStateException e) {
            throw new IllegalStateException("MainActivity must implement callbacks");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        LinearLayout layout_blue = (LinearLayout) inflater.inflate(R.layout.layout_blue, null);

        txtMsg = layout_blue.findViewById(R.id.blueTxtView);
        lstView  = layout_blue.findViewById(R.id.listView);

        CustomAdapter adapter = new CustomAdapter(context, main.emList);

        lstView.setAdapter(adapter);
        lstView.setSelection(0);
        lstView.smoothScrollToPosition(0);




        lstView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View v, int position, long id) {
                Employee emp = main.emList.get(position);
                main.onMsgFromFragToMain("BLUE-FRAG",  emp);
                txtMsg.setText("Mã số: " + emp.getids());
                currentPosition = position;
                CustomAdapter adapter = (CustomAdapter) lstView.getAdapter();
                adapter.setSelectedPosition(currentPosition);
            }
        });
        return layout_blue;
    }

    @Override
    public void onMsgFromMainToFragment(Object data) {
        ActionType action = (ActionType) data;
        if (lstView == null || txtMsg == null) return;

        int total = main.emList.size();
        switch (action) {
            case FIRST:
                currentPosition = 0;
                break;
            case PREVIOUS:
                if (currentPosition > 0) currentPosition--;
                break;
            case NEXT:
                if (currentPosition < total - 1) currentPosition++;
                break;
            case LAST:
                currentPosition = total - 1;
                break;
        }

        CustomAdapter adapter = (CustomAdapter) lstView.getAdapter();
        adapter.setSelectedPosition(currentPosition);

        lstView.smoothScrollToPositionFromTop(currentPosition, 0);
        Employee currentEm = main.emList.get(currentPosition);
        String tmp = currentEm.getids();
        txtMsg.setText("Mã số: " + tmp);
        main.onMsgFromFragToMain("BLUE-FRAG", currentEm);
    }
}
