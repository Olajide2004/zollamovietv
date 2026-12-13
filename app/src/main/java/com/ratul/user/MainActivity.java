package com.ratul.user;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.Intent;
import android.content.SharedPreferences;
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
import android.view.View.*;
import android.view.animation.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.customview.poolingcontainer.*;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.media3.exoplayer.*;
import androidx.media3.exoplayer.dash.*;
import androidx.media3.ui.*;
import androidx.recyclerview.*;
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
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessaging;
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
import androidx.cardview.widget.CardView;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityOptionsCompat;
import androidx.appcompat.app.AppCompatActivity;
import android.provider.Settings;
import android.Manifest;
import android.net.Uri;
import com.google.gson.Gson;

public class MainActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private MainBinding binding;
	private String Token = "";
	private HashMap<String, Object> map = new HashMap<>();
	private String appVersion = "";
	private String fontName = "";
	private String typeace = "";
	private double num = 0;
	private String AppVersion_ = "";
	private String Id = "";
	private boolean check = false;
	private String url = "";
	private String servar = "";
	private String path = "";
	private String protocol = "";
	private String id = "";
	private String ontype = "";
	private String type = "";
	private String Idtype = "";
	private HashMap<String, Object> movies_Map = new HashMap<>();
	private HashMap<String, Object> series_Map = new HashMap<>();
	private String moviesData = "";
	private String seriesData = "";
	private String moviesOrseries = "";
	private String typeId = "";
	private double clickSounds = 0;
	
	private ArrayList<HashMap<String, Object>> movies_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> series_Listmap = new ArrayList<>();
	
	private OnCompleteListener cloudMessaging_onCompleteListener;
	private RequestNetwork Network;
	private RequestNetwork.RequestListener _Network_request_listener;
	private Intent intent = new Intent();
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
	private DatabaseReference Users = _firebase.getReference("Users");
	private ChildEventListener _Users_child_listener;
	private TimerTask timer;
	private SharedPreferences Notif_Permission;
	private SharedPreferences AppVersion;
	private SharedPreferences API_KEY;
	private SharedPreferences Quality;
	private DatabaseReference Movies = _firebase.getReference("Movies");
	private ChildEventListener _Movies_child_listener;
	private SharedPreferences Activity_Switch;
	private DatabaseReference Series = _firebase.getReference("Series");
	private ChildEventListener _Series_child_listener;
	private Intent i = new Intent();
	private SharedPreferences AppTheme;
	private SharedPreferences Permissions;
	private  dynamic;
	private RequestNetwork net;
	private RequestNetwork.RequestListener _net_request_listener;
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	private SharedPreferences setDomainHosting;
	private RequestNetwork MySQL;
	private RequestNetwork.RequestListener _MySQL_request_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = MainBinding.inflate(getLayoutInflater());
		setContentView(binding.getRoot());
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		Network = new RequestNetwork(this);
		Auth = FirebaseAuth.getInstance();
		Notif_Permission = getSharedPreferences("Notif_Permission", Activity.MODE_PRIVATE);
		AppVersion = getSharedPreferences("AppVersion", Activity.MODE_PRIVATE);
		API_KEY = getSharedPreferences("API_KEY", Activity.MODE_PRIVATE);
		Quality = getSharedPreferences("Quality", Activity.MODE_PRIVATE);
		Activity_Switch = getSharedPreferences("Activity_Switch", Activity.MODE_PRIVATE);
		AppTheme = getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		Permissions = getSharedPreferences("Permissions", Activity.MODE_PRIVATE);
		net = new RequestNetwork(this);
		ClickSound = getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		setDomainHosting = getSharedPreferences("setDomainHosting", Activity.MODE_PRIVATE);
		MySQL = new RequestNetwork(this);
		
		cloudMessaging_onCompleteListener = new OnCompleteListener<InstanceIdResult>() {
			@Override
			public void onComplete(Task<InstanceIdResult> task) {
				final boolean _success = task.isSuccessful();
				final String _token = task.isSuccessful() ? task.getResult().getToken() : "";
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_Network_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_Users_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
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
		
		_Movies_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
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
		
		_net_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_MySQL_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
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
		MySQL.startRequestNetwork(RequestNetworkController.GET, "https://web.movies-plus.xyz".concat("/check.php"), "", _MySQL_request_listener);
		try{ Intent intent = getIntent(); Uri data = intent.getData(); url = data.toString();
			Uri uri = Uri.parse(url); String server = uri.getAuthority(); String path = uri.getPath(); String protocol = uri.getScheme(); String id = uri.getQueryParameter("id");
			url = url;
			moviesOrseries = path;
			typeId = id;
		} catch (Exception e){ }
		if (url.equals("")) {
			//Users Side Replace OpenSubtitle Api Key 
			//Api Keys
			API_KEY.edit().putString("Subtitle", "").commit();
			android.content.pm.PackageManager manager = this.getPackageManager();
			try {
				android.content.pm.PackageInfo info = manager.getPackageInfo(this.getPackageName(), 0);
				String packageName = info.packageName;
				int versionCode = info.versionCode;
				AppVersion_ = info.versionName;
				AppVersion.edit().putString("Version", AppVersion_).commit();
			} catch (android.content.pm.PackageManager.NameNotFoundException e) {
				AppVersion.edit().putString("Version", "1.0").commit();
			}
			if (!(Quality.contains("Quality"))) Quality.edit().putString("Quality", "https://image.tmdb.org/t/p/original").commit();
			//Login Setup
			if ((FirebaseAuth.getInstance().getCurrentUser() != null)) {
				FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() {
					@Override
					public void onComplete(@NonNull Task<InstanceIdResult> task) {
						if (task.isSuccessful()) {
							Token = task.getResult().getToken();
							map = new HashMap<>();
							map.put("Token", Token);
							Users.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
						} else {
							//Token Not Recived
						}}});
				if (SketchwareUtil.isConnected(getApplicationContext())) {
					FirebaseMessaging.getInstance().subscribeToTopic("all").addOnCompleteListener(new OnCompleteListener<Void>() {
						@Override
						public void onComplete(@NonNull Task<Void> task) {
							if (task.isSuccessful()) {
								Notif_Permission.edit().putString("Notification", "True").commit();
							} else {
								Notif_Permission.edit().putString("Notification", "False").commit();
							}
						}
					});
				} else {
					SketchwareUtil.showMessage(getApplicationContext(), "No Internet Connection...");
				}
				if (getIntent().hasExtra("id")) {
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
							timer = new TimerTask() {
								@Override
								public void run() {
									runOnUiThread(() -> {
										for (int i = 0; i < movies_Listmap.size(); i++) {
											String pushKey = movies_Listmap.get(i).get("PushKey").toString();
											if (getIntent().getStringExtra("id").equals(pushKey)) {
												intent.setClass(getApplicationContext(), MoviesViewActivity.class);
												intent.putExtra("Notification", "true");
												Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(movies_Listmap.get(i))).commit();
												startActivity(intent);
												break;
											}else{
											}}
									});
								}
							};
							_timer.schedule(timer, 3500);
						}
						@Override
						public void onCancelled(DatabaseError _databaseError) {
						}
					});
				} else {
					if (getIntent().hasExtra("idseries")) {
						Series.addListenerForSingleValueEvent(new ValueEventListener() {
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
								timer = new TimerTask() {
									@Override
									public void run() {
										runOnUiThread(() -> {
											for (int i = 0; i < movies_Listmap.size(); i++) {
												String pushKey = movies_Listmap.get(i).get("PushKey").toString();
												if (getIntent().getStringExtra("idseries").equals(pushKey)) {
													intent.setClass(getApplicationContext(), SeriesViewActivity.class);
													intent.putExtra("Notification", "true");
													Activity_Switch.edit().putString("Series_Map", new Gson().toJson(movies_Listmap.get(i))).commit();
													startActivity(intent);
													break;
												}else{
												}}
										});
									}
								};
								_timer.schedule(timer, 3500);
							}
							@Override
							public void onCancelled(DatabaseError _databaseError) {
							}
						});
					} else {
						timer = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(() -> {
									if (Permissions.getString("Notification", "").equals("True")) {
										if (Permissions.getString("Storage", "").equals("True")) {
											if (Permissions.getString("Install", "").equals("True")) {
												i.setClass(getApplicationContext(), LoadingPageActivity.class);
												i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
												startActivity(i);
												finish();
											} else {
												i.setClass(getApplicationContext(), PermissionsActivity.class);
												i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
												startActivity(i);
												finish();
											}
										} else {
											i.setClass(getApplicationContext(), PermissionsActivity.class);
											i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
											startActivity(i);
											finish();
										}
									} else {
										i.setClass(getApplicationContext(), PermissionsActivity.class);
										i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
										startActivity(i);
										finish();
									}
								});
							}
						};
						_timer.schedule(timer, 3500);
					}
				}
			} else {
				timer = new TimerTask() {
					@Override
					public void run() {
						runOnUiThread(() -> {
							if (Permissions.getString("Notification", "").equals("True")) {
								if (Permissions.getString("Storage", "").equals("True")) {
									if (Permissions.getString("Install", "").equals("True")) {
										i.setClass(getApplicationContext(), WelcomeActivity.class);
										i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
										startActivity(i);
										finish();
									} else {
										i.setClass(getApplicationContext(), PermissionsActivity.class);
										i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
										startActivity(i);
										finish();
									}
								} else {
									i.setClass(getApplicationContext(), PermissionsActivity.class);
									i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
									startActivity(i);
									finish();
								}
							} else {
								i.setClass(getApplicationContext(), PermissionsActivity.class);
								i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
								startActivity(i);
								finish();
							}
						});
					}
				};
				_timer.schedule(timer, 3500);
			}
		} else {
			if (moviesOrseries.equals("/movies/")) {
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
						timer = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(() -> {
									for (int i = 0; i < (int)(movies_Listmap.size()); i++) {
										if ((FirebaseAuth.getInstance().getCurrentUser() != null)) {
											if (SketchwareUtil.isConnected(getApplicationContext())) {
												if (typeId.equals(movies_Listmap.get((int) i).get("PushKey").toString())) {
													intent.setClass(getApplicationContext(), MoviesViewActivity.class);
													intent.putExtra("Notification", "true");
													Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(movies_Listmap.get(i))).commit();
													startActivity(intent);
												} else {
													SketchwareUtil.showMessage(getApplicationContext(), "Link open unsuccessful!");
													finishAffinity();
												}
											} else {
												SketchwareUtil.showMessage(getApplicationContext(), "Link open unsuccessful!");
												finishAffinity();
											}
										} else {
											intent.setClass(getApplicationContext(), WelcomeActivity.class);
											startActivity(intent);
											finish();
										}
									}
								});
							}
						};
						_timer.schedule(timer, 3500);
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			} else {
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
						timer = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(() -> {
									for (int i = 0; i < (int)(series_Listmap.size()); i++) {
										if ((FirebaseAuth.getInstance().getCurrentUser() != null)) {
											if (SketchwareUtil.isConnected(getApplicationContext())) {
												if (typeId.equals(series_Listmap.get((int) i).get("PushKey").toString())) {
													intent.setClass(getApplicationContext(), SeriesViewActivity.class);
													intent.putExtra("Notification", "true");
													Activity_Switch.edit().putString("Series_Map", new Gson().toJson(series_Listmap.get(i))).commit();
													startActivity(intent);
												} else {
													SketchwareUtil.showMessage(getApplicationContext(), "Link open unsuccessful!");
													finishAffinity();
												}
											} else {
												SketchwareUtil.showMessage(getApplicationContext(), "Link open unsuccessful!");
												finishAffinity();
											}
										} else {
											intent.setClass(getApplicationContext(), WelcomeActivity.class);
											startActivity(intent);
											finish();
										}
									}
								});
							}
						};
						_timer.schedule(timer, 3500);
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			}
		}
	}
	
	
	@Override
	public void onStart() {
		super.onStart();
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
			if (checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS) == android.content.pm.PackageManager.PERMISSION_DENIED) {
				//Denied
				Permissions.edit().putString("Notification", "False").commit();
			}else {
				//Granted
				Permissions.edit().putString("Notification", "True").commit();
			}
			if (checkSelfPermission(Manifest.permission.READ_MEDIA_IMAGES) == PackageManager.PERMISSION_DENIED ||
			checkSelfPermission(Manifest.permission.READ_MEDIA_VIDEO) == PackageManager.PERMISSION_DENIED ||
			checkSelfPermission(Manifest.permission.READ_MEDIA_AUDIO) == PackageManager.PERMISSION_DENIED) {
				Permissions.edit().putString("Storage", "False").commit();
			} else {
				Permissions.edit().putString("Storage", "True").commit();
			}
			
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
				if (getPackageManager().canRequestPackageInstalls()) {
					Permissions.edit().putString("Install", "True").commit();
				} else {
					Permissions.edit().putString("Install", "False").commit();
				}
			}
		} else {
			// For Android 10 to Android 12
			if (checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS) == android.content.pm.PackageManager.PERMISSION_DENIED) {
				//Denied
				Permissions.edit().putString("Notification", "False").commit();
			}else {
				//Granted
				Permissions.edit().putString("Notification", "True").commit();
			}
			if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED ||
			checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
				Permissions.edit().putString("Storage", "False").commit();
			} else {
				Permissions.edit().putString("Storage", "True").commit();
			}
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
				if (getPackageManager().canRequestPackageInstalls()) {
					Permissions.edit().putString("Install", "True").commit();
				} else {
					Permissions.edit().putString("Install", "False").commit();
				}
			}
		}
		
	}
	
	@Override
	public void onBackPressed() {
		
	}
	public void _UI() {
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {Window w = this.getWindow();
			w.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
			w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
			w.setStatusBarColor(0xFF008375); w.setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS, WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
		}
		
		Animation animationtextview_m = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
		animationtextview_m.setDuration(1000);
		textview_m.startAnimation(animationtextview_m);
		
		
		Animation animationtextview_o = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
		animationtextview_o.setDuration(1300);
		textview_o.startAnimation(animationtextview_o);
		
		
		Animation animationtextview_v = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
		animationtextview_v.setDuration(1600);
		textview_v.startAnimation(animationtextview_v);
		
		
		Animation animationtextview_i = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
		animationtextview_i.setDuration(1900);
		textview_i.startAnimation(animationtextview_i);
		
		
		Animation animationtextview_e = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
		animationtextview_e.setDuration(2200);
		textview_e.startAnimation(animationtextview_e);
		
		
		Animation animationtextview_1 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
		animationtextview_1.setDuration(2500);
		textview_1.startAnimation(animationtextview_1);
		
		
		if (AppTheme.contains("AppTheme")) {
			if (AppTheme.getString("AppTheme", "").equals("True")) {
				linear_base.setBackgroundColor(0xFFFFFFFF);
				textview_m.setTextColor(0xFF000000);
				textview_o.setTextColor(0xFF000000);
				textview_v.setTextColor(0xFF000000);
				textview_i.setTextColor(0xFF000000);
				textview_e.setTextColor(0xFFF71B24);
				textview_1.setTextColor(0xFFF71B24);
				textview_m.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_o.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_v.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_i.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_e.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
			} else {
				linear_base.setBackgroundColor(0xFF111111);
				textview_m.setTextColor(0xFFFFFFFF);
				textview_o.setTextColor(0xFFFFFFFF);
				textview_v.setTextColor(0xFFFFFFFF);
				textview_i.setTextColor(0xFFFFFFFF);
				textview_e.setTextColor(0xFFF71B24);
				textview_1.setTextColor(0xFFF71B24);
				textview_m.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_o.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_v.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_i.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_e.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
			}
		} else {
			int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
			
			if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
				linear_base.setBackgroundColor(0xFF111111);
				textview_m.setTextColor(0xFFFFFFFF);
				textview_o.setTextColor(0xFFFFFFFF);
				textview_v.setTextColor(0xFFFFFFFF);
				textview_i.setTextColor(0xFFFFFFFF);
				textview_e.setTextColor(0xFFF71B24);
				textview_1.setTextColor(0xFFF71B24);
				textview_m.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_o.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_v.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_i.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_e.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
			} else {
				linear_base.setBackgroundColor(0xFFFFFFFF);
				textview_m.setTextColor(0xFF000000);
				textview_o.setTextColor(0xFF000000);
				textview_v.setTextColor(0xFF000000);
				textview_i.setTextColor(0xFF000000);
				textview_e.setTextColor(0xFFF71B24);
				textview_1.setTextColor(0xFFF71B24);
				textview_m.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_o.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_v.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_i.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_e.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				textview_1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
			}
		}
	}
	
	
	public void _TransitionManager(final View _view, final double _duration) {
		LinearLayout viewgroup =(LinearLayout) _view;
		
		android.transition.AutoTransition autoTransition = new android.transition.AutoTransition(); autoTransition.setDuration((long)_duration); android.transition.TransitionManager.beginDelayedTransition(viewgroup, autoTransition);
	}
	
	
	public void _changeActivityFont(final String _fontname) {
		fontName = "fonts/".concat(_fontname.concat(".ttf"));
		overrideFonts(this,getWindow().getDecorView()); 
	} 
	private void overrideFonts(final android.content.Context context, final View v) {
		
		try {
			Typeface 
			typeace = Typeface.createFromAsset(getAssets(), fontName);;
			if ((v instanceof ViewGroup)) {
				ViewGroup vg = (ViewGroup) v;
				for (int i = 0;
				i < vg.getChildCount();
				i++) {
					View child = vg.getChildAt(i);
					overrideFonts(context, child);
				}
			} else {
				if ((v instanceof TextView)) {
					((TextView) v).setTypeface(typeace);
				} else {
					if ((v instanceof EditText )) {
						((EditText) v).setTypeface(typeace);
					} else {
						if ((v instanceof EditText )) {
							((EditText) v).setTypeface(typeace);
						} else {
							if ((v instanceof Button)) {
								((Button) v).setTypeface(typeace);
							}
						}
					}
				}
			}
		}
		catch(Exception e)
		
		{
			SketchwareUtil.showMessage(getApplicationContext(), "Error Loading Font");
		};
	}
	
	
	public void _clickSound() {
		clickSounds = soundNum.play((int)(1), 1.0f, 1.0f, 1, (int)(0), 1.0f);;
	}
	
}