package com.example.auditmanagement;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class VisiteAdapter extends RecyclerView.Adapter<VisiteAdapter.VisiteViewHolder> {

    private List<Visite> listeVisites;

    public VisiteAdapter(List<Visite> listeVisites) {
        this.listeVisites = listeVisites;
    }

    @NonNull
    @Override
    public VisiteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Charge le fichier XML (design d'une ligne)
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_visit, parent, false);
        return new VisiteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VisiteViewHolder holder, int position) {
        Visite visite = listeVisites.get(position);

        // On affiche seulement le nom et la date
        holder.tvSiteName.setText(visite.getNomComplet());
        holder.tvDate.setText("Date: " + visite.getDate());
    }

    @Override
    public int getItemCount() {
        return listeVisites.size();
    }

    public void setFilteredList(List<Visite> filteredList) {
        this.listeVisites = filteredList;
        notifyDataSetChanged();
    }

    public static class VisiteViewHolder extends RecyclerView.ViewHolder {
        TextView tvSiteName, tvDate; // J'ai retiré tvStatus

        public VisiteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSiteName = itemView.findViewById(R.id.tvSiteName);
            tvDate = itemView.findViewById(R.id.tvDate);
            // J'ai retiré la ligne tvStatus ici aussi
        }
    }
}