// app/src/main/java/com/example/codingin/HistoryAdapter.java
package com.example.codingin;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    private final List<QuizHistory> histories;

    public HistoryAdapter(List<QuizHistory> histories) {
        this.histories = histories;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        QuizHistory history = histories.get(position);
        holder.tvLevel.setText("Level: " + history.getLevel());
        holder.tvDate.setText(formatTimestamp(history.getTimestamp()));
        holder.tvScore.setText("Skor: " + countCorrect(history) + "/" + history.getQuestions().size());
    }

    @Override
    public int getItemCount() {
        return histories.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvLevel, tvDate, tvScore;

        ViewHolder(View itemView) {
            super(itemView);
            tvLevel = itemView.findViewById(R.id.tvLevel);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvScore = itemView.findViewById(R.id.tvScore);
        }
    }

    private String formatTimestamp(long timestamp) {
        return new SimpleDateFormat("dd MMM yyyy HH:mm", Locale.getDefault()).format(new Date(timestamp));
    }

    private int countCorrect(QuizHistory history) {
        int count = 0;
        for (QuizHistory.QuestionRecord record : history.getQuestions()) {
            if (record.isCorrect()) count++;
        }
        return count;
    }
}