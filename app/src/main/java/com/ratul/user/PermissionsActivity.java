package com.ratul.user;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.Intent;
import android.content.SharedPreferences;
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
import com.pierfrancescosoffritti.androidyoutubeplayer.*;
import com.ratul.user.databinding.*;
import java.io.*;
import java.text.*;
import java.util.*;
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
//Snackbar
import com.google.android.material.snackbar.Snackbar;

public class PermissionsActivity extends AppCompatActivity {
	
	private PermissionsBinding binding;
	private Snackbar snackbar1;
	private double clickSounds = 0;
	
	private Intent page = new Intent();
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
	private SharedPreferences Permissions;
	private SharedPreferences AppTheme;
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = PermissionsBinding.inflate(getLayoutInflater());
		setContentView(binding.getRoot());
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		Auth = FirebaseAuth.getInstance();
		Permissions = getSharedPreferences("Permissions", Activity.MODE_PRIVATE);
		AppTheme = getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		ClickSound = getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.linearNotification.setOnClickListener(_v -> {
			_clickAnimation(binding.linearNotification);
			if (checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS) == android.content.pm.PackageManager.PERMISSION_DENIED) {
				//Denied
				requestPermissions(new String[] {android.Manifest.permission.POST_NOTIFICATIONS}, 1111);
				Permissions.edit().putString("Notification", "False").commit();
			}else {
				//Granted
				Permissions.edit().putString("Notification", "True").commit();
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.linearBase, "Notification Permission Granted", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
				snackbar1.show();
				
			}
		});
		
		binding.linearStorage.setOnClickListener(_v -> {
			_clickAnimation(binding.linearStorage);
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
				if (checkSelfPermission(Manifest.permission.READ_MEDIA_IMAGES) == PackageManager.PERMISSION_DENIED ||
				checkSelfPermission(Manifest.permission.READ_MEDIA_VIDEO) == PackageManager.PERMISSION_DENIED ||
				checkSelfPermission(Manifest.permission.READ_MEDIA_AUDIO) == PackageManager.PERMISSION_DENIED) {
					requestPermissions(new String[] {
						Manifest.permission.READ_MEDIA_IMAGES,
						Manifest.permission.READ_MEDIA_VIDEO,
						Manifest.permission.READ_MEDIA_AUDIO
					}, 13);
					Permissions.edit().putString("Storage", "False").commit();
				} else {
					Permissions.edit().putString("Storage", "True").commit();
					// Initialize and show custom Snackbar for canceling
					snackbar1 = Snackbar.make(binding.linearBase, "Storage Permission Granted", Snackbar.LENGTH_SHORT);
					snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
					snackbar1.show();
					
				}
				
			} else {
				// For Android 10 to Android 12
				if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
					CharSequence name = "Channel name 1";
					String description = "Notification channel";
					int importance = NotificationManager.IMPORTANCE_MAX;
					NotificationChannel channel = new NotificationChannel("id 1", name, importance);
					channel.setDescription(description);
					
					NotificationManager notificationManager = getSystemService(NotificationManager.class);
					notificationManager.createNotificationChannel(channel);
				}
				Permissions.edit().putString("Notification", "True").commit();
				if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED ||
				checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
					requestPermissions(new String[] {
						Manifest.permission.READ_EXTERNAL_STORAGE,
						Manifest.permission.WRITE_EXTERNAL_STORAGE
					}, 12);
					Permissions.edit().putString("Storage", "False").commit();
				} else {
					// Initialize and show custom Snackbar for canceling
					snackbar1 = Snackbar.make(binding.linearBase, "Storage Permission Granted", Snackbar.LENGTH_SHORT);
					snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
					snackbar1.show();
					
					Permissions.edit().putString("Storage", "True").commit();
				}
			}
			
		});
		
		binding.linearInstall.setOnClickListener(_v -> {
			_clickAnimation(binding.linearInstall);
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
				if (getPackageManager().canRequestPackageInstalls()) {
					Permissions.edit().putString("Install", "True").commit();
					// Initialize and show custom Snackbar for canceling
					snackbar1 = Snackbar.make(binding.linearBase, "Install Unknown Permission Granted", Snackbar.LENGTH_SHORT);
					snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
					snackbar1.show();
					
				} else {
					Intent intent = new Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES);
					intent.setData(Uri.parse("package:" + getPackageName()));
					startActivity(intent);
					Permissions.edit().putString("Install", "False").commit();
				}
			}
		});
		
		binding.linearButton.setOnClickListener(_v -> {
			_clickAnimation(binding.linearButton);
			if ((FirebaseAuth.getInstance().getCurrentUser() != null)) {
				page.setClass(getApplicationContext(), LoadingPageActivity.class);
				page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				startActivity(page);
				finish();
			} else {
				page.setClass(getApplicationContext(), WelcomeActivity.class);
				page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				startActivity(page);
				finish();
			}
		});
		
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
				binding.textview6.setTextColor(0xFF000000);
				binding.textviewM.setTextColor(0xFF000000);
				binding.textviewO.setTextColor(0xFF000000);
				binding.textviewV.setTextColor(0xFF000000);
				binding.textviewI.setTextColor(0xFF000000);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFF000000);
				binding.textview2.setTextColor(0xFF888888);
				binding.textview3.setTextColor(0xFF888888);
				binding.textview4.setTextColor(0xFF888888);
				binding.textview5.setTextColor(0xFFFFFFFF);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview2.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview3.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview4.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview5.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearNotification.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearStorage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearInstall.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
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
				binding.textview6.setTextColor(0xFFFFFFFF);
				binding.textviewM.setTextColor(0xFFFFFFFF);
				binding.textviewO.setTextColor(0xFFFFFFFF);
				binding.textviewV.setTextColor(0xFFFFFFFF);
				binding.textviewI.setTextColor(0xFFFFFFFF);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.textview2.setTextColor(0xFFFFFFFF);
				binding.textview3.setTextColor(0xFFFFFFFF);
				binding.textview4.setTextColor(0xFFFFFFFF);
				binding.textview5.setTextColor(0xFFFFFFFF);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview2.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview3.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview4.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview5.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearNotification.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearStorage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearInstall.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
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
					window.setNavigationBarColor(Color.parseColor("#FFFFFF")); // Keep navigation bar visible (or choose a color)
				}
				binding.linearBase.setBackgroundColor(0xFF111111);
				binding.textview6.setTextColor(0xFFFFFFFF);
				binding.textviewM.setTextColor(0xFFFFFFFF);
				binding.textviewO.setTextColor(0xFFFFFFFF);
				binding.textviewV.setTextColor(0xFFFFFFFF);
				binding.textviewI.setTextColor(0xFFFFFFFF);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.textview2.setTextColor(0xFFFFFFFF);
				binding.textview3.setTextColor(0xFFFFFFFF);
				binding.textview4.setTextColor(0xFFFFFFFF);
				binding.textview5.setTextColor(0xFFFFFFFF);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview2.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview3.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview4.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview5.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearNotification.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearStorage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearInstall.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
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
				binding.textview6.setTextColor(0xFF000000);
				binding.textviewM.setTextColor(0xFF000000);
				binding.textviewO.setTextColor(0xFF000000);
				binding.textviewV.setTextColor(0xFF000000);
				binding.textviewI.setTextColor(0xFF000000);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFF000000);
				binding.textview2.setTextColor(0xFF888888);
				binding.textview3.setTextColor(0xFF888888);
				binding.textview4.setTextColor(0xFF888888);
				binding.textview5.setTextColor(0xFFFFFFFF);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview2.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview3.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview4.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview5.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearNotification.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearStorage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearInstall.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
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
	
}