package com.ratul.user;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.ClipData;
import android.content.Intent;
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
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.jetbrains.kotlin.*;
import org.json.*;
//Snackbar
import com.google.android.material.snackbar.Snackbar;

public class WelcomeActivity extends AppCompatActivity {
	
	public final int REQ_CD_EMAIL_PICKER = 101;
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private WelcomeBinding binding;
	private String email = "";
	private String pass = "";
	private HashMap<String, Object> map = new HashMap<>();
	private String Token = "";
	private Snackbar snackbar1;
	private double clickSounds = 0;
	
	private Intent page = new Intent();
	private SharedPreferences AppTheme;
	private Intent email_picker = new Intent(Intent.ACTION_GET_CONTENT);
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
	private SharedPreferences Notif_Permission;
	private TimerTask time;
	private OnCompleteListener cloudMessge_onCompleteListener;
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = WelcomeBinding.inflate(getLayoutInflater());
		setContentView(binding.getRoot());
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.READ_EXTERNAL_STORAGE}, 1000);} else {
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
		email_picker.setType("*/*");
		email_picker.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
		Auth = FirebaseAuth.getInstance();
		Notif_Permission = getSharedPreferences("Notif_Permission", Activity.MODE_PRIVATE);
		ClickSound = getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.linearButton.setOnClickListener(_v -> {
			_clickAnimation(binding.linearButton);
			page.setClass(getApplicationContext(), LoginActivity.class);
			page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
			startActivity(page);
		});
		
		binding.linearGoogle.setOnClickListener(_v -> {
			_clickAnimation(binding.linearGoogle);
			Intent intent = com.google.android.gms.common.AccountPicker.newChooseAccountIntent(null, null, new String[]{"com.google"}, false, null, null, null, null); startActivityForResult(intent, 94);
		});
		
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
		
		_Auth_create_user_listener = task -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			if (_success) {
				map = new HashMap<>();
				map.put("Username", "Movies+");
				map.put("Email", email);
				map.put("Password", pass);
				map.put("UID", FirebaseAuth.getInstance().getCurrentUser().getUid());
				map.put("Status", "Active");
				map.put("Notification_count", "0");
				map.put("Profile", "Profile_1");
				map.put("Gender", "Male");
				map.put("DeviceID", binding.Id.getText().toString());
				Users.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
				FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() {
					@Override
					public void onComplete(@NonNull Task<InstanceIdResult> task) {
						if (task.isSuccessful()) {
							Token = task.getResult().getToken();
							map = new HashMap<>();
							map.put("Token", Token);
							Users.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
						} else {
							
						}}});
				if (SketchwareUtil.isConnected(getApplicationContext())) {
					FirebaseMessaging.getInstance().subscribeToTopic("all").addOnCompleteListener(new OnCompleteListener<Void>() {
						@Override
						public void onComplete(@NonNull Task<Void> task) {
							if (task.isSuccessful()) {
								Notif_Permission.edit().putString("-Notification", "True").commit();
							} else {
								Notif_Permission.edit().putString("-Notification", "False").commit();
							}
						}
					});
				} else {
					SketchwareUtil.showMessage(getApplicationContext(), "No Internet Connection...");
				}
				_TransitionManager(binding.view2, 300);
				page.setClass(getApplicationContext(), HomeActivity.class);
				page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				startActivity(page);
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.view2, "Account create successful!", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
				snackbar1.show();
				
			} else {
				_TransitionManager(binding.view2, 300);
				if (_errorMessage.equals("The email address is already in use by another account.")) Auth.signInWithEmailAndPassword(email, pass).addOnCompleteListener(WelcomeActivity.this, _Auth_sign_in_listener);
			}
		};
		
		_Auth_sign_in_listener = task -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			if (_success) {
				FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() {
					@Override
					public void onComplete(@NonNull Task<InstanceIdResult> task) {
						if (task.isSuccessful()) {
							Token = task.getResult().getToken();
							map = new HashMap<>();
							map.put("Token", Token);
							map.put("DeviceID", binding.Id.getText().toString());
							Users.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
						} else {
							
						}}});
				if (SketchwareUtil.isConnected(getApplicationContext())) {
					FirebaseMessaging.getInstance().subscribeToTopic("all").addOnCompleteListener(new OnCompleteListener<Void>() {
						@Override
						public void onComplete(@NonNull Task<Void> task) {
							if (task.isSuccessful()) {
								Notif_Permission.edit().putString("-Notification", "True").commit();
							} else {
								Notif_Permission.edit().putString("-Notification", "False").commit();
							}
						}
					});
				} else {
					SketchwareUtil.showMessage(getApplicationContext(), "No Internet Connection...");
				}
				page.setClass(getApplicationContext(), HomeActivity.class);
				page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				startActivity(page);
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.view2, "Login successful!", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
				snackbar1.show();
				
				_TransitionManager(binding.view2, 300);
			} else {
				_TransitionManager(binding.view2, 300);
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.view2, _errorMessage, Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
				snackbar1.show();
				
			}
		};
		
		_Auth_reset_password_listener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			
		};
	}
	
	private void initializeLogic() {
		_UI();
		binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textview7.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
		binding.textview6.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
	}
	public void _onAccountPicked(final String _email, final String _password) {
		email = _email;
		pass = _password;
		_TransitionManager(binding.view2, 300);
		Auth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener(WelcomeActivity.this, _Auth_create_user_listener);
		}
	{
	}
	
	@Override
	protected void onActivityResult(int _requestCode, int _resultCode, Intent _data) {
		super.onActivityResult(_requestCode, _resultCode, _data);
		
		switch (_requestCode) {
			case REQ_CD_EMAIL_PICKER:
			if (_resultCode == Activity.RESULT_OK) {
				ArrayList<String> _filePath = new ArrayList<>();
				if (_data != null) {
					if (_data.getClipData() != null) {
						for (int _index = 0; _index < _data.getClipData().getItemCount(); _index++) {
							ClipData.Item _item = _data.getClipData().getItemAt(_index);
							_filePath.add(FileUtil.convertUriToFilePath(getApplicationContext(), _item.getUri()));
						}
					}
					else {
						_filePath.add(FileUtil.convertUriToFilePath(getApplicationContext(), _data.getData()));
					}
				}
			}; break; case 94: try { _onAccountPicked(_data.getStringExtra(android.accounts.AccountManager.KEY_ACCOUNT_NAME).toString(), _data.getStringExtra(android.accounts.AccountManager.KEY_ACCOUNT_TYPE).toString()); } catch (Exception e) { }; if (false) {
			}
			else {
				
			}
			break;
			default:
			break;
		}
	}
	
	@Override
	public void onBackPressed() {
		finish();
	}
	
	
	@Override
	public void onStart() {
		super.onStart();
		soundNum = new SoundPool((int)(1), AudioManager.STREAM_MUSIC, 0);
		clickSounds = soundNum.load(getApplicationContext(), R.raw.click, 1);;
	}
	public void _UI() {
		binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFF0714F3));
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
					window.setNavigationBarColor(Color.parseColor("#FFFFFFF")); // Keep navigation bar visible (or choose a color)
				}
				binding.background.setBackgroundColor(0xFFFFFFFF);
				binding.view3.setBackgroundResource(R.drawable.bg_s_white);
				binding.textviewM.setTextColor(0xFF000000);
				binding.textviewO.setTextColor(0xFF000000);
				binding.textviewV.setTextColor(0xFF000000);
				binding.textviewI.setTextColor(0xFF000000);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textview7.setTextColor(0xFF000000);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.textview6.setTextColor(0xFF000000);
				binding.imageview2.setImageResource(R.drawable.googleb);
				binding.textview7.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview6.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.linearGoogle.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFF000000, Color.TRANSPARENT));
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
				binding.background.setBackgroundColor(0xFF111111);
				binding.view3.setBackgroundResource(R.drawable.bg_s_black);
				binding.textviewM.setTextColor(0xFFFFFFFF);
				binding.textviewO.setTextColor(0xFFFFFFFF);
				binding.textviewV.setTextColor(0xFFFFFFFF);
				binding.textviewI.setTextColor(0xFFFFFFFF);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textview7.setTextColor(0xFFFFFFFF);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.textview6.setTextColor(0xFFFFFFFF);
				binding.imageview2.setImageResource(R.drawable.google);
				binding.textview7.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview6.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.linearGoogle.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFFFFFFF, Color.TRANSPARENT));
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
				binding.background.setBackgroundColor(0xFF111111);
				binding.view3.setBackgroundResource(R.drawable.bg_s_black);
				binding.textviewM.setTextColor(0xFFFFFFFF);
				binding.textviewO.setTextColor(0xFFFFFFFF);
				binding.textviewV.setTextColor(0xFFFFFFFF);
				binding.textviewI.setTextColor(0xFFFFFFFF);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textview7.setTextColor(0xFFFFFFFF);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.textview6.setTextColor(0xFFFFFFFF);
				binding.imageview2.setImageResource(R.drawable.google);
				binding.textview7.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview6.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.linearGoogle.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFFFFFFF, Color.TRANSPARENT));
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
					window.setNavigationBarColor(Color.parseColor("#FFFFFFF")); // Keep navigation bar visible (or choose a color)
				}
				binding.background.setBackgroundColor(0xFFFFFFFF);
				binding.view3.setBackgroundResource(R.drawable.bg_s_white);
				binding.textviewM.setTextColor(0xFF000000);
				binding.textviewO.setTextColor(0xFF000000);
				binding.textviewV.setTextColor(0xFF000000);
				binding.textviewI.setTextColor(0xFF000000);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textview7.setTextColor(0xFF000000);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.textview6.setTextColor(0xFF000000);
				binding.imageview2.setImageResource(R.drawable.googleb);
				binding.textview7.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview6.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.linearGoogle.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFF000000, Color.TRANSPARENT));
			}
		}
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
	
	
	public void _TransitionManager(final View _view, final double _duration) {
		LinearLayout viewgroup =(LinearLayout) _view;
		
		android.transition.AutoTransition autoTransition = new android.transition.AutoTransition(); autoTransition.setDuration((long)_duration); android.transition.TransitionManager.beginDelayedTransition(viewgroup, autoTransition);
	}
	
}