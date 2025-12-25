package com.diya.incometracker;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import DataBase.database;

public class category extends AppCompatActivity {
    private Button categorybtn , categorydeletebtn;
    private TableLayout tableLayout;

    public void AlertBox()
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);


        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);


        builder.setTitle("ADD Category & Credit");
// Set up the input
        final EditText input = new EditText(this);
        input.setHint("Category Name");
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        layout.addView(input);

//     Radio Button
        RadioGroup radioGroup = new RadioGroup(this);
        radioGroup.setOrientation(RadioGroup.HORIZONTAL);

// Create RadioButtons
        RadioButton rbTrue = new RadioButton(this);
        rbTrue.setText("Credit");

        RadioButton rbFalse = new RadioButton(this);
        rbFalse.setText("Not Credit");

// Add RadioButtons to RadioGroup
        radioGroup.addView(rbTrue);
        radioGroup.addView(rbFalse);

        layout.addView(radioGroup);

        builder.setView(layout);

// Set up the buttons
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String category = input.getText().toString();


                int selectedId = radioGroup.getCheckedRadioButtonId();
                boolean isCredit = false;  // default

                if(selectedId == rbTrue.getId()){
                    isCredit = true;
                } else if(selectedId == rbFalse.getId()){
                    isCredit = false;
                }
                //database connection
                database db = new database(category.this);
//                db.CategoryInsert("Education" , true);
                if (db.isCategoryExists(category)) {
                    Toast.makeText(category.this, "Category already exists", Toast.LENGTH_SHORT).show();
                } else {
                    db.CategoryInsert(category, isCredit);
                    db.fillCategoryTable(tableLayout);
                    Toast.makeText(category.this, "Category added", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });


        builder.show();


    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_category);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
            categorybtn =findViewById(R.id.categorybtn);
            tableLayout = findViewById(R.id.tablelayout);
            categorydeletebtn = findViewById(R.id.categorydeletebtn);

            database db = new database(category.this);
            db.fillCategoryTable(tableLayout);

            categorybtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AlertBox();
                }
            });

            categorydeletebtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {


                    int rowCount = tableLayout.getChildCount();
                    String selectedId = null;

                    boolean anyChecked = false;
                    // Skip row 0 if it's a header
                    for (int i = 1; i < rowCount; i++) {
                        TableRow row = (TableRow) tableLayout.getChildAt(i);

                        // Checkbox is at index 4 (as per your fillCategoryTable)
                        CheckBox checkBox = (CheckBox) row.getChildAt(4);

                        if (checkBox.isChecked()) {

                            anyChecked = true;

                            TextView idTextView = (TextView) row.getChildAt(0); // ID is in first column
                            int cid = Integer.parseInt(idTextView.getText().toString());

                            db.deleteCategoryById(cid);
                        }
                    }

                    if (anyChecked) {
                        Toast.makeText(category.this, "Selected categories deleted", Toast.LENGTH_SHORT).show();
                        db.fillCategoryTable(tableLayout);  // Refresh table after deletion
                    } else {
                        Toast.makeText(category.this, "No category selected", Toast.LENGTH_SHORT).show();
                    }
                }
            });

        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}