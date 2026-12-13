package com.ratul.user;

import android.os.*;
import android.content.Context;
import android.content.SharedPreferences; // Added import for SharedPreferences
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import android.graphics.*;
import android.graphics.drawable.*;
import android.net.Uri;
import com.downloader.PRDownloader;
import com.downloader.Status;
import com.google.android.material.snackbar.Snackbar;
import java.util.List;
import java.util.HashMap;
import com.bumptech.glide.Glide;

/*
* Copyright (c) 2025 Ratul Hussain. All rights reserved.
*/

public class DownloadAdapter extends BaseAdapter {
    private List<HashMap<String, Object>> downloadList;
    private final LayoutInflater inflater;
    
    // Declare custom Snackbar variable
    private Snackbar snackbar1;

    public DownloadAdapter(Context context, List<HashMap<String, Object>> downloadList) {
        this.downloadList = downloadList;
        this.inflater = LayoutInflater.from(context);
    }
    
    public void updateData(List<HashMap<String, Object>> newDownloadList) {
        this.downloadList.clear();
        this.downloadList.addAll(newDownloadList);
        notifyDataSetChanged();
    }
    
    @Override
    public int getCount() {
        return downloadList.size();
    }
    
    @Override
    public Object getItem(int position) {
        return downloadList.get(position);
    }
    
