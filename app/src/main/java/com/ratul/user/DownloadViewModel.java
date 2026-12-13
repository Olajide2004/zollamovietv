package com.ratul.user;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;

/*
* Copyright (c) 2024 Bokku. All rights reserved.
*/

public class DownloadViewModel extends ViewModel {
	private MutableLiveData<List<HashMap<String, Object>>> downloadList = new MutableLiveData<>();
	
	public LiveData<List<HashMap<String, Object>>> getDownloadList() {
		return downloadList;
	}
	
	public void setDownloadList(List<HashMap<String, Object>> list) {
		downloadList.setValue(list);
	}
	
	public void updateProgress(String url, long progressPercent, long totalBytes, long downloadedBytes) {
		List<HashMap<String, Object>> currentList = downloadList.getValue();
		if (currentList != null) {
			for (HashMap<String, Object> item : currentList) {
				if (item.get("url").equals(url)) {
					item.put("progress", progressPercent);
					item.put("totalBytes", totalBytes);
					item.put("downloadedBytes", downloadedBytes);
					break;
				}
			}
			downloadList.setValue(currentList); // Notify observers
		}
	}
	
}
/*
* Copyright (c) 2024 Bokku. All rights reserved.
*/