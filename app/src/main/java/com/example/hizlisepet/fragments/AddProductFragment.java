package com.example.hizlisepet.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.hizlisepet.DTOs.ProductSaveRequest;
import com.example.hizlisepet.R;
import com.example.hizlisepet.helpers.DatabaseHelper;

public class AddProductFragment extends Fragment {

    private EditText edtName, edtQuantity, edtPrice;
    private Button btnSave;
    private DatabaseHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_product, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        dbHelper = DatabaseHelper.getInstance(requireContext());
        initViews(view);

        btnSave.setOnClickListener(v -> handleProductSaving());
    }

    private void initViews(View view) {
        edtName = view.findViewById(R.id.edtProductName);
        edtQuantity = view.findViewById(R.id.edtProductQuantity);
        edtPrice = view.findViewById(R.id.edtProductPrice);
        btnSave = view.findViewById(R.id.btnAddProduct);
    }

    private void handleProductSaving() {
        String name = edtName.getText().toString().trim();
        String qtyStr = edtQuantity.getText().toString().trim();
        String priceStr = edtPrice.getText().toString().trim();

        if (name.isEmpty() || qtyStr.isEmpty() || priceStr.isEmpty()) {
            showToast(getString(R.string.error_empty_fields));
            return;
        }

        try {
            int qty = Integer.parseInt(qtyStr);
            double price = Double.parseDouble(priceStr);

            ProductSaveRequest request = new ProductSaveRequest(name, qty, price);

            boolean isInserted = dbHelper.addProduct(request);

            if (isInserted) {
                showToast(getString(R.string.success_add_product));
                clearInputs();
            } else {
                showToast(getString(R.string.error_db_insert));
            }
        } catch (NumberFormatException e) {
            showToast(getString(R.string.error_invalid_format));
        }
    }

    private void clearInputs() {
        edtName.setText("");
        edtQuantity.setText("");
        edtPrice.setText("");
    }

    private void showToast(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }
}