    @Override
    public long getItemId(int position) {
        return position;
    }
    
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.list_item_download, parent, false);
        }
        
        // Find views
        TextView tvUrl = convertView.findViewById(R.id.tvUrl);
        TextView idDownload = convertView.findViewById(R.id.idDownload);
        TextView textview3 = convertView.findViewById(R.id.textview3);
        ProgressBar progressBar = convertView.findViewById(R.id.progressBar);
        Button btnResumeOrPause = convertView.findViewById(R.id.btnResumeOrPause);
        Button btnCancele = convertView.findViewById(R.id.btnCancele);
        TextView totalSize = convertView.findViewById(R.id.totalSize);
        TextView downloadedSize = convertView.findViewById(R.id.downloadedSize);
        CardView cardPoster = convertView.findViewById(R.id.cardPoster);
        ImageView imagePoster = convertView.findViewById(R.id.imagePoster);
        LinearLayout linear_base = convertView.findViewById(R.id.linear_base);
        
        // Set custom font for TextViews and Buttons
        Typeface typeface = Typeface.createFromAsset(inflater.getContext().getAssets(), "fonts/good_font.ttf");
        tvUrl.setTypeface(typeface);
        idDownload.setTypeface(typeface);
        textview3.setTypeface(typeface);
        totalSize.setTypeface(typeface);
        downloadedSize.setTypeface(typeface);
        btnResumeOrPause.setTypeface(typeface);
        btnCancele.setTypeface(typeface);
        
        // Get SharedPreferences for theme
        SharedPreferences AppTheme = inflater.getContext().getSharedPreferences("AppTheme", Context.MODE_PRIVATE);
        
        // Apply theme based on AppTheme preference
        if (AppTheme.contains("AppTheme")) { 
            if (AppTheme.getString("AppTheme", "").equals("True")) {
                linear_base.setBackground(new GradientDrawable() { 
                    public GradientDrawable getIns(int a, int b) { 
                        this.setCornerRadius(a); 
                        this.setColor(b); 
                        return this; 
                    } 
                }.getIns((int)45, 0xFFFFFFFF));

                // Set text color to white (#FF000000)
                int whiteColor = Color.parseColor("#FF000000");
                tvUrl.setTextColor(whiteColor);
                idDownload.setTextColor(whiteColor);
                textview3.setTextColor(whiteColor);
                totalSize.setTextColor(whiteColor);
                downloadedSize.setTextColor(whiteColor);
            } else {
                linear_base.setBackground(new GradientDrawable() { 
                    public GradientDrawable getIns(int a, int b) { 
                        this.setCornerRadius(a); 
                        this.setColor(b); 
                        return this; 
                    } 
                }.getIns((int)45, 0xFF000000));

                // Set text color to white (#FFFFFF)
                int whiteColor = Color.parseColor("#FFFFFF");
                tvUrl.setTextColor(whiteColor);
                idDownload.setTextColor(whiteColor);
                textview3.setTextColor(whiteColor);
                totalSize.setTextColor(whiteColor);
                downloadedSize.setTextColor(whiteColor);
            }
        } else {
            linear_base.setBackground(new GradientDrawable() { 
                public GradientDrawable getIns(int a, int b) { 
                    this.setCornerRadius(a); 
                    this.setColor(b); 
                    return this; 
                } 
            }.getIns((int)45, 0xFF000000));

            // Set text color to white (#FFFFFF)
            int whiteColor = Color.parseColor("#FFFFFF");
            tvUrl.setTextColor(whiteColor);
            idDownload.setTextColor(whiteColor);
            textview3.setTextColor(whiteColor);
            totalSize.setTextColor(whiteColor);
            downloadedSize.setTextColor(whiteColor);
        }

        // Get the current download item
        HashMap<String, Object> downloadItem = downloadList.get(position);
        String url = (String) downloadItem.get("url");
        String poster = "n/a";
        if (downloadItem.containsKey("poster") && downloadItem.get("poster") != null) {
            poster = (String) downloadItem.get("poster");
        } else {
            poster = "n/a";
        }
        
        // Handle 'id' type conversion
        Object idObject = downloadItem.get("id");
        int ID = -1; // Default value for ID
        if (idObject instanceof Integer) {
            ID = (int) idObject;
        } else if (idObject instanceof Long) {
            ID = ((Long) idObject).intValue(); // Convert Long to int
        } else if (idObject instanceof Double) {
            ID = ((Double) idObject).intValue(); // Convert Double to int
        }
        
        // Handle 'progress' type conversion
        Object progressObject = downloadItem.get("progress");
        int progress = 0; // Default value for progress
        if (progressObject instanceof Integer) {
            progress = (int) progressObject;
        } else if (progressObject instanceof Long) {
            progress = ((Long) progressObject).intValue(); // Convert Long to int
        } else if (progressObject instanceof Double) {
            progress = ((Double) progressObject).intValue(); // Convert Double to int
        }
        
        // Extract the last segment of the URL (file name)
        String lastSegment = Uri.parse(url).getLastPathSegment();
        
        // Load image or default if not available
        if (poster.equals("n/a")) {
            imagePoster.setImageResource(R.drawable.logogray);
        } else {
            Glide.with(inflater.getContext()).load(Uri.parse(poster)).into(imagePoster);
        }
        
        // Set text for URL and progress
        tvUrl.setText(lastSegment);
        idDownload.setText(String.valueOf(ID));
        progressBar.setProgress(progress);
        
        // Handle 'totalBytes' and 'downloadedBytes' type conversion
        long totalBytes = 0;
        Object totalBytesObject = downloadItem.get("totalBytes");
        if (totalBytesObject instanceof Long) {
            totalBytes = (Long) totalBytesObject;
        } else if (totalBytesObject instanceof Double) {
            totalBytes = ((Double) totalBytesObject).longValue(); // Convert Double to long
        }
        
        long downloadedBytes = 0;
        Object downloadedBytesObject = downloadItem.get("downloadedBytes");
        if (downloadedBytesObject instanceof Long) {
            downloadedBytes = (Long) downloadedBytesObject;
        } else if (downloadedBytesObject instanceof Double) {
            downloadedBytes = ((Double) downloadedBytesObject).longValue(); // Convert Double to long
        }
        
        // Set the total size and downloaded size
        totalSize.setText(formatBytes(totalBytes)); // Convert total bytes to human-readable format
        downloadedSize.setText(formatBytes(downloadedBytes)); // Convert downloaded bytes to human-readable format
        
        // Set button text based on the download status
        Status status = PRDownloader.getStatus(ID);
        if (status == Status.RUNNING) {
            btnResumeOrPause.setText("Pause");
        } else if (status == Status.PAUSED) {
            btnResumeOrPause.setText("Resume");
        } else {
            btnResumeOrPause.setText("Start");
        }

        // Create a final variable for the click listener
        final int finalID = ID;
        String path = FileUtil.getPublicDir(Environment.DIRECTORY_DOWNLOADS).concat("/Movies Plus/");
        
        // Set the button click listener for Resume/Pause/Start button
        btnResumeOrPause.setOnClickListener(v -> {
            Status currentStatus = PRDownloader.getStatus(finalID); // Get status using final variable
            if (currentStatus == Status.RUNNING) {
                PRDownloader.pause(finalID);
                // Initialize and show custom Snackbar
                snackbar1 = Snackbar.make(v, "Download Paused", Snackbar.LENGTH_SHORT);
                snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
                snackbar1.show();
            } else if (currentStatus == Status.PAUSED) {
                PRDownloader.resume(finalID);
                // Initialize and show custom Snackbar
                snackbar1 = Snackbar.make(v, "Download Resumed", Snackbar.LENGTH_SHORT);
                snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
                snackbar1.show();
            } else {
                // If the status is neither running nor paused, we can start the download again
                ((HomeActivity) inflater.getContext()).setupDownload(url, path, lastSegment);
                // Initialize and show custom Snackbar
                snackbar1 = Snackbar.make(v, "Starting Download", Snackbar.LENGTH_SHORT);
                snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
                snackbar1.show();
            }
            notifyDataSetChanged(); // Refresh the list to reflect new status
        });
        
        // Set the button click listener for Cancel button
        btnCancele.setOnClickListener(v -> {
            Status currentStatus = PRDownloader.getStatus(finalID);
            if (currentStatus == Status.RUNNING) {
                PRDownloader.cancel(finalID);
                PRDownloader.cleanUp(finalID);
            } else if (currentStatus == Status.PAUSED) {
                PRDownloader.resume(finalID);
                PRDownloader.cancel(finalID);
                PRDownloader.cleanUp(finalID);
            } else {
                ((HomeActivity) inflater.getContext()).setupDownload(url, path, lastSegment);
                PRDownloader.cancel(finalID);
                PRDownloader.cleanUp(finalID);
            }

            // Initialize and show custom Snackbar for canceling
            snackbar1 = Snackbar.make(v, "Download Canceled", Snackbar.LENGTH_SHORT);
            snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
            snackbar1.show();

            notifyDataSetChanged();
        });
        
        return convertView;
    }
    
    // Method to format bytes to a human-readable format
    private String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        char pre = "KMGTPE".charAt(exp - 1);
        return String.format("%.1f %sB", bytes / Math.pow(1024, exp), pre);
    }
}
