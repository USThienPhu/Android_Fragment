package com.example.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class FragmentBlue extends Fragment implements FragmentCallbacks{
    MainActivity main;
    Context context = null;
    TextView txtMsg;
    ListView lstView;

    Integer[] ava = {
            R.drawable.image1, R.drawable.image2, R.drawable.image3, R.drawable.image4, R.drawable.image5,
            R.drawable.image6, R.drawable.image7, R.drawable.image8, R.drawable.image9, R.drawable.image10,
            R.drawable.image11, R.drawable.image12, R.drawable.image13, R.drawable.image14, R.drawable.image15
    };
    String[] ids = {
            "A1_3412", "A1_5623", "A1_7841", "A2_2298", "A2_4531", "A2_6704",
            "A3_1189", "A3_3375", "A3_5942", "A4_2047", "A4_4629", "A4_8391",
            "A5_1523", "A5_3784",  "A5_6940"
    };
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

        CustomAdapter adapter = new CustomAdapter(context, ava, ids);

        lstView.setAdapter(adapter);
        lstView.setSelection(0);
        lstView.smoothScrollToPosition(0);


        lstView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View v, int position, long id) {
                main.onMsgFromFragToMain("BLUE-FRAG",  position);
                txtMsg.setText("Mã số: " + ids[position]);
                currentPosition = position;
                CustomAdapter adapter = (CustomAdapter) lstView.getAdapter();
                adapter.setSelectedPosition(currentPosition);
            }
        });
        return layout_blue;
    }

    @Override
    public void onMsgFromMainToFragment(int action) {
        if (lstView == null || txtMsg == null) return;

        int total = ids.length;
        switch (action) {
            case 0:
                currentPosition = 0;
                break;
            case 1:
                if (currentPosition > 0) currentPosition--;
                break;
            case 2:
                if (currentPosition < total - 1) currentPosition++;
                break;
            case 3:
                currentPosition = total - 1;
                break;
        }

        CustomAdapter adapter = (CustomAdapter) lstView.getAdapter();
        adapter.setSelectedPosition(currentPosition);

        lstView.smoothScrollToPositionFromTop(currentPosition, 0);
        txtMsg.setText("Mã số: " + ids[currentPosition]);
        main.onMsgFromFragToMain("BLUE-FRAG", currentPosition);
    }
}
