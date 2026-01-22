package com.example.auditmanagement;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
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
        // IMPORTANT : On charge le design item_visit.xml
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_visit, parent, false);
        return new VisiteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VisiteViewHolder holder, int position) {
        Visite visite = listeVisites.get(position);

        holder.tvSiteName.setText(visite.getNomComplet());
        holder.tvDate.setText("Date: " + visite.getDate());
        holder.tvStatus.setText(visite.getStatut());

        // Gestion des couleurs du badge
        GradientDrawable background = (GradientDrawable) holder.tvStatus.getBackground();
        if (visite.getStatut().equals("Terminé")) {
            background.setColor(Color.parseColor("#4CAF50")); // Vert
        } else if (visite.getStatut().equals("En cours")) {
            background.setColor(Color.parseColor("#2196F3")); // Bleu
        } else {
            background.setColor(Color.parseColor("#808080")); // Gris
        }
    }

    @Override
    public int getItemCount() {
        return listeVisites.size();
    }

    public static class VisiteViewHolder extends RecyclerView.ViewHolder {
        TextView tvSiteName, tvDate, tvStatus;

        public VisiteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSiteName = itemView.findViewById(R.id.tvSiteName);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}