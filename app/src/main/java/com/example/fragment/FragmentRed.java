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

    String[] ids = {
            "A1_3412", "A1_5623", "A1_7841",
            "A2_2298", "A2_4531", "A2_6704",
            "A3_1189", "A3_3375", "A3_5942",
            "A4_2047", "A4_4629", "A4_8391",
            "A5_1523", "A5_3784",  "A5_6940"
    };
    String[] names = {
            "Trần Văn An", "Nguyễn Thị Bình", "Phạm Quốc Cẩn",
            "Lê Thị Duyên", "Hoàng Văn Em", "Vũ Thị Huỳnh",
            "Ngô Minh Gia", "Bùi Anh Hải", "Đỗ Lan Ý Như",
            "Lý Văn Kiệt", "Phan Thị Loan", "Đặng Quốc Mạnh",
            "Cao Minh Ngọc", "Nguyễn Hồng Oanh", "Phạm Hải Phúc"
    };

    String[] classes = {
            "A1", "A1", "A1",
            "A2", "A2", "A2",
            "A3", "A3", "A3",
            "A4", "A4", "A4",
            "A5", "A5", "A5"
    };

    float[] avgPoints = {
            8.5f, 7.2f, 9.1f,
            6.8f, 8.0f, 7.5f,
            9.3f, 6.9f, 7.8f,
            8.7f, 6.5f, 7.0f,
            8.9f, 7.6f, 9.4f
    };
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
                main.onMsgFromFragToMain("RED-FRAG", 1);
            }
        });
        first.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                main.onMsgFromFragToMain("RED-FRAG", 0);
            }
        });
        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                main.onMsgFromFragToMain("RED-FRAG", 2);
            }
        });
        last.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                main.onMsgFromFragToMain("RED-FRAG", 3);
            }
        });


        return view_layout_red;
    }

    private void updateButtonState(int position) {
        boolean isFirst = position == 0;
        boolean isLast = position == ids.length - 1;

        first.setEnabled(!isFirst);
        previous.setEnabled(!isFirst);
        next.setEnabled(!isLast);
        last.setEnabled(!isLast);
    }
    @Override
    public void onMsgFromMainToFragment(int position) {
        txtV1.setText(ids[position]);
        txtV2.setText("Họ tên: " + names[position]);
        txtV3.setText("Lớp: " + classes[position]);
        txtV4.setText("Điểm trung bình: " + avgPoints[position]);
        updateButtonState(position);
    }

}
