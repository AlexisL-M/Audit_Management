package com.example.auditmanagement;

import android.content.Intent;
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
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_visit, parent, false);
        return new VisiteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VisiteViewHolder holder, int position) {
        Visite visite = listeVisites.get(position);

        // On affiche l'ID et le nom du site
        String texteAffichage = "[" + visite.getSiteId() + "] " + visite.getNomComplet();
        holder.tvSiteName.setText(texteAffichage);

        holder.tvDate.setText("Date: " + visite.getDate());

        // Quand on clique on arrive sur la page de détail de l'audit
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(v.getContext(), ResumeAuditActivity.class);
                intent.putExtra("audit_selectionne", visite);
                v.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listeVisites.size();
    }

    public static class VisiteViewHolder extends RecyclerView.ViewHolder {
        TextView tvSiteName, tvDate;

        public VisiteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSiteName = itemView.findViewById(R.id.tvSiteName);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}