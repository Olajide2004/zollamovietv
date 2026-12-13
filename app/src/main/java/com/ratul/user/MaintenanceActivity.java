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
import com.airbnb.lottie.*;
import com.downloader.*;
import com.google.firebase.FirebaseApp;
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
import java.util.HashMap;
import java.util.regex.*;
import org.jetbrains.kotlin.*;
import org.json.*;

public class MaintenanceActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private MaintenanceBinding binding;
	
	private Intent i = new Intent();
	private SharedPreferences AppTheme;
	private DatabaseReference Admin = _firebase.getReference("Admin");
	private ChildEventListener _Admin_child_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = MaintenanceBinding.inflate(getLayoutInflater());
		setContentView(binding.getRoot());
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		AppTheme = getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		
		_Admin_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("Title")) binding.textviewTitle.setText(_childValue.get("Title").toString()); else binding.textviewTitle.setText("N/A");
				if (_childValue.containsKey("Time")) binding.textviewDate.setText(_childValue.get("Time").toString()); else binding.textviewDate.setText("N/A");
				if (_childValue.containsKey("Description")) binding.textviewDescription.setText(_childValue.get("Description").toString()); else binding.textviewDescription.setText("N/A");
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("Title")) binding.textviewTitle.setText(_childValue.get("Title").toString()); else binding.textviewTitle.setText("N/A");
				if (_childValue.containsKey("Time")) binding.textviewDate.setText(_childValue.get("Time").toString()); else binding.textviewDate.setText("N/A");
				if (_childValue.containsKey("Description")) binding.textviewDescription.setText(_childValue.get("Description").toString()); else binding.textviewDescription.setText("N/A");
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
	}
	
	private void initializeLogic() {
		_UI();
	}
	
	@Override
	public void onBackPressed() {
		finishAffinity();
	}
	public void _UI() {
		if (AppTheme.contains("AppTheme")) {
			if (AppTheme.getString("AppTheme", "").equals("True")) {
				if (Build.VERSION.SDK_INT > Build.VERSION_CODES.KITKAT) {
					final Window window = MaintenanceActivity.this.getWindow();
					window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
					window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
					window.setStatusBarColor(0xFFFFFFFF);
				}
				if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
					Window window = getWindow();
					
					// Clear FLAG_TRANSLUCENT_STATUS and FLAG_TRANSLUCENT_NAVIGATION
					window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
					
					// Set flags for full-screen layout below the status bar only
					window.getDecorView().setSystemUiVisibility(
					View.SYSTEM_UI_FLAG_LAYOUT_STABLE
					| View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);  // Allows layout under status bar, not nav bar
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
				binding.textviewDate.setTextColor(0xFFF71B24);
				binding.textviewDescription.setTextColor(0xFF000000);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewDate.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 3);
				binding.textviewDescription.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
			} else {
				if (Build.VERSION.SDK_INT > Build.VERSION_CODES.KITKAT) {
					final Window window = MaintenanceActivity.this.getWindow();
					window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
					window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
					window.setStatusBarColor(0xFF111111);
				}
				if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
					Window window = getWindow();
					
					// Clear FLAG_TRANSLUCENT_STATUS and FLAG_TRANSLUCENT_NAVIGATION
					window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
					
					// Set flags for full-screen layout below the status bar only
					window.getDecorView().setSystemUiVisibility(
					View.SYSTEM_UI_FLAG_LAYOUT_STABLE
					| View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);  // Allows layout under status bar, not nav bar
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
				binding.textviewDate.setTextColor(0xFFF71B24);
				binding.textviewDescription.setTextColor(0xFFFFFFFF);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewDate.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 3);
				binding.textviewDescription.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
			}
		} else {
			int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
			
			if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
				if (Build.VERSION.SDK_INT > Build.VERSION_CODES.KITKAT) {
					final Window window = MaintenanceActivity.this.getWindow();
					window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
					window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
					window.setStatusBarColor(0xFF111111);
				}
				if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
					Window window = getWindow();
					
					// Clear FLAG_TRANSLUCENT_STATUS and FLAG_TRANSLUCENT_NAVIGATION
					window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
					
					// Set flags for full-screen layout below the status bar only
					window.getDecorView().setSystemUiVisibility(
					View.SYSTEM_UI_FLAG_LAYOUT_STABLE
					| View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);  // Allows layout under status bar, not nav bar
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
				binding.textviewDate.setTextColor(0xFFF71B24);
				binding.textviewDescription.setTextColor(0xFFFFFFFF);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewDate.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 3);
				binding.textviewDescription.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
			} else {
				if (Build.VERSION.SDK_INT > Build.VERSION_CODES.KITKAT) {
					final Window window = MaintenanceActivity.this.getWindow();
					window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
					window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
					window.setStatusBarColor(0xFFFFFFFF);
				}
				if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
					Window window = getWindow();
					
					// Clear FLAG_TRANSLUCENT_STATUS and FLAG_TRANSLUCENT_NAVIGATION
					window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
					
					// Set flags for full-screen layout below the status bar only
					window.getDecorView().setSystemUiVisibility(
					View.SYSTEM_UI_FLAG_LAYOUT_STABLE
					| View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);  // Allows layout under status bar, not nav bar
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
				binding.textviewDate.setTextColor(0xFFF71B24);
				binding.textviewDescription.setTextColor(0xFF000000);
				binding.textviewM.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewO.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewV.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewI.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewE.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewDate.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 3);
				binding.textviewDescription.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
			}
		}
	}
	
}