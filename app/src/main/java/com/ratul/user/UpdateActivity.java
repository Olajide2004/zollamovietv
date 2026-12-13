package com.ratul.user;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.*;
import android.graphics.*;
import android.graphics.Typeface;
import android.graphics.drawable.*;
import android.media.*;
import android.media.SoundPool;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.customview.poolingcontainer.*;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.media3.exoplayer.*;
import androidx.media3.exoplayer.dash.*;
import androidx.media3.ui.*;
import androidx.recyclerview.*;
import com.downloader.*;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FileDownloadTask;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.OnProgressListener;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.pierfrancescosoffritti.androidyoutubeplayer.*;
import com.ratul.user.databinding.*;
import java.io.*;
import java.io.File;
import java.text.*;
import java.util.*;
import java.util.HashMap;
import java.util.regex.*;
import org.jetbrains.kotlin.*;
import org.json.*;
import com.google.android.material.snackbar.Snackbar;

public class UpdateActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	private FirebaseStorage _firebase_storage = FirebaseStorage.getInstance();
	
	private UpdateBinding binding;
	private String Url = "";
	private Snackbar snackbar;
	private double clickSounds = 0;
	
	private SharedPreferences AppTheme;
	private DatabaseReference Update = _firebase.getReference("Update");
	private ChildEventListener _Update_child_listener;
	private StorageReference download = _firebase_storage.getReference("download");
	private OnCompleteListener<Uri> _download_upload_success_listener;
	private OnSuccessListener<FileDownloadTask.TaskSnapshot> _download_download_success_listener;
	private OnSuccessListener _download_delete_success_listener;
	private OnProgressListener _download_upload_progress_listener;
	private OnProgressListener _download_download_progress_listener;
	private OnFailureListener _download_failure_listener;
	private SharedPreferences AppVersion;
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = UpdateBinding.inflate(getLayoutInflater());
		setContentView(binding.getRoot());
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED
		|| ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1000);} else {
			initializeLogic();
		}
	}
	
	@Override
	public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
		super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		if (requestCode == 1000) {
			initializeLogic();
		}
	}
	
	private void initialize(Bundle _savedInstanceState) {
		AppTheme = getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		AppVersion = getSharedPreferences("AppVersion", Activity.MODE_PRIVATE);
		ClickSound = getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.materialbuttonDownload.setOnClickListener(_v -> {
			_clickAnimation(binding.materialbuttonDownload);
			binding.progressbar1.setVisibility(View.VISIBLE);
			_firebase_storage.getReferenceFromUrl(Url).getFile(new File(FileUtil.getPublicDir(Environment.DIRECTORY_DOWNLOADS).concat("/Movies+".concat(binding.textviewVersion.getText().toString().concat(".apk"))))).addOnSuccessListener(_download_download_success_listener).addOnFailureListener(_download_failure_listener).addOnProgressListener(_download_download_progress_listener);
		});
		
		_Update_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("Version")) binding.textviewVersion.setText(_childValue.get("Version").toString());
				if (_childValue.containsKey("Description")) binding.textviewDescription.setText(_childValue.get("Description").toString());
				if (_childValue.containsKey("Url")) Url = _childValue.get("Url").toString();
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Update.addChildEventListener(_Update_child_listener);
		
		_download_upload_progress_listener = new OnProgressListener<UploadTask.TaskSnapshot>() {
			@Override
			public void onProgress(UploadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_download_download_progress_listener = new OnProgressListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onProgress(FileDownloadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				binding.progressbar1.setMax((int)100);
				binding.progressbar1.setProgress((int) _progressValue);
			}
		};
		
		_download_upload_success_listener = new OnCompleteListener<Uri>() {
			@Override
			public void onComplete(Task<Uri> _param1) {
				final String _downloadUrl = _param1.getResult().toString();
				
			}
		};
		
		_download_download_success_listener = new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onSuccess(FileDownloadTask.TaskSnapshot _param1) {
				final long _totalByteCount = _param1.getTotalByteCount();
				_install("/Download/Movies+".concat(binding.textviewVersion.getText().toString().concat(".apk")));
				binding.progressbar1.setVisibility(View.GONE);
				// Initialize and show custom Snackbar for canceling
				snackbar = Snackbar.make(binding.linearBase, "Download Successfull !", Snackbar.LENGTH_SHORT);
				snackbar.getView().setBackgroundColor(0xFF28A745); // Set background color
				snackbar.show();
				
			}
		};
		
		_download_delete_success_listener = new OnSuccessListener() {
			@Override
			public void onSuccess(Object _param1) {
				
			}
		};
		
		_download_failure_listener = new OnFailureListener() {
			@Override
			public void onFailure(Exception _param1) {
				final String _message = _param1.getMessage();
				
			}
		};
	}
	
	private void initializeLogic() {
		_UI();
		soundNum = new SoundPool((int)(1), AudioManager.STREAM_MUSIC, 0);
		clickSounds = soundNum.load(getApplicationContext(), R.raw.click, 1);;
	}
	
	
	@Override
	public void onBackPressed() {
		finishAffinity();
	}
	public void _UI() {
		if (AppTheme.contains("AppTheme")) {
			if (AppTheme.getString("AppTheme", "").equals("True")) {
				if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
					Window window = getWindow();
					
					// Clear FLAG_TRANSLUCENT_STATUS and FLAG_TRANSLUCENT_NAVIGATION
					window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
					
					// Set flags for full-screen layout below the status bar only
					window.getDecorView().setSystemUiVisibility(
					View.SYSTEM_UI_FLAG_LAYOUT_STABLE
					| View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);  // Allows layout under status bar, not nav bar
					
					window.setStatusBarColor(Color.TRANSPARENT); // Make status bar transparent
					window.setNavigationBarColor(Color.parseColor("#FFFFFF")); // Keep navigation bar visible (or choose a color)
				}
				binding.linearBase.setBackgroundColor(0xFFFFFFFF);
				binding.textviewM.setTextColor(0xFF000000);
				binding.textviewO.setTextColor(0xFF000000);
				binding.textviewV.setTextColor(0xFF000000);
				binding.textviewI.setTextColor(0xFF000000);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textviewTitle.setTextColor(0xFFF71B24);
				binding.textviewVersion.setTextColor(0xFF000000);
				binding.textviewDescription.setTextColor(0xFF000000);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewVersion.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewDescription.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.materialbuttonDownload.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
			} else {
				if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
					Window window = getWindow();
					
					// Clear FLAG_TRANSLUCENT_STATUS and FLAG_TRANSLUCENT_NAVIGATION
					window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
					
					// Set flags for full-screen layout below the status bar only
					window.getDecorView().setSystemUiVisibility(
					View.SYSTEM_UI_FLAG_LAYOUT_STABLE
					| View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);  // Allows layout under status bar, not nav bar
					
					window.setStatusBarColor(Color.TRANSPARENT); // Make status bar transparent
					window.setNavigationBarColor(Color.parseColor("#FF111111")); // Keep navigation bar visible (or choose a color)
				}
				binding.linearBase.setBackgroundColor(0xFF111111);
				binding.textviewM.setTextColor(0xFFFFFFFF);
				binding.textviewO.setTextColor(0xFFFFFFFF);
				binding.textviewV.setTextColor(0xFFFFFFFF);
				binding.textviewI.setTextColor(0xFFFFFFFF);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textviewTitle.setTextColor(0xFFF71B24);
				binding.textviewVersion.setTextColor(0xFFFFFFFF);
				binding.textviewDescription.setTextColor(0xFFFFFFFF);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewVersion.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewDescription.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.materialbuttonDownload.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
			}
		} else {
			int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
			
			if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
				if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
					Window window = getWindow();
					
					// Clear FLAG_TRANSLUCENT_STATUS and FLAG_TRANSLUCENT_NAVIGATION
					window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
					
					// Set flags for full-screen layout below the status bar only
					window.getDecorView().setSystemUiVisibility(
					View.SYSTEM_UI_FLAG_LAYOUT_STABLE
					| View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);  // Allows layout under status bar, not nav bar
					
					window.setStatusBarColor(Color.TRANSPARENT); // Make status bar transparent
					window.setNavigationBarColor(Color.parseColor("#FF111111")); // Keep navigation bar visible (or choose a color)
				}
				binding.linearBase.setBackgroundColor(0xFF111111);
				binding.textviewM.setTextColor(0xFFFFFFFF);
				binding.textviewO.setTextColor(0xFFFFFFFF);
				binding.textviewV.setTextColor(0xFFFFFFFF);
				binding.textviewI.setTextColor(0xFFFFFFFF);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textviewTitle.setTextColor(0xFFF71B24);
				binding.textviewVersion.setTextColor(0xFFFFFFFF);
				binding.textviewDescription.setTextColor(0xFFFFFFFF);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewVersion.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewDescription.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.materialbuttonDownload.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
			} else {
				if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
					Window window = getWindow();
					
					// Clear FLAG_TRANSLUCENT_STATUS and FLAG_TRANSLUCENT_NAVIGATION
					window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
					
					// Set flags for full-screen layout below the status bar only
					window.getDecorView().setSystemUiVisibility(
					View.SYSTEM_UI_FLAG_LAYOUT_STABLE
					| View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);  // Allows layout under status bar, not nav bar
					
					window.setStatusBarColor(Color.TRANSPARENT); // Make status bar transparent
					window.setNavigationBarColor(Color.parseColor("#FFFFFF")); // Keep navigation bar visible (or choose a color)
				}
				binding.linearBase.setBackgroundColor(0xFFFFFFFF);
				binding.textviewM.setTextColor(0xFF000000);
				binding.textviewO.setTextColor(0xFF000000);
				binding.textviewV.setTextColor(0xFF000000);
				binding.textviewI.setTextColor(0xFF000000);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textviewTitle.setTextColor(0xFFF71B24);
				binding.textviewVersion.setTextColor(0xFF000000);
				binding.textviewDescription.setTextColor(0xFF000000);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewVersion.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewDescription.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.materialbuttonDownload.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
			}
		}
		binding.progressbar1.setVisibility(View.GONE);
	}
	
	
	public void _clickAnimation(final View _view) {
		if (ClickSound.contains("ClickSound")) {
			if (ClickSound.getString("ClickSound", "").equals("True")) {
				clickSounds = soundNum.play((int)(1), 1.0f, 1.0f, 1, (int)(0), 1.0f);;
			} else {
				//
			}
		} else {
			//
		}
		ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
		fade_in.setDuration(300);
		fade_in.setFillAfter(true);
		_view.startAnimation(fade_in);
	}
	
	
	public void _install(final String _apk) {
		String PATH = Environment.getExternalStorageDirectory() + _apk; java.io.File file = new java.io.File(PATH); if(file.exists()) { 	 Intent intent = new Intent(Intent.ACTION_VIEW); 	 intent.setDataAndType(uriFromFile(getApplicationContext(), new java.io.File(PATH)), "application/vnd.android.package-archive"); 	 intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); 	 intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION); 	 try { 		 getApplicationContext().startActivity(intent); 		 } catch (ActivityNotFoundException e) { 		 e.printStackTrace(); 		 Log.e("TAG", "Error in opening the file!"); 		 } 	 }else{ 	 Toast.makeText(getApplicationContext(),"installing",Toast.LENGTH_LONG).show(); 	 } } Uri uriFromFile(Context context, java.io.File file) { if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) { 	 return androidx.core.content.FileProvider.getUriForFile(context,context.getApplicationContext().getPackageName() + ".provider", file); 	 } else { 	 return Uri.fromFile(file); 	 }
	}
	
}