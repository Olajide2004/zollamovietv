package com.ratul.user;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.DialogInterface;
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
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.customview.poolingcontainer.*;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.media3.exoplayer.*;
import androidx.media3.exoplayer.dash.*;
import androidx.media3.ui.*;
import androidx.recyclerview.*;
import androidx.recyclerview.widget.*;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.bumptech.glide.Glide;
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
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.regex.*;
import org.jetbrains.kotlin.*;
import org.json.*;
//Snackbar
import com.google.android.material.snackbar.Snackbar;

public class UserRequestsActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private UserRequestsBinding binding;
	private HashMap<String, Object> map = new HashMap<>();
	private String Username = "";
	private String Push_key = "";
	private String Token = "";
	private String Profile = "";
	private boolean checkAppTheme = false;
	private Snackbar snackbar1;
	private double clickSounds = 0;
	
	private ArrayList<String> PushKey = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> request_list = new ArrayList<>();
	
	private Intent intent = new Intent();
	private Calendar Cal = Calendar.getInstance();
	private DatabaseReference Users = _firebase.getReference("Users");
	private ChildEventListener _Users_child_listener;
	private DatabaseReference Requests = _firebase.getReference("Requests");
	private ChildEventListener _Requests_child_listener;
	private AlertDialog.Builder d;
	private SharedPreferences AppTheme;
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
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = UserRequestsBinding.inflate(getLayoutInflater());
		setContentView(binding.getRoot());
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		d = new AlertDialog.Builder(this);
		AppTheme = getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		Auth = FirebaseAuth.getInstance();
		ClickSound = getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.materialbuttonRequest.setOnClickListener(_v -> {
			if (binding.edittextRequest.getText().toString().equals("")) {
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.linearBase, "Request cannot be empty!", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
				snackbar1.show();
				
			} else {
				Cal = Calendar.getInstance();
				Push_key = Requests.push().getKey();
				map = new HashMap<>();
				map.put("User", Username);
				map.put("UID", FirebaseAuth.getInstance().getCurrentUser().getUid());
				map.put("Title", binding.edittextRequest.getText().toString());
				map.put("Date", new SimpleDateFormat("dd-MM-yyyy").format(Cal.getTime()));
				map.put("Status", "false");
				map.put("Pushkey", Push_key);
				map.put("Token", Token);
				map.put("Profile", Profile);
				Requests.child(Push_key).updateChildren(map);
				map.clear();
				binding.edittextRequest.setText("");
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.linearBase, "Requested", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFF28A745); // Set background color
				snackbar1.show();
				
			}
		});
		
		_Users_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					if (_childValue.containsKey("Username")) Username = _childValue.get("Username").toString(); else Username = "n/a";
					if (_childValue.containsKey("Token")) Token = _childValue.get("Token").toString(); else Token = "n/a";
					if (_childValue.containsKey("Profile")) Profile = _childValue.get("Profile").toString(); else Profile = "n/a";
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
		
		_Requests_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				binding.linear7.setVisibility(View.VISIBLE);
				binding.progressbar2.setVisibility(View.GONE);
				Requests.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						request_list = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								request_list.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						binding.recyclerviewRequest.setAdapter(new RecyclerviewRequestAdapter(request_list));
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				binding.linear7.setVisibility(View.VISIBLE);
				binding.progressbar2.setVisibility(View.GONE);
				Requests.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						request_list = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								request_list.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						binding.recyclerviewRequest.setAdapter(new RecyclerviewRequestAdapter(request_list));
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				binding.linear7.setVisibility(View.VISIBLE);
				binding.progressbar2.setVisibility(View.GONE);
				Requests.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						request_list = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								request_list.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						binding.recyclerviewRequest.setAdapter(new RecyclerviewRequestAdapter(request_list));
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Requests.addChildEventListener(_Requests_child_listener);
		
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
		_initSlideActivity();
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
	
	
	public void _UI() {
		if (AppTheme.contains("AppTheme")) {
			if (AppTheme.getString("AppTheme", "").equals("True")) {
				checkAppTheme = false;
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
				binding.linearRequestBg.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearEdittextBg.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFFFFFFF));
				binding.textviewM.setTextColor(0xFF000000);
				binding.textviewM.setTextColor(0xFF000000);
				binding.textviewO.setTextColor(0xFF000000);
				binding.textviewV.setTextColor(0xFF000000);
				binding.textviewI.setTextColor(0xFF000000);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.materialbuttonRequest.setTextColor(0xFFFFFFFF);
				binding.edittextRequest.setTextColor(0xFF000000);
				binding.edittextRequest.setHintTextColor(0xFF000000);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.materialbuttonRequest.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.edittextRequest.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
			} else {
				checkAppTheme = true;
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
				binding.linearRequestBg.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearEdittextBg.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF111111));
				binding.textviewM.setTextColor(0xFFFFFFFF);
				binding.textviewM.setTextColor(0xFFFFFFFF);
				binding.textviewO.setTextColor(0xFFFFFFFF);
				binding.textviewV.setTextColor(0xFFFFFFFF);
				binding.textviewI.setTextColor(0xFFFFFFFF);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.materialbuttonRequest.setTextColor(0xFFFFFFFF);
				binding.edittextRequest.setTextColor(0xFF888888);
				binding.edittextRequest.setHintTextColor(0xFF888888);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.materialbuttonRequest.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.edittextRequest.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
			}
		} else {
			int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
			
			if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
				checkAppTheme = true;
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
				binding.linearRequestBg.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearEdittextBg.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF111111));
				binding.textviewM.setTextColor(0xFFFFFFFF);
				binding.textviewM.setTextColor(0xFFFFFFFF);
				binding.textviewO.setTextColor(0xFFFFFFFF);
				binding.textviewV.setTextColor(0xFFFFFFFF);
				binding.textviewI.setTextColor(0xFFFFFFFF);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.materialbuttonRequest.setTextColor(0xFFFFFFFF);
				binding.edittextRequest.setTextColor(0xFF888888);
				binding.edittextRequest.setHintTextColor(0xFF888888);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.materialbuttonRequest.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.edittextRequest.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
			} else {
				checkAppTheme = false;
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
				binding.linearRequestBg.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearEdittextBg.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFFFFFFF));
				binding.textviewM.setTextColor(0xFF000000);
				binding.textviewM.setTextColor(0xFF000000);
				binding.textviewO.setTextColor(0xFF000000);
				binding.textviewV.setTextColor(0xFF000000);
				binding.textviewI.setTextColor(0xFF000000);
				binding.textviewE.setTextColor(0xFFF71B24);
				binding.textview1.setTextColor(0xFFF71B24);
				binding.materialbuttonRequest.setTextColor(0xFFFFFFFF);
				binding.edittextRequest.setTextColor(0xFF000000);
				binding.edittextRequest.setHintTextColor(0xFF000000);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.materialbuttonRequest.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.edittextRequest.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
			}
		}
		binding.recyclerviewRequest.setLayoutManager(new LinearLayoutManager(this));
		binding.linear7.setVisibility(View.GONE);
		binding.progressbar2.setVisibility(View.VISIBLE);
	}
	
	
	public void _ImageView_Loading(final ImageView _view, final double _strokewidth, final double _centerradius, final String _url) {
		
		androidx.swiperefreshlayout.widget.CircularProgressDrawable iTicon = new androidx.swiperefreshlayout.widget.CircularProgressDrawable(getApplicationContext());
		iTicon.setStrokeWidth((int)_strokewidth);
		iTicon.setCenterRadius((int)_centerradius);
		iTicon.setColorSchemeColors(Color.parseColor("#FFF71B24")); // Red color code
		iTicon.start();
		
		Glide.with(getApplicationContext())
		.load(Uri.parse(_url))
		.placeholder(iTicon)
		.into(_view);
		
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
	
	public class RecyclerviewRequestAdapter extends RecyclerView.Adapter<RecyclerviewRequestAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewRequestAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getLayoutInflater();
			View _v = _inflater.inflate(R.layout.comments, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			CommentsBinding binding = CommentsBinding.bind(_view);
			
			if (AppTheme.contains("AppTheme")) {
				if (AppTheme.getString("AppTheme", "").equals("True")) {
					binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
					binding.textviewName.setTextColor(0xFF000000);
					binding.textviewComments.setTextColor(0xFF000000);
					binding.textviewTimeAndDate.setTextColor(0xFFF71B24);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewComments.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTimeAndDate.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 2);
				} else {
					binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
					binding.textviewName.setTextColor(0xFFFFFFFF);
					binding.textviewComments.setTextColor(0xFFFFFFFF);
					binding.textviewTimeAndDate.setTextColor(0xFFF71B24);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewComments.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTimeAndDate.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 2);
				}
			} else {
				int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
				
				if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
					binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
					binding.textviewName.setTextColor(0xFFFFFFFF);
					binding.textviewComments.setTextColor(0xFFFFFFFF);
					binding.textviewTimeAndDate.setTextColor(0xFFF71B24);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewComments.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTimeAndDate.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 2);
				} else {
					binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
					binding.textviewName.setTextColor(0xFF000000);
					binding.textviewComments.setTextColor(0xFF000000);
					binding.textviewTimeAndDate.setTextColor(0xFFF71B24);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewComments.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTimeAndDate.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 2);
				}
			}
			if (_data.get((int)_position).containsKey("User")) binding.textviewName.setText(_data.get((int) _position).get("User").toString()); else binding.textviewName.setText("n/a");
			if (_data.get((int)_position).containsKey("Title")) binding.textviewComments.setText(_data.get((int) _position).get("Title").toString()); else binding.textviewComments.setText("n/a");
			if (_data.get((int)_position).containsKey("Date")) binding.textviewTimeAndDate.setText(_data.get((int) _position).get("Date").toString()); else binding.textviewTimeAndDate.setText("n/a");
			if (_data.get((int)_position).containsKey("UID")) {
				if (_data.get((int) _position).get("UID").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) binding.linearBase.setVisibility(View.VISIBLE); else binding.linearBase.setVisibility(View.GONE);
			} else {
				binding.linearBase.setVisibility(View.GONE);
			}
			if (_data.get((int)_position).containsKey("Profile")) {
				if (_data.get((int) _position).get("Profile").toString().equals("Profile_1")) {
					binding.circleimageview1.setImageResource(R.drawable.sample_user);
				} else {
					if (_data.get((int)_position).containsKey("Profile")) {
						if (_data.get((int) _position).get("Profile").toString().equals("Profile_2")) {
							binding.circleimageview1.setImageResource(R.drawable.profile_1_);
						} else {
							if (_data.get((int)_position).containsKey("Profile")) {
								if (_data.get((int) _position).get("Profile").toString().equals("Profile_3")) {
									binding.circleimageview1.setImageResource(R.drawable.profile_2_);
								} else {
									if (_data.get((int)_position).containsKey("Profile")) {
										if (_data.get((int) _position).get("Profile").toString().equals("Profile_4")) {
											binding.circleimageview1.setImageResource(R.drawable.profile_3_);
										} else {
											if (_data.get((int)_position).containsKey("Profile")) {
												if (_data.get((int) _position).get("Profile").toString().equals("Profile_5")) {
													binding.circleimageview1.setImageResource(R.drawable.profile_4_);
												} else {
													if (_data.get((int)_position).containsKey("Profile")) {
														if (_data.get((int) _position).get("Profile").toString().equals("Profile_6")) {
															binding.circleimageview1.setImageResource(R.drawable.profile_5_);
														} else {
															if (_data.get((int)_position).containsKey("Profile")) {
																if (_data.get((int) _position).get("Profile").toString().equals("Profile_7")) {
																	binding.circleimageview1.setImageResource(R.drawable.profile_6_);
																} else {
																	if (_data.get((int)_position).containsKey("Profile")) {
																		if (_data.get((int) _position).get("Profile").toString().equals("Profile_8")) {
																			binding.circleimageview1.setImageResource(R.drawable.profile_7_);
																		} else {
																			if (_data.get((int)_position).containsKey("Profile")) {
																				if (_data.get((int)_position).containsKey("Profile")) _ImageView_Loading(binding.circleimageview1, 15, 80, _data.get((int) _position).get("Profile").toString());
																			} else {
																				binding.circleimageview1.setImageResource(R.drawable.logo);
																			}
																		}
																	} else {
																		binding.circleimageview1.setImageResource(R.drawable.logo);
																	}
																}
															} else {
																binding.circleimageview1.setImageResource(R.drawable.logo);
															}
														}
													} else {
														binding.circleimageview1.setImageResource(R.drawable.logo);
													}
												}
											} else {
												binding.circleimageview1.setImageResource(R.drawable.logo);
											}
										}
									} else {
										binding.circleimageview1.setImageResource(R.drawable.logo);
									}
								}
							} else {
								binding.circleimageview1.setImageResource(R.drawable.logo);
							}
						}
					} else {
						binding.circleimageview1.setImageResource(R.drawable.logo);
					}
				}
			} else {
				binding.circleimageview1.setImageResource(R.drawable.logo);
			}
			binding.linearBase.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					_clickAnimation(binding.linearBase);
					if (checkAppTheme) {
						final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(UserRequestsActivity.this);
						
						View bottomSheetView; bottomSheetView = getLayoutInflater().inflate(R.layout.buttom_dialog,null );
						bottomSheetDialog.setContentView(bottomSheetView);
						
						bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet).setBackgroundResource(android.R.color.transparent);
						LinearLayout linear_base = (LinearLayout) bottomSheetView.findViewById(R.id.linear_base);
						LinearLayout linear2 = (LinearLayout) bottomSheetView.findViewById(R.id.linear2);
						LinearLayout linear3 = (LinearLayout) bottomSheetView.findViewById(R.id.linear3);
						LinearLayout linear4 = (LinearLayout) bottomSheetView.findViewById(R.id.linear4);
						ImageView imageview_icon = (ImageView) bottomSheetView.findViewById(R.id.imageview_icon);
						TextView textview_message = (TextView) bottomSheetView.findViewById(R.id.textview_message);
						LinearLayout linear5 = (LinearLayout) bottomSheetView.findViewById(R.id.linear5);
						MaterialButton materialbutton1 = (MaterialButton) bottomSheetView.findViewById(R.id.materialbutton1);
						LinearLayout linear6 = (LinearLayout) bottomSheetView.findViewById(R.id.linear6);
						MaterialButton materialbutton2 = (MaterialButton) bottomSheetView.findViewById(R.id.materialbutton2);
						binding.textviewMessage.setText("Restart the application to take effect?");
						binding.textviewMessage.setTextColor(0xFFFFFFFF);
						binding.textviewMessage.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 1);
						binding.materialbutton1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
						binding.materialbutton2.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
						binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF111111));
						binding.linear4.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
						binding.materialbutton1.setText("NO");
						binding.materialbutton2.setText("YES");
						binding.materialbutton1.setOnClickListener(new View.OnClickListener() {
							@Override
							public void onClick(View _view) {
								bottomSheetDialog.dismiss();
							}
						});
						binding.materialbutton2.setOnClickListener(new View.OnClickListener() {
							@Override
							public void onClick(View _view) {
								Requests.child(_data.get((int) _position).get("Pushkey").toString()).removeValue();
								bottomSheetDialog.dismiss();
							}
						});
						bottomSheetDialog.show();
					} else {
						final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(UserRequestsActivity.this);
						
						View bottomSheetView; bottomSheetView = getLayoutInflater().inflate(R.layout.buttom_dialog,null );
						bottomSheetDialog.setContentView(bottomSheetView);
						
						bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet).setBackgroundResource(android.R.color.transparent);
						LinearLayout linear_base = (LinearLayout) bottomSheetView.findViewById(R.id.linear_base);
						LinearLayout linear2 = (LinearLayout) bottomSheetView.findViewById(R.id.linear2);
						LinearLayout linear3 = (LinearLayout) bottomSheetView.findViewById(R.id.linear3);
						LinearLayout linear4 = (LinearLayout) bottomSheetView.findViewById(R.id.linear4);
						ImageView imageview_icon = (ImageView) bottomSheetView.findViewById(R.id.imageview_icon);
						TextView textview_message = (TextView) bottomSheetView.findViewById(R.id.textview_message);
						LinearLayout linear5 = (LinearLayout) bottomSheetView.findViewById(R.id.linear5);
						MaterialButton materialbutton1 = (MaterialButton) bottomSheetView.findViewById(R.id.materialbutton1);
						LinearLayout linear6 = (LinearLayout) bottomSheetView.findViewById(R.id.linear6);
						MaterialButton materialbutton2 = (MaterialButton) bottomSheetView.findViewById(R.id.materialbutton2);
						binding.textviewMessage.setText("Restart the application to take effect?");
						binding.textviewMessage.setTextColor(0xFF000000);
						binding.textviewMessage.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 1);
						binding.materialbutton1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
						binding.materialbutton2.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
						binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFFFFFFF));
						binding.linear4.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
						binding.materialbutton1.setText("NO");
						binding.materialbutton2.setText("YES");
						binding.materialbutton1.setOnClickListener(new View.OnClickListener() {
							@Override
							public void onClick(View _view) {
								bottomSheetDialog.dismiss();
							}
						});
						binding.materialbutton2.setOnClickListener(new View.OnClickListener() {
							@Override
							public void onClick(View _view) {
								Requests.child(_data.get((int) _position).get("Pushkey").toString()).removeValue();
								bottomSheetDialog.dismiss();
							}
						});
						bottomSheetDialog.show();
					}
				}
			});
		}
		
		@Override
		public int getItemCount() {
			return _data.size();
		}
		
		public class ViewHolder extends RecyclerView.ViewHolder {
			public ViewHolder(View v) {
				super(v);
			}
		}
	}
}