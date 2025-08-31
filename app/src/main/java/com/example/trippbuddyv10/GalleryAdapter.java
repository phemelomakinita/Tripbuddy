package com.example.trippbuddyv10;

import static com.example.trippbuddyv10.MemoryStore.memoryList;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
public class GalleryAdapter extends RecyclerView.Adapter<GalleryAdapter.ViewHolder> {
    private Context context;
    private List<Uri> imageUris;
    public GalleryAdapter(Context context, List<Uri> imageUris)
    {
        this.context = context;
        this.imageUris = imageUris;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(context).inflate(R.layout.item_gallery, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position)
    {
        Uri imageUri = imageUris.get(position);
        holder.imageView.setImageURI(imageUri);

        holder.imageView.setOnClickListener(v ->
        {
            Intent intent = new Intent(context, FullImageActivity.class);
            intent.putExtra("image_uri", imageUri.toString());

            Memory currentMemory = MemoryStore.memoryList.get(position);
            if(currentMemory.getSongUri() != null)
            {
                intent.putExtra("songUri", currentMemory.getSongUri().toString());
            }
            context.startActivity(intent);
        });
    }
    @Override
    public int getItemCount()
    {
        return imageUris.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder
    {
        ImageView imageView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageViewItem);
        }
    }
}