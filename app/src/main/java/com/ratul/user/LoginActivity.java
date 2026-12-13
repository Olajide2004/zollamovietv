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

public class LoginActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private LoginBinding binding;
	private boolean Login_Sign_Up = false;
	private boolean Show_hide = false;
	private boolean Forget = false;
	private String DeviceID = "";
	private String Token = "";
	private HashMap<String, Object> map = new HashMap<>();
	Snackbar snackbar1;
	private double clickSounds = 0;
	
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
	private TimerTask time;
	private SharedPreferences Notif_Permission;
	private Intent page = new Intent();
	private OnCompleteListener cloudMessage_onCompleteListener;
	private SharedPreferences AppTheme;
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = LoginBinding.inflate(getLayoutInflater());
		setContentView(binding.getRoot());
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		Auth = FirebaseAuth.getInstance();
		Notif_Permission = getSharedPreferences("Notif_Permission", Activity.MODE_PRIVATE);
		AppTheme = getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		ClickSound = getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.linear16.setOnClickListener(_v -> {
			if (Login_Sign_Up) {
				_clickAnimation(binding.linear16);
				_TransitionManager(binding.linearBase, 300);
				Login_Sign_Up = false;
				Forget = false;
				binding.textview1.setText("Signup");
				binding.textview5.setText("Already have an account?");
				binding.textview6.setVisibility(View.GONE);
				binding.linearUsername.setVisibility(View.VISIBLE);
				binding.linearEmail.setVisibility(View.VISIBLE);
				binding.linearPassword.setVisibility(View.VISIBLE);
			} else {
				_clickAnimation(binding.linear16);
				_TransitionManager(binding.linearBase, 300);
				Login_Sign_Up = true;
				Forget = false;
				binding.textview1.setText("Login");
				binding.textview5.setText("Don`t have an account?");
				binding.textview6.setVisibility(View.VISIBLE);
				binding.linearUsername.setVisibility(View.GONE);
				binding.linearEmail.setVisibility(View.VISIBLE);
				binding.linearPassword.setVisibility(View.VISIBLE);
			}
		});
		
		binding.linearButton.setOnClickListener(_v -> {
			_clickAnimation(binding.linearButton);
			if (Forget) {
				if (binding.edittextEmail.getText().toString().equals("")) {
					// Initialize and show custom Snackbar for canceling
					snackbar1 = Snackbar.make(binding.linearBase, "Please fill all the required fileds!", Snackbar.LENGTH_SHORT);
					snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
					snackbar1.show();
					
				} else {
					_TransitionManager(binding.linearBase, 300);
					binding.progressbarLoading.setVisibility(View.VISIBLE);
					time = new TimerTask() {
						@Override
						public void run() {
							runOnUiThread(() -> Auth.sendPasswordResetEmail(binding.edittextEmail.getText().toString()).addOnCompleteListener(_Auth_reset_password_listener));
						}
					};
					_timer.schedule(time, 1800);
				}
			} else {
				if (Login_Sign_Up) {
					if (binding.edittextEmail.getText().toString().equals("")) {
						// Initialize and show custom Snackbar for canceling
						snackbar1 = Snackbar.make(binding.linearBase, "Please fill all the required fileds!", Snackbar.LENGTH_SHORT);
						snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
						snackbar1.show();
						
					} else {
						if (binding.edittextPassword.getText().toString().equals("")) {
							// Initialize and show custom Snackbar for canceling
							snackbar1 = Snackbar.make(binding.linearBase, "Please fill all the required fileds!", Snackbar.LENGTH_SHORT);
							snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
							snackbar1.show();
							
						} else {
							_TransitionManager(binding.linearBase, 300);
							binding.progressbarLoading.setVisibility(View.VISIBLE);
							time = new TimerTask() {
								@Override
								public void run() {
									runOnUiThread(() -> Auth.signInWithEmailAndPassword(binding.edittextEmail.getText().toString(), binding.edittextPassword.getText().toString()).addOnCompleteListener(LoginActivity.this, _Auth_sign_in_listener));
								}
							};
							_timer.schedule(time, 1800);
						}
					}
				} else {
					if (binding.edittextUsername.getText().toString().equals("")) {
						// Initialize and show custom Snackbar for canceling
						snackbar1 = Snackbar.make(binding.linearBase, "Please fill all the required fileds!", Snackbar.LENGTH_SHORT);
						snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
						snackbar1.show();
						
					} else {
						if (binding.edittextEmail.getText().toString().equals("")) {
							// Initialize and show custom Snackbar for canceling
							snackbar1 = Snackbar.make(binding.linearBase, "Please fill all the required fileds!", Snackbar.LENGTH_SHORT);
							snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
							snackbar1.show();
							
						} else {
							if (binding.edittextPassword.getText().toString().equals("")) {
								// Initialize and show custom Snackbar for canceling
								snackbar1 = Snackbar.make(binding.linearBase, "Please fill all the required fileds!", Snackbar.LENGTH_SHORT);
								snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
								snackbar1.show();
								
							} else {
								_TransitionManager(binding.linearBase, 300);
								binding.progressbarLoading.setVisibility(View.VISIBLE);
								time = new TimerTask() {
									@Override
									public void run() {
										runOnUiThread(() -> Auth.createUserWithEmailAndPassword(binding.edittextEmail.getText().toString(), binding.edittextPassword.getText().toString()).addOnCompleteListener(LoginActivity.this, _Auth_create_user_listener));
									}
								};
								_timer.schedule(time, 1800);
							}
						}
					}
				}
			}
		});
		
		binding.imageview6.setOnClickListener(_v -> {
			if (Show_hide) {
				_clickAnimation(binding.imageview6);
				Show_hide = false;
				binding.imageview6.setImageResource(R.drawable.eye_crossed);
				//password into text - Show password
				edittext_password.setTransformationMethod(android.text.method.HideReturnsTransformationMethod.getInstance());
			} else {
				_clickAnimation(binding.imageview6);
				Show_hide = true;
				binding.imageview6.setImageResource(R.drawable.show);
				//text into password style - Hide password
				edittext_password.setTransformationMethod(android.text.method.PasswordTransformationMethod.getInstance());
			}
		});
		
		binding.textview6.setOnClickListener(_v -> {
			_clickAnimation(binding.textview6);
			_TransitionManager(binding.linearBase, 300);
			Forget = true;
			binding.textview1.setText("Forget");
			binding.textview6.setVisibility(View.GONE);
			binding.linearUsername.setVisibility(View.GONE);
			binding.linearEmail.setVisibility(View.VISIBLE);
			binding.linearPassword.setVisibility(View.GONE);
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
				map.put("Username", binding.edittextUsername.getText().toString());
				map.put("Email", binding.edittextEmail.getText().toString());
				map.put("Password", binding.edittextPassword.getText().toString());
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
				time = new TimerTask() {
					@Override
					public void run() {
						runOnUiThread(() -> {
							page.setClass(getApplicationContext(), HomeActivity.class);
							page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
							startActivity(page);
							_TransitionManager(binding.linearBase, 300);
							binding.progressbarLoading.setVisibility(View.GONE);
							// Initialize and show custom Snackbar for canceling
							snackbar1 = Snackbar.make(binding.linearBase, "Account create successful!", Snackbar.LENGTH_SHORT);
							snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
							snackbar1.show();
							
						});
					}
				};
				_timer.schedule(time, 1500);
			} else {
				_TransitionManager(binding.linearBase, 300);
				binding.progressbarLoading.setVisibility(View.GONE);
				binding.edittextUsername.setText("");
				binding.edittextEmail.setText("");
				binding.edittextPassword.setText("");
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.linearBase, _errorMessage, Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
				snackbar1.show();
				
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
				time = new TimerTask() {
					@Override
					public void run() {
						runOnUiThread(() -> {
							page.setClass(getApplicationContext(), HomeActivity.class);
							page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
							startActivity(page);
							// Initialize and show custom Snackbar for canceling
							snackbar1 = Snackbar.make(binding.linearBase, "Login successful!", Snackbar.LENGTH_SHORT);
							snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
							snackbar1.show();
							
						});
					}
				};
				_timer.schedule(time, 500);
				_TransitionManager(binding.linearBase, 300);
				binding.progressbarLoading.setVisibility(View.GONE);
			} else {
				_TransitionManager(binding.linearBase, 300);
				binding.progressbarLoading.setVisibility(View.GONE);
				binding.edittextEmail.setText("");
				binding.edittextPassword.setText("");
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.linearBase, _errorMessage, Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
				snackbar1.show();
				
			}
		};
		
		_Auth_reset_password_listener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			if (_success) {
				_TransitionManager(binding.linearBase, 300);
				binding.progressbarLoading.setVisibility(View.GONE);
				time = new TimerTask() {
					@Override
					public void run() {
						runOnUiThread(() -> binding.edittextEmail.setText(""));
					}
				};
				_timer.schedule(time, 1000);
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.linearBase, "Password reset mail sent to ".concat(binding.edittextEmail.getText().toString().concat("!")), Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
				snackbar1.show();
				
			} else {
				_TransitionManager(binding.linearBase, 300);
				binding.progressbarLoading.setVisibility(View.GONE);
				binding.edittextEmail.setText("");
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.linearBase, "Failed to send password reset mail, Please check your email and try again!", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
				snackbar1.show();
				
			}
		};
	}
	
	private void initializeLogic() {
		_UI();
		_initSlideActivity();
		_TransitionManager(binding.linearBase, 300);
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
		Login_Sign_Up = true;
		Show_hide = true;
		Forget = false;
		String DeviceID = android.provider.Settings.Secure.getString(getApplicationContext().getContentResolver(),android.provider.Settings.Secure.ANDROID_ID);
		binding.Id.setText(DeviceID);
		binding.linearUsername.setVisibility(View.GONE);
		binding.linearEmail.setVisibility(View.VISIBLE);
		binding.linearPassword.setVisibility(View.VISIBLE);
		binding.progressbarLoading.setVisibility(View.GONE);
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
				binding.linearUsername.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearEmail.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearPassword.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linear16.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFF000000, Color.TRANSPARENT));
				binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.textviewM.setTextColor(0xFF000000);
				binding.textviewO.setTextColor(0xFF000000);
				binding.textviewV.setTextColor(0xFF000000);
				binding.textviewI.setTextColor(0xFF000000);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textview6.setTextColor(0xFF000000);
				binding.edittextUsername.setTextColor(0xFF888888);
				binding.edittextEmail.setTextColor(0xFF888888);
				binding.edittextPassword.setTextColor(0xFF888888);
				binding.textview5.setTextColor(0xFF000000);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.edittextUsername.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.edittextEmail.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.edittextPassword.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview5.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview6.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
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
				binding.linearUsername.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearEmail.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearPassword.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linear16.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFFFFFFF, Color.TRANSPARENT));
				binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.textviewM.setTextColor(0xFFFFFFFF);
				binding.textviewO.setTextColor(0xFFFFFFFF);
				binding.textviewV.setTextColor(0xFFFFFFFF);
				binding.textviewI.setTextColor(0xFFFFFFFF);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textview6.setTextColor(0xFFFFFFFF);
				binding.edittextUsername.setTextColor(0xFFFFFFFF);
				binding.edittextEmail.setTextColor(0xFFFFFFFF);
				binding.edittextPassword.setTextColor(0xFFFFFFFF);
				binding.textview5.setTextColor(0xFFFFFFFF);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.edittextUsername.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.edittextEmail.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.edittextPassword.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview5.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview6.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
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
				binding.linearUsername.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearEmail.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearPassword.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linear16.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFFFFFFF, Color.TRANSPARENT));
				binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.textviewM.setTextColor(0xFFFFFFFF);
				binding.textviewO.setTextColor(0xFFFFFFFF);
				binding.textviewV.setTextColor(0xFFFFFFFF);
				binding.textviewI.setTextColor(0xFFFFFFFF);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textview6.setTextColor(0xFFFFFFFF);
				binding.edittextUsername.setTextColor(0xFFFFFFFF);
				binding.edittextEmail.setTextColor(0xFFFFFFFF);
				binding.edittextPassword.setTextColor(0xFFFFFFFF);
				binding.textview5.setTextColor(0xFFFFFFFF);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.edittextUsername.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.edittextEmail.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.edittextPassword.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview5.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview6.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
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
				binding.linearUsername.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearEmail.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearPassword.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linear16.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFF000000, Color.TRANSPARENT));
				binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.textviewM.setTextColor(0xFF000000);
				binding.textviewO.setTextColor(0xFF000000);
				binding.textviewV.setTextColor(0xFF000000);
				binding.textviewI.setTextColor(0xFF000000);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.textview6.setTextColor(0xFF000000);
				binding.edittextUsername.setTextColor(0xFF888888);
				binding.edittextEmail.setTextColor(0xFF888888);
				binding.edittextPassword.setTextColor(0xFF888888);
				binding.textview5.setTextColor(0xFF000000);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.edittextUsername.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.edittextEmail.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.edittextPassword.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview5.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview6.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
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
	
	
	public void _initSlideActivity() {
		getWindow().getDecorView().setBackgroundResource(android.R.color.transparent);
		ViewConfiguration vc = ViewConfiguration.get(this);
		MIN_DISTANCE = vc.getScaledTouchSlop();
		
		rootView = (ViewGroup) ((ViewGroup) this .findViewById(android.R.id.content)).getChildAt(0);
	}
	// Custom Variables
	ViewGroup rootView ;
	boolean enableSwipe= false;
	boolean lockSwipe = false;
	float downX;
	float downY;
	float MIN_DISTANCE ;
	// Detect touch Events
	@Override public boolean dispatchTouchEvent(MotionEvent event) { 
		switch(event.getAction()) { 
			case MotionEvent.ACTION_DOWN: 
			downX = event.getRawX();
			downY =event.getRawY();
			enableSwipe = false;
			lockSwipe = false;
			//convert activity to transparent
			
			try { 	java.lang.reflect.Method getActivityOptions = Activity.class.getDeclaredMethod("getActivityOptions"); getActivityOptions.setAccessible(true); Object options = getActivityOptions.invoke(this); Class<?>[] classes = Activity.class.getDeclaredClasses(); Class<?> translucentConversionListenerClazz = null; for (Class clazz : classes) { if (clazz.getSimpleName().contains("TranslucentConversionListener")) { translucentConversionListenerClazz = clazz; } } 
				java.lang.reflect.Method convertToTranslucent = Activity.class.getDeclaredMethod("convertToTranslucent", translucentConversionListenerClazz, ActivityOptions.class); convertToTranslucent.setAccessible(true); convertToTranslucent.invoke(this, null, options); } catch (Throwable t) {
			}
			break; 
			case MotionEvent.ACTION_MOVE: 
			if (!lockSwipe){
				if(enableSwipe){
					float translation = event.getRawX() -downX - MIN_DISTANCE;
					if (translation >= rootView.getWidth() || translation<= 0){
						rootView.setTranslationX(0);
					}else{
						rootView.setTranslationX(translation);
					}
				}else{
					float translation = event.getRawX() -downX;
					if(Math.abs(event.getRawY() - downY) >= MIN_DISTANCE){
						enableSwipe = false;
						lockSwipe = true;
					}else{
						enableSwipe = event.getRawX() -downX >= MIN_DISTANCE;
					}
				}
			}
			break; 
			case MotionEvent.ACTION_UP: 
			if(rootView.getTranslationX() > rootView.getWidth() / 5){
				rootView.animate() 
				.translationX(rootView.getWidth())
				.setListener(
				new AnimatorListenerAdapter() { 
					@Override public void onAnimationEnd(Animator animation) { 
						
						super.onAnimationEnd(animation);
						finish();
						overridePendingTransition(0, 0);
						
					} });
			}else{
				rootView.animate() 
				.translationX(0)
				.setListener(
				new AnimatorListenerAdapter() { 
					@Override public void onAnimationEnd(Animator animation) { 
						super.onAnimationEnd(animation);
						// convert activity back to normal
						try {
							java.lang.reflect.Method method = Activity.class.getDeclaredMethod("convertFromTranslucent");
							method.setAccessible(true);
							method.invoke(this);
						} catch (Throwable t) {
						}
					} });
				enableSwipe =false;
				lockSwipe = false;
			}
			break; 
			default:
			enableSwipe =false;
			lockSwipe = false;
			break; 
		}
		if (enableSwipe){
			event.setAction(MotionEvent.ACTION_CANCEL);
		}
		return super.dispatchTouchEvent(event);
	}
	{
	}
	
}