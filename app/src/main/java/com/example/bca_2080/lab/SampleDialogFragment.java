package com.example.bca_2080.fragement;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.example.bca_2080.R;

public class SampleDialogFragment extends DialogFragment {

    public interface DialogResultListener {
        void onFeedbackSubmitted(String feedback);
    }

    private DialogResultListener listener;

    public void setDialogResultListener(DialogResultListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());

        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_custom_sample, null);

        EditText etFeedback = view.findViewById(R.id.etFeedback);
        Button btnDialogCancel = view.findViewById(R.id.btnDialogCancel);
        Button btnDialogSubmit = view.findViewById(R.id.btnDialogSubmit);

        btnDialogCancel.setOnClickListener(v -> dismiss());

        btnDialogSubmit.setOnClickListener(v -> {
            String input = etFeedback.getText().toString().trim();
            if (listener != null) {
                listener.onFeedbackSubmitted(input);
            }
            dismiss();
        });

        builder.setView(view);
        return builder.create();
    }
}