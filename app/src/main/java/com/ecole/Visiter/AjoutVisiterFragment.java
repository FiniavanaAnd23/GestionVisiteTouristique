package com.ecole.Visiter;

import androidx.lifecycle.ViewModelProvider;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;

import com.ecole.AccueilActivity;
import com.ecole.MainActivity;
import com.ecole.R;

import java.util.Calendar;

public class AjoutVisiterFragment extends Fragment {

    private Button ajout, retour;
    private EditText editDate;
    private DatePickerDialog.OnDateSetListener setListener;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.ajout_visiter_fragment, container, false);

        ajout = view.findViewById(R.id.addVisiter);
        retour = view.findViewById(R.id.btn_retour_ajout_visite);

        editDate = view.findViewById(R.id.editTextDate);

        Calendar calendar = Calendar.getInstance();
        final int year = calendar.get(Calendar.YEAR);
        final int month = calendar.get(Calendar.MONTH);
        final int day = calendar.get(Calendar.DAY_OF_MONTH);

        editDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        month = month +1;
                        String date = day+ "/" + month + "/" + year;
                        editDate.setText(date);
                    }
                }, year, month, day);
                datePickerDialog.show();
            }
        });

        retour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), AccueilActivity.class);
                intent.putExtra("name", ""+2);
                startActivity(intent);
            }
        });


        return view;

    }
}