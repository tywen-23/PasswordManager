package my.edu.passwordmanager.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import my.edu.passwordmanager.R;
import my.edu.passwordmanager.model.PasswordEntry;

public class PasswordAdapter extends RecyclerView.Adapter<PasswordAdapter.ViewHolder> {

    private List<PasswordEntry> entryList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEditClick(PasswordEntry entry);
        void onDeleteClick(PasswordEntry entry);
    }

    public PasswordAdapter(List<PasswordEntry> entryList, OnItemClickListener listener) {
        this.entryList = entryList;
        this.listener = listener;
    }

    public void setEntries(List<PasswordEntry> entries) {
        this.entryList = entries;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_password, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PasswordEntry entry = entryList.get(position);
        holder.tvInitial.setText(String.valueOf(entry.getSiteName().charAt(0)).toUpperCase());
        holder.tvSiteName.setText(entry.getSiteName());
        holder.tvUsername.setText(entry.getUsername());
        holder.tvPassword.setText("••••••••");
        holder.btnEdit.setOnClickListener(v -> listener.onEditClick(entry));
        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(entry));
    }

    @Override
    public int getItemCount() {
        return entryList == null ? 0 : entryList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvInitial, tvSiteName, tvUsername, tvPassword;
        ImageButton btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInitial = itemView.findViewById(R.id.tvInitial);
            tvSiteName = itemView.findViewById(R.id.tvSiteName);
            tvUsername = itemView.findViewById(R.id.tvUsername);
            tvPassword = itemView.findViewById(R.id.tvPassword);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}