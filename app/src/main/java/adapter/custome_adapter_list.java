package adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.diya.incometracker.R;

import java.util.ArrayList;
import java.util.List;

import model.custome_model_list;

public class custome_adapter_list extends ArrayAdapter<custome_model_list>{
private Context context;
private int resource;
private ArrayList<custome_model_list> Custome;

    @Nullable
    @Override
    public custome_model_list getItem(int position) {
        return super.getItem(position);
    }

    @Override
    public int getCount() {
        return super.getCount();
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater=LayoutInflater.from(context);
        View rowView = inflater.inflate(R.layout.custome_layout, null, true);

        custome_model_list model = Custome.get(position);

        // Bind views (replace these IDs with actual IDs from your custome_layout.xml)
        TextView idView = rowView.findViewById(R.id.txt_id);
        TextView nameview = rowView.findViewById(R.id.txt_name);
        TextView accountview = rowView.findViewById(R.id.txt_account);
        TextView categoryView = rowView.findViewById(R.id.txt_category);
        TextView notesview = rowView.findViewById(R.id.txt_notes);
        TextView dateView = rowView.findViewById(R.id.txt_date);
        TextView amountView = rowView.findViewById(R.id.txt_amount);


        // Set data
        idView.setText(String.valueOf(model.getID()));
        nameview.setText(model.getName());
        accountview.setText(model.getAccount());
        categoryView.setText(model.getCategory());
        notesview.setText(model.getNotes());
        dateView.setText(model.getDate());
        amountView.setText(String.valueOf(model.getAmount()));


        return rowView;
    }

    public custome_adapter_list(@NonNull Context context, int resource, ArrayList<custome_model_list> custome) {
        super(context, resource, custome);
        this.context = context;
        this.resource = resource;
        Custome = custome;
    }
}



