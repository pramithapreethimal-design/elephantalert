package com.mygroup.elephantalert.adapter; // ✅ Your actual package

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.mygroup.elephantalert.databinding.ItemTipBinding; // ✅ ViewBinding import
import com.mygroup.elephantalert.model.Tip; // ✅ Model import
import java.util.List;

public class TipsAdapter extends RecyclerView.Adapter<TipsAdapter.TipViewHolder> {

    private List<Tip> tips;

    // Constructor
    public TipsAdapter(List<Tip> tips) {
        this.tips = tips;
    }

    @NonNull
    @Override
    public TipViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate using ViewBinding
        ItemTipBinding binding = ItemTipBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new TipViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TipViewHolder holder, int position) {
        Tip tip = tips.get(position);
        holder.binding.tvTipIcon.setText(tip.icon);
        holder.binding.tvTipTitle.setText(tip.title);
        holder.binding.tvTipDesc.setText(tip.description);
    }

    @Override
    public int getItemCount() {
        return tips != null ? tips.size() : 0;
    }

    // ViewHolder with ViewBinding
    static class TipViewHolder extends RecyclerView.ViewHolder {
        ItemTipBinding binding;

        TipViewHolder(ItemTipBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}