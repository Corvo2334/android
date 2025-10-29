package com.example.nguyenhoangtrung;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {
    private List<Contact> contactList;
    private List<Contact> fullList;

    public ContactAdapter(List<Contact> contactList) {
        this.contactList = contactList;
        this.fullList = new ArrayList<>(contactList);
    }
    public void updateData(List<Contact> newList) {
        this.contactList = newList;
        notifyDataSetChanged();
    }



    public void filter(String query) {
        contactList.clear();
        if (query.isEmpty()) {
            contactList.addAll(fullList);
        } else {
            query = query.toLowerCase();
            for (Contact c : fullList) {
                if (c.getName().toLowerCase().contains(query)) {
                    contactList.add(c);
                }
            }
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact c = contactList.get(position);
        holder.tvName.setText(c.getName());
        holder.tvPhone.setText(c.getPhone());
        holder.tvAvatar.setText(String.valueOf(c.getName().charAt(0)).toUpperCase());
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    static class ContactViewHolder extends RecyclerView.ViewHolder {
        TextView tvAvatar, tvName, tvPhone;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAvatar = itemView.findViewById(R.id.tvAvatar);
            tvName = itemView.findViewById(R.id.tvName);
            tvPhone = itemView.findViewById(R.id.tvPhone);
        }
    }
}
