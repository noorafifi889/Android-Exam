package com.exam.myapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class TabFragment extends Fragment {

    private static final String ARG_POSITION = "position";

    // Factory method – pass tab index (0, 1, 2)
    public static TabFragment newInstance(int position) {
        TabFragment fragment = new TabFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_POSITION, position);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_tab, container, false);

        TextView tvContent = view.findViewById(R.id.tvTabContent);

        int position = getArguments() != null ? getArguments().getInt(ARG_POSITION, 0) : 0;

        switch (position) {
            case 0: tvContent.setText("This is the First Tab");  break;
            case 1: tvContent.setText("This is the Second Tab"); break;
            case 2: tvContent.setText("This is the Third Tab");  break;
        }

        return view;
    }
}
