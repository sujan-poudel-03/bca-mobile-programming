package com.example.bca_2080.fragement;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.bca_2080.R;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FirstFragement#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FirstFragement extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_first_fragement, container, false);
    }
}