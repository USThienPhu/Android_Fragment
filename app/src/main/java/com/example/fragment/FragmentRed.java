package com.example.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class FragmentRed extends Fragment implements FragmentCallbacks {
    MainActivity main;
    TextView txtV1;
    TextView txtV2;
    TextView txtV3;
    TextView txtV4;
    Button first;
    Button previous;
    Button next;
    Button last;

    public static FragmentRed newInstance(String strArg1) {
        FragmentRed fragment = new FragmentRed();
        Bundle bundle = new Bundle();
        bundle.putString("arg1", strArg1);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!(getActivity() instanceof MainCallbacks)) {
            throw new IllegalStateException("Activity must implement MainCallbacks");
        }
        main = (MainActivity) getActivity();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        LinearLayout view_layout_red = (LinearLayout) inflater.inflate(R.layout.layout_red, null);

        txtV1 = (TextView) view_layout_red.findViewById(R.id.txtID);
        txtV2 = (TextView) view_layout_red.findViewById(R.id.txtName);
        txtV3 = (TextView) view_layout_red.findViewById(R.id.txtClass);
        txtV4 = (TextView) view_layout_red.findViewById(R.id.txtAvg);
        first = (Button) view_layout_red.findViewById(R.id.btnFirst);
        previous = (Button) view_layout_red.findViewById(R.id.btnPre);
        next = (Button) view_layout_red.findViewById(R.id.btnNext);
        last = (Button) view_layout_red.findViewById(R.id.btnLast);

        try {
            Bundle arguments = getArguments();
            txtV1.setText(arguments.getString("arg1", ""));
        } catch (Exception e) {
            Log.e("RED BUNDLE ERROR –", e.getMessage());
        }


        previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                main.onMsgFromFragToMain("RED-FRAG", ActionType.PREVIOUS);
            }
        });
        first.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                main.onMsgFromFragToMain("RED-FRAG", ActionType.FIRST);
            }
        });
        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                main.onMsgFromFragToMain("RED-FRAG", ActionType.NEXT);
            }
        });
        last.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                main.onMsgFromFragToMain("RED-FRAG", ActionType.LAST);
            }
        });


        return view_layout_red;
    }

    private void updateButtonState(Employee em) {
        boolean isFirst = main.isFirst(em);
        boolean isLast = main.isLast(em);
        first.setEnabled(!isFirst);
        previous.setEnabled(!isFirst);
        next.setEnabled(!isLast);
        last.setEnabled(!isLast);
    }
    @Override
    public void onMsgFromMainToFragment(Object data) {
        Employee em = (Employee) data;
        txtV1.setText(em.getids());
        txtV2.setText("Họ tên: " + em.getName());
        txtV3.setText("Lớp: " + em.getclass());
        txtV4.setText("Điểm trung bình: " + em.getAvgP());
        updateButtonState(em);
    }

}
