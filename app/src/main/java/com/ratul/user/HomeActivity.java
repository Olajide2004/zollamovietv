package com.ratul.user;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.*;
import android.graphics.*;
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
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.media3.exoplayer.*;
import androidx.media3.exoplayer.dash.*;
import androidx.media3.ui.*;
import androidx.recyclerview.*;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnAdapterChangeListener;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.downloader.*;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.*;
import com.ratul.user.databinding.*;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.jetbrains.kotlin.*;
import org.json.*;
//Android
import android.content.pm.PackageManager;
import android.Manifest;
import android.provider.Settings;
import androidx.documentfile.provider.DocumentFile;
import java.util.HashMap;
import java.util.List;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
//Downloader
import com.downloader.PRDownloaderConfig;
import com.downloader.Status;
import com.downloader.Progress;
import com.downloader.PRDownloader;
import com.downloader.OnStartOrResumeListener;
import com.downloader.OnProgressListener;
import com.downloader.OnPauseListener;
import com.downloader.OnDownloadListener;
import com.downloader.OnCancelListener;
import com.downloader.Error;
//Gson
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
//Snackbar
import com.google.android.material.snackbar.Snackbar;

public class HomeActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private DownloadAdapter downloadAdapter;
	private long downloadId = -1;
	private static final long UPDATE_INTERVAL = 500;
	private long lastUpdateTimestamp = 0;
	private DownloadViewModel downloadViewModel;
	private HomeBinding binding;
	private double displayWidth = 0;
	private double displayHeight = 0;
	private String posterLink = "";
	private HashMap<String, Object> map = new HashMap<>();
	Snackbar snackbar1;
	private String appVersion = "";
	private boolean data1 = false;
	private boolean data2 = false;
	private double clickSounds = 0;
	
	private ArrayList<HashMap<String, Object>> list_DownloadID = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> movies_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> movies_Listmap_New = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> series_Listmap = new ArrayList<>();
	
	private Intent i = new Intent();
	private FragmentFragmentAdapter Fragment;
	private TimerTask timer;
	private DatabaseReference Admin = _firebase.getReference("Admin");
	private ChildEventListener _Admin_child_listener;
	private Intent intent = new Intent();
	private SharedPreferences Display;
	private SharedPreferences Permissions;
	private SharedPreferences StoragePath;
	private DatabaseReference Users = _firebase.getReference("Users");
	private ChildEventListener _Users_child_listener;
	private FirebaseAuth Auth;
	private OnCompleteListener<AuthResult> _Auth_create_user_listener;
	private OnCompleteListener<AuthResult> _Auth_sign_in_listener;
	private OnCompleteListener<Void> _Auth_reset_password_listener;
	private OnCompleteListener<Void> Auth_updateEmailListener;
	private OnCompleteListener<Void> Auth_updatePasswordListener;
	private OnCompleteListener<Void> Auth_emailVerificationSentListener;
	private OnCompleteListener<Void> Auth_deleteUserListener;
	private OnCompleteListener<Void> Auth_updateProfileListener;
	private OnCompleteListener<AuthResult> Auth_phoneAuthListener;
	private OnCompleteListener<AuthResult> Auth_googleSignInListener;
	private SharedPreferences AppVersion;
	private SharedPreferences Downloads;
	private SharedPreferences Activity_Switch;
	private SharedPreferences AppTheme;
	private DatabaseReference Update = _firebase.getReference("Update");
	private ChildEventListener _Update_child_listener;
	private DatabaseReference Movies = _firebase.getReference("Movies");
	private ChildEventListener _Movies_child_listener;
	private DatabaseReference Series = _firebase.getReference("Series");
	private ChildEventListener _Series_child_listener;
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = HomeBinding.inflate(getLayoutInflater());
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
		Fragment = new FragmentFragmentAdapter(getApplicationContext(), getSupportFragmentManager());
		Display = getSharedPreferences("Display", Activity.MODE_PRIVATE);
		Permissions = getSharedPreferences("Permissions", Activity.MODE_PRIVATE);
		StoragePath = getSharedPreferences("StoragePath", Activity.MODE_PRIVATE);
		Auth = FirebaseAuth.getInstance();
		AppVersion = getSharedPreferences("AppVersion", Activity.MODE_PRIVATE);
		Downloads = getSharedPreferences("Downloads", Activity.MODE_PRIVATE);
		Activity_Switch = getSharedPreferences("Activity_Switch", Activity.MODE_PRIVATE);
		AppTheme = getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		ClickSound = getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.viewpagerMain.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
			@Override
			public void onPageScrolled(int _position, float _positionOffset, int _positionOffsetPixels) {
				
			}
			
			@Override
			public void onPageSelected(int _position) {
				if (_position == 0) {
					_clickAnimation(binding.imageviewHone);
					binding.imageviewHone.setImageResource(R.drawable.home);
					binding.imageviewSearch.setImageResource(R.drawable.search_sel);
					binding.imageviewFavorites.setImageResource(R.drawable.save_sel);
					binding.imageviewSettings.setImageResource(R.drawable.settings_sel);
				}
				if (_position == 1) {
					_clickAnimation(binding.imageviewSearch);
					binding.imageviewHone.setImageResource(R.drawable.home_sel);
					binding.imageviewSearch.setImageResource(R.drawable.search);
					binding.imageviewFavorites.setImageResource(R.drawable.save_sel);
					binding.imageviewSettings.setImageResource(R.drawable.settings_sel);
				}
				if (_position == 2) {
					_clickAnimation(binding.imageviewFavorites);
					binding.imageviewHone.setImageResource(R.drawable.home_sel);
					binding.imageviewSearch.setImageResource(R.drawable.search_sel);
					binding.imageviewFavorites.setImageResource(R.drawable.save);
					binding.imageviewSettings.setImageResource(R.drawable.settings_sel);
				}
				if (_position == 3) {
					_clickAnimation(binding.imageviewSettings);
					binding.imageviewHone.setImageResource(R.drawable.home_sel);
					binding.imageviewSearch.setImageResource(R.drawable.search_sel);
					binding.imageviewFavorites.setImageResource(R.drawable.save_sel);
					binding.imageviewSettings.setImageResource(R.drawable.settings);
				}
			}
			
			@Override
			public void onPageScrollStateChanged(int _scrollState) {
				
			}
		});
		
		binding.navbarHome.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewHone);
			binding.viewpagerMain.setCurrentItem((int)0);
			binding.imageviewHone.setImageResource(R.drawable.home);
			binding.imageviewSearch.setImageResource(R.drawable.search_sel);
			binding.imageviewFavorites.setImageResource(R.drawable.save_sel);
			binding.imageviewSettings.setImageResource(R.drawable.settings_sel);
		});
		
		binding.navbarSearch.setOnClickListener(_v -> {
			_clickAnimation(binding.navbarSearch);
			binding.viewpagerMain.setCurrentItem((int)1);
			binding.imageviewHone.setImageResource(R.drawable.home_sel);
			binding.imageviewSearch.setImageResource(R.drawable.search);
			binding.imageviewFavorites.setImageResource(R.drawable.save_sel);
			binding.imageviewSettings.setImageResource(R.drawable.settings_sel);
		});
		
		binding.navbarFavorites.setOnClickListener(_v -> {
			_clickAnimation(binding.navbarFavorites);
			binding.viewpagerMain.setCurrentItem((int)2);
			binding.imageviewHone.setImageResource(R.drawable.home_sel);
			binding.imageviewSearch.setImageResource(R.drawable.search_sel);
			binding.imageviewFavorites.setImageResource(R.drawable.save);
			binding.imageviewSettings.setImageResource(R.drawable.settings_sel);
		});
		
		binding.navbarSettings.setOnClickListener(_v -> {
			_clickAnimation(binding.navbarSettings);
			binding.viewpagerMain.setCurrentItem((int)3);
			binding.imageviewHone.setImageResource(R.drawable.home_sel);
			binding.imageviewSearch.setImageResource(R.drawable.search_sel);
			binding.imageviewFavorites.setImageResource(R.drawable.save_sel);
			binding.imageviewSettings.setImageResource(R.drawable.settings);
		});
		
		_Admin_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("Maintenance")) {
					if (_childValue.get("Maintenance").toString().equals("True")) {
						timer = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(() -> {
									intent.setClass(getApplicationContext(), MaintenanceActivity.class);
									startActivity(intent);
								});
							}
						};
						_timer.schedule(timer, 2000);
					}
				}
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
		Admin.addChildEventListener(_Admin_child_listener);
		
		_Users_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (FirebaseAuth.getInstance().getCurrentUser().getUid().equals(_childKey)) {
					if (_childValue.containsKey("Status")) {
						if (_childValue.get("Status").toString().equals("InActive")) {
							timer = new TimerTask() {
								@Override
								public void run() {
									runOnUiThread(() -> {
										intent.setClass(getApplicationContext(), BanActivity.class);
										startActivity(intent);
									});
								}
							};
							_timer.schedule(timer, 2000);
						}
					}
				}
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
		Users.addChildEventListener(_Users_child_listener);
		
		_Update_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childValue.containsKey("Version")) {
						if (Double.parseDouble(_childValue.get("Version").toString()) > Double.parseDouble(AppVersion.getString("Version", ""))) {
							intent.setClass(getApplicationContext(), UpdateActivity.class);
							startActivity(intent);
						}
					}
				} catch (Exception e) {
					//Prevent Crash
				}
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
		
		_Movies_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				/*
data1 = true;
*/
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
		Movies.addChildEventListener(_Movies_child_listener);
		
		_Series_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				/*
data2 = true;
*/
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
		Series.addChildEventListener(_Series_child_listener);
		
		Auth_updateEmailListener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		Auth_updatePasswordListener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		Auth_emailVerificationSentListener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		Auth_deleteUserListener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		Auth_phoneAuthListener = task -> {
			final boolean _success = task.isSuccessful();
			final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
			
		};
		
		Auth_updateProfileListener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		Auth_googleSignInListener = task -> {
			final boolean _success = task.isSuccessful();
			final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
			
		};
		
		_Auth_create_user_listener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		_Auth_sign_in_listener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		_Auth_reset_password_listener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			
		};
	}
	
	private void initializeLogic() {
		_UI();
		Movies.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(DataSnapshot _dataSnapshot) {
				movies_Listmap = new ArrayList<>();
				try {
					GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						HashMap<String, Object> _map = _data.getValue(_ind);
						movies_Listmap.add(_map);
					}
				} catch (Exception _e) {
					_e.printStackTrace();
				}
				Series.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						series_Listmap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								series_Listmap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						binding.linearMain.setVisibility(View.VISIBLE);
						binding.linearNavbar.setVisibility(View.VISIBLE);
						binding.progressbarLoading.setVisibility(View.GONE);
						binding.navbarHome.setEnabled(true);
						binding.navbarSearch.setEnabled(true);
						binding.navbarFavorites.setEnabled(true);
						binding.navbarSettings.setEnabled(true);
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			}
			@Override
			public void onCancelled(DatabaseError _databaseError) {
			}
		});
		try {
			binding.viewpagerMain.setOffscreenPageLimit((int)4);
			Fragment.setTabCount(4);
			binding.viewpagerMain.setAdapter(Fragment);
			DisplayMetrics displayMetrics = new DisplayMetrics();
			getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
			displayHeight = displayMetrics.heightPixels;
			displayWidth = displayMetrics.widthPixels;
			Display.edit().putString("Width", String.valueOf((long)(displayWidth))).commit();
			_download_path(FileUtil.getPublicDir(Environment.DIRECTORY_DOWNLOADS).concat("/Movies Plus/"));
			_download_path(FileUtil.getPublicDir(Environment.DIRECTORY_DOWNLOADS).concat("/Movies Puls/Subtitles/"));
		} catch (Exception e) {
			//Prevent Crash
		}
		PRDownloaderConfig config = PRDownloaderConfig.newBuilder()
		.setReadTimeout(180_000)  // 3 minutes
		.setConnectTimeout(180_000)  // 3 minutes
		.setDatabaseEnabled(true)
		.build();
		PRDownloader.initialize(this, config);
		if (Downloads.contains("Downloads")) list_DownloadID = new Gson().fromJson(Downloads.getString("Downloads", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
		try {
			if (list_DownloadID != null) {
				for (HashMap<String, Object> item : list_DownloadID) {
					Object idObject = item.get("id");
					if (idObject instanceof Double) {
						double idDouble = (Double) idObject;
						item.put("id", (int) idDouble);
					} else if (idObject instanceof Number) {
						item.put("id", ((Number) idObject).intValue());
					}
					
					Object progressObject = item.get("progress");
					if (progressObject instanceof Double) {
						double progressDouble = (Double) progressObject;
						item.put("progress", (int) progressDouble);
					} else if (progressObject instanceof Number) {
						item.put("progress", ((Number) progressObject).intValue());
					}
					
					Object downloadedSizeObject = item.get("downloadedSize");
					if (downloadedSizeObject instanceof Double) {
						item.put("downloadedSize", ((Double) downloadedSizeObject).longValue());
					} else if (downloadedSizeObject instanceof Number) {
						item.put("downloadedSize", ((Number) downloadedSizeObject).longValue());
					}
					
					Object totalSizeObject = item.get("totalSize");
					if (totalSizeObject instanceof Double) {
						item.put("totalSize", ((Double) totalSizeObject).longValue());
					} else if (totalSizeObject instanceof Number) {
						item.put("totalSize", ((Number) totalSizeObject).longValue());
					}
					
					if (!item.containsKey("poster") || item.get("poster") == null) { 
						item.put("poster", "n/a"); 
					}
					
					downloadAdapter = new DownloadAdapter(this, list_DownloadID);
				}
			}
		} catch (Exception e) {
			SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
		}
		String url = "";
		int progressPercent = 0;
		long totalBytes = 0;
		long downloadedBytes = 0;
		downloadViewModel = new ViewModelProvider(this).get(DownloadViewModel.class);
		downloadViewModel.setDownloadList(list_DownloadID);
		downloadViewModel.updateProgress(url, progressPercent, totalBytes, downloadedBytes);
	}
	
	public void startDownload(final String url) {
		if (url.isEmpty()) {
			// Initialize and show custom Snackbar for canceling
			snackbar1 = Snackbar.make(linear_base, "Please enter a valid URL", Snackbar.LENGTH_SHORT);
			snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
			snackbar1.show();
			return;
		}
		String dirPath = FileUtil.getPublicDir(Environment.DIRECTORY_DOWNLOADS).concat("/MoviesMV/");
		String fileName = Uri.parse(url).getLastPathSegment();
		
		int currentDownloadId = -1;
		boolean downloadExists = false;
		int position = -1;
		for (int i = 0; i < list_DownloadID.size(); i++) {
			HashMap<String, Object> item = list_DownloadID.get(i);
			
			if (item.get("url").equals(url)) {
				currentDownloadId = Integer.parseInt(item.get("id").toString());
				downloadExists = true;
				position = i;
				
				break;
			}
			
		}
		if (downloadExists) {
			Status status = PRDownloader.getStatus(currentDownloadId);
			if (status == Status.RUNNING) {
				PRDownloader.pause(currentDownloadId);
				return;
			} else if (status == Status.PAUSED) {
				PRDownloader.resume(currentDownloadId);
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(linear_base, "Download Resumed", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
				snackbar1.show();
				return;
			} else if (status == Status.UNKNOWN) {
				setupDownload(url, dirPath, fileName);
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(linear_base, "Restarting Download", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
				snackbar1.show();
				return;
			}
		}
		else {
			setupDownload(url, dirPath, fileName);
		}
		if (!downloadExists || position == -1) {
			map = new HashMap<>();
			map.put("url", url);
			map.put("id", (int) downloadId);
			map.put("poster", posterLink);
			list_DownloadID.add(map);
			Downloads.edit().putString("Downloads", new Gson().toJson(list_DownloadID)).apply();
			//downloadViewModel.setDownloadList(list_DownloadID);
			// Initialize and show custom Snackbar for canceling
			snackbar1 = Snackbar.make(linear_base, "Starting Download", Snackbar.LENGTH_SHORT);
			snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
			snackbar1.show();
		}
	}
	public void setupDownload(String url, String dirPath, String fileName) {
		downloadId = PRDownloader.download(url, dirPath, fileName)
		.build()
		.setOnStartOrResumeListener(() -> {
			
		})
		.setOnPauseListener(() -> {
			// Initialize and show custom Snackbar for canceling
			snackbar1 = Snackbar.make(linear_base, "Download Paused", Snackbar.LENGTH_SHORT);
			snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
			snackbar1.show();
		})
		.setOnCancelListener(() -> {
			// Initialize and show custom Snackbar for canceling
			snackbar1 = Snackbar.make(linear_base, "Download Canceled", Snackbar.LENGTH_SHORT);
			snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
			snackbar1.show();
			removeDownloadFromList(url);
			Downloads.edit().putString("Downloads", new Gson().toJson(list_DownloadID)).apply();
			downloadViewModel.setDownloadList(list_DownloadID);
		})
		.setOnProgressListener(progress -> {
			long currentTime = System.currentTimeMillis();
			if (currentTime - lastUpdateTimestamp >= UPDATE_INTERVAL) {
				lastUpdateTimestamp = currentTime;
				long progressPercent = progress.currentBytes * 100 / progress.totalBytes;
				long downloadedBytes = progress.currentBytes;
				long totalBytes = progress.totalBytes;
				downloadViewModel.updateProgress(url, progressPercent, totalBytes, downloadedBytes);
				updateProgressInList(url, progressPercent, totalBytes, downloadedBytes);
				Downloads.edit().putString("Downloads", new Gson().toJson(list_DownloadID)).apply();
			}
		})
		.start(new OnDownloadListener() {
			@Override
			public void onDownloadComplete() {
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(linear_base, "Download Completed", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
				snackbar1.show();
				removeDownloadFromList(url);
				Downloads.edit().putString("Downloads", new Gson().toJson(list_DownloadID)).apply();
				downloadViewModel.setDownloadList(list_DownloadID);
			}
			
			@Override
			public void onError(Error error) {
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(linear_base, "Download Completed", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
				snackbar1.show();
				removeDownloadFromList(url);
				Downloads.edit().putString("Downloads", new Gson().toJson(list_DownloadID)).apply();
				downloadViewModel.setDownloadList(list_DownloadID);
			}
		});
	}
	private void removeDownloadFromList(String url) {
		for (int i = 0; i < list_DownloadID.size(); i++) {
			if (list_DownloadID.get(i).get("url").equals(url)) {
				list_DownloadID.remove(i); // Remove the entry from the list
				Downloads.edit().putString("Downloads", new Gson().toJson(list_DownloadID)).apply();
				
				if (downloadAdapter != null) { // Check if downloadAdapter is not null
					downloadAdapter.notifyDataSetChanged();
				}
				
				break; // Exit loop after removing
			}
		}
		
	}
	private void updateProgressInList(String url, long progressPercent, long totalBytes, long downloadedBytes) {
		for (Map<String, Object> item : list_DownloadID) {
			if (item.get("url").equals(url)) {
				item.put("progress", progressPercent);
				item.put("totalBytes", totalBytes);
				item.put("downloadedBytes", downloadedBytes);
				break;
			}
		}
	}
	
	{
	}
	
	public class FragmentFragmentAdapter extends FragmentStatePagerAdapter {
		// This class is deprecated, you should migrate to ViewPager2:
		// https://developer.android.com/reference/androidx/viewpager2/widget/ViewPager2
		Context context;
		int tabCount;
		
		public FragmentFragmentAdapter(Context context, FragmentManager manager) {
			super(manager);
			this.context = context;
		}
		
		public void setTabCount(int tabCount) {
			this.tabCount = tabCount;
		}
		
		@Override
		public int getCount() {
			return tabCount;
		}
		
		@Override
		public CharSequence getPageTitle(int _position) {
			return "";
		}
		
		
		@Override
		public Fragment getItem(int _position) {
			if (_position == 0) return new HomeNavFragmentActivity();
			if (_position == 1) return new SearchNavFragmentActivity();
			if (_position == 2) return new FavoritesNavFragmentActivity();
			if (_position == 3) return new SittingsNavFragmentActivity();
			return new Fragment();
		}
		
	}
	
	@Override
	public void onBackPressed() {
		finishAffinity();
	}
	
	
	@Override
	public void onResume() {
		super.onResume();
		if (Activity_Switch.contains("Download")) {
			String url  = Activity_Switch.getString("Download", "");
			posterLink = Activity_Switch.getString("Poster", "");
			startDownload(url);
			Activity_Switch.edit().remove("Download").commit();
			Activity_Switch.edit().remove("Poster").commit();
			binding.navbarSettings.performClick();
		}
	}
	
	@Override
	public void onStart() {
		super.onStart();
		soundNum = new SoundPool((int)(1), AudioManager.STREAM_MUSIC, 0);
		clickSounds = soundNum.load(getApplicationContext(), R.raw.click, 1);;
	}
	public void _UI() {
		RelativeLayout rl = new RelativeLayout(this); RelativeLayout.LayoutParams lparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.MATCH_PARENT); rl.setLayoutParams(lparams); linear_base.removeAllViews(); 
		rl.addView(linear_main);
		rl.addView(linear_navbar);
		linear_base.addView(rl);
		binding.linearNavbarIn.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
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
				binding.linearShadow.setBackgroundResource(R.drawable.n_w);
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
				binding.linearShadow.setBackgroundResource(R.drawable.n_b);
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
				binding.linearShadow.setBackgroundResource(R.drawable.n_b);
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
				binding.linearShadow.setBackgroundResource(R.drawable.n_w);
			}
		}
		binding.linearMain.setVisibility(View.GONE);
		binding.linearNavbar.setVisibility(View.VISIBLE);
		binding.progressbarLoading.setVisibility(View.VISIBLE);
		binding.navbarHome.setEnabled(false);
		binding.navbarSearch.setEnabled(false);
		binding.navbarFavorites.setEnabled(false);
		binding.navbarSettings.setEnabled(false);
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
	
	
	public void _download_path(final String _file_path) {
		if (!(FileUtil.isExistFile(_file_path))) FileUtil.makeDir(_file_path);
	}
	
}