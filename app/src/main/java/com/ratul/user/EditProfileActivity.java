package com.ratul.user;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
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
import androidx.appcompat.app.AlertDialog;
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
import com.bumptech.glide.Glide;
import com.downloader.*;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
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

public class EditProfileActivity extends AppCompatActivity {
	
	public final int REQ_CD_IMAGE_PICKER = 101;
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	private FirebaseStorage _firebase_storage = FirebaseStorage.getInstance();
	
	private EditProfileBinding binding;
	private boolean button = false;
	private String Profile = "";
	private HashMap<String, Object> map = new HashMap<>();
	private String Path = "";
	private boolean checkAppTheme = false;
	private double clickSounds = 0;
	
	private Intent intent = new Intent();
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
	private SharedPreferences AppTheme;
	private AlertDialog.Builder d;
	private StorageReference Upload = _firebase_storage.getReference("Upload");
	private OnCompleteListener<Uri> _Upload_upload_success_listener;
	private OnSuccessListener<FileDownloadTask.TaskSnapshot> _Upload_download_success_listener;
	private OnSuccessListener _Upload_delete_success_listener;
	private OnProgressListener _Upload_upload_progress_listener;
	private OnProgressListener _Upload_download_progress_listener;
	private OnFailureListener _Upload_failure_listener;
	private Intent image_picker = new Intent(Intent.ACTION_GET_CONTENT);
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = EditProfileBinding.inflate(getLayoutInflater());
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
		Auth = FirebaseAuth.getInstance();
		AppTheme = getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		d = new AlertDialog.Builder(this);
		image_picker.setType("image/*");
		image_picker.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
		ClickSound = getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.imageviewLogut.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewLogut);
			if (checkAppTheme) {
				final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(EditProfileActivity.this);
				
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
				binding.textviewMessage.setText("Signout?");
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
						FirebaseAuth.getInstance().signOut();
						intent.setClass(getApplicationContext(), MainActivity.class);
						intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
						startActivity(intent);
						bottomSheetDialog.dismiss();
					}
				});
				bottomSheetDialog.show();
			} else {
				final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(EditProfileActivity.this);
				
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
				binding.textviewMessage.setText("Signout?");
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
						FirebaseAuth.getInstance().signOut();
						intent.setClass(getApplicationContext(), MainActivity.class);
						intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
						startActivity(intent);
						bottomSheetDialog.dismiss();
					}
				});
				bottomSheetDialog.show();
			}
		});
		
		binding.imageview7.setOnClickListener(_v -> {
			_clickAnimation(binding.imageview7);
			if (button) {
				button = false;
				_TransitionManager(binding.linearBase, 300);
				binding.linear23.setVisibility(View.VISIBLE);
			} else {
				button = true;
				_TransitionManager(binding.linearBase, 300);
				binding.linear23.setVisibility(View.GONE);
			}
		});
		
		binding.imageviewProfile1.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewProfile1);
			_TransitionManager(binding.linearBase, 300);
			Profile = "Profile_1";
			button = true;
			binding.linear23.setVisibility(View.GONE);
			binding.circleimageviewProfile.setImageResource(R.drawable.sample_user);
		});
		
		binding.imageviewProfile2.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewProfile2);
			_TransitionManager(binding.linearBase, 300);
			Profile = "Profile_2";
			button = true;
			binding.linear23.setVisibility(View.GONE);
			binding.circleimageviewProfile.setImageResource(R.drawable.profile_1_);
		});
		
		binding.imageviewProfile3.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewProfile3);
			_TransitionManager(binding.linearBase, 300);
			Profile = "Profile_3";
			button = true;
			binding.linear23.setVisibility(View.GONE);
			binding.circleimageviewProfile.setImageResource(R.drawable.profile_2_);
		});
		
		binding.imageviewProfile4.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewProfile4);
			_TransitionManager(binding.linearBase, 300);
			Profile = "Profile_4";
			button = true;
			binding.linear23.setVisibility(View.GONE);
			binding.circleimageviewProfile.setImageResource(R.drawable.profile_3_);
		});
		
		binding.imageviewProfile5.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewProfile5);
			_TransitionManager(binding.linearBase, 300);
			Profile = "Profile_5";
			button = true;
			binding.linear23.setVisibility(View.GONE);
			binding.circleimageviewProfile.setImageResource(R.drawable.profile_4_);
		});
		
		binding.imageviewProfile6.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewProfile6);
			_TransitionManager(binding.linearBase, 300);
			Profile = "Profile_6";
			button = true;
			binding.linear23.setVisibility(View.GONE);
			binding.circleimageviewProfile.setImageResource(R.drawable.profile_5);
		});
		
		binding.imageviewProfile7.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewProfile7);
			_TransitionManager(binding.linearBase, 300);
			Profile = "Profile_7";
			button = true;
			binding.linear23.setVisibility(View.GONE);
			binding.circleimageviewProfile.setImageResource(R.drawable.profile_6);
		});
		
		binding.imageviewProfile8.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewProfile8);
			_TransitionManager(binding.linearBase, 300);
			Profile = "Profile_8";
			button = true;
			binding.linear23.setVisibility(View.GONE);
			binding.circleimageviewProfile.setImageResource(R.drawable.profile_7_);
		});
		
		binding.imageviewProfile9.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewProfile9);
			startActivityForResult(image_picker, REQ_CD_IMAGE_PICKER);
		});
		
		binding.materialbuttonSubmitChanges.setOnClickListener(_v -> {
			if (checkAppTheme) {
				final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(EditProfileActivity.this);
				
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
				binding.materialbutton1.setText("        Later         ");
				binding.materialbutton2.setText("       Restart       ");
				binding.materialbutton1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						bottomSheetDialog.dismiss();
					}
				});
				binding.materialbutton2.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						map = new HashMap<>();
						map.put("Username", binding.edittextUsername.getText().toString());
						map.put("Profile", Profile);
						if (binding.switchGenderChange.isChecked()) map.put("Gender", "Female"); else map.put("Gender", "Male");
						Users.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
						map.clear();
						intent.setClass(getApplicationContext(), MainActivity.class);
						startActivity(intent);
						bottomSheetDialog.dismiss();
					}
				});
				bottomSheetDialog.show();
			} else {
				final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(EditProfileActivity.this);
				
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
				binding.materialbutton1.setText("        Later         ");
				binding.materialbutton2.setText("       Restart       ");
				binding.materialbutton1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						bottomSheetDialog.dismiss();
					}
				});
				binding.materialbutton2.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						map = new HashMap<>();
						map.put("Username", binding.edittextUsername.getText().toString());
						map.put("Profile", Profile);
						if (binding.switchGenderChange.isChecked()) map.put("Gender", "Female"); else map.put("Gender", "Male");
						Users.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
						map.clear();
						intent.setClass(getApplicationContext(), MainActivity.class);
						startActivity(intent);
						bottomSheetDialog.dismiss();
					}
				});
				bottomSheetDialog.show();
			}
		});
		
		binding.imageviewCopy.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewCopy);
			((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", binding.textviewUid.getText().toString()));
			binding.textviewMale.setTypeface(Typeface.DEFAULT, 1);
		});
		
		_Users_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					if (_childValue.containsKey("Username")) {
						binding.textviewUsername.setText(_childValue.get("Username").toString());
						binding.edittextUsername.setText(_childValue.get("Username").toString());
					} else {
						binding.textviewUsername.setText("n/a");
						binding.edittextUsername.setText("n/a");
					}
					if (_childValue.containsKey("UID")) binding.textviewUid.setText(_childValue.get("UID").toString()); else binding.textviewUid.setText("n/a");
					if (_childValue.containsKey("Password")) binding.textviewPassword.setText(_childValue.get("Password").toString()); else binding.textviewPassword.setText("n/a");
					if (_childValue.containsKey("Gender")) {
						if (_childValue.get("Gender").toString().equals("Male")) binding.switchGenderChange.setChecked(false); else binding.switchGenderChange.setChecked(true);
					}
					if (_childValue.containsKey("Profile")) Profile = _childValue.get("Profile").toString(); else Profile = _childValue.get("Profile").toString();
					if (_childValue.get("Profile").toString().equals("Profile_1")) {
						binding.circleimageviewProfile.setImageResource(R.drawable.sample_user);
					} else {
						if (_childValue.get("Profile").toString().equals("Profile_2")) {
							binding.circleimageviewProfile.setImageResource(R.drawable.profile_1_);
						} else {
							if (_childValue.get("Profile").toString().equals("Profile_3")) {
								binding.circleimageviewProfile.setImageResource(R.drawable.profile_2_);
							} else {
								if (_childValue.get("Profile").toString().equals("Profile_4")) {
									binding.circleimageviewProfile.setImageResource(R.drawable.profile_3_);
								} else {
									if (_childValue.get("Profile").toString().equals("Profile_5")) {
										binding.circleimageviewProfile.setImageResource(R.drawable.profile_4_);
									} else {
										if (_childValue.get("Profile").toString().equals("Profile_6")) {
											binding.circleimageviewProfile.setImageResource(R.drawable.profile_5_);
										} else {
											if (_childValue.get("Profile").toString().equals("Profile_7")) {
												binding.circleimageviewProfile.setImageResource(R.drawable.profile_6_);
											} else {
												if (_childValue.get("Profile").toString().equals("Profile_8")) {
													binding.circleimageviewProfile.setImageResource(R.drawable.profile_7_);
												} else {
													if (_childValue.containsKey("Profile")) _ImageView_Loading(binding.circleimageviewProfile, 15, 80, _childValue.get("Profile").toString());
												}
											}
										}
									}
								}
							}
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
		
		_Upload_upload_progress_listener = new OnProgressListener<UploadTask.TaskSnapshot>() {
			@Override
			public void onProgress(UploadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				SketchwareUtil.showMessage(getApplicationContext(), "Progress ".concat("( ".concat(String.valueOf((long)(_progressValue)).concat(" ) !"))));
			}
		};
		
		_Upload_download_progress_listener = new OnProgressListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onProgress(FileDownloadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_Upload_upload_success_listener = new OnCompleteListener<Uri>() {
			@Override
			public void onComplete(Task<Uri> _param1) {
				final String _downloadUrl = _param1.getResult().toString();
				Profile = _downloadUrl;
				button = true;
				SketchwareUtil.showMessage(getApplicationContext(), "Upload Successful !");
				_TransitionManager(binding.linearBase, 300);
				_ImageView_Loading(binding.circleimageviewProfile, 15, 80, _downloadUrl);
				binding.linear23.setVisibility(View.GONE);
			}
		};
		
		_Upload_download_success_listener = new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onSuccess(FileDownloadTask.TaskSnapshot _param1) {
				final long _totalByteCount = _param1.getTotalByteCount();
				
			}
		};
		
		_Upload_delete_success_listener = new OnSuccessListener() {
			@Override
			public void onSuccess(Object _param1) {
				
			}
		};
		
		_Upload_failure_listener = new OnFailureListener() {
			@Override
			public void onFailure(Exception _param1) {
				final String _message = _param1.getMessage();
				SketchwareUtil.showMessage(getApplicationContext(), _message);
				_TransitionManager(binding.linearBase, 300);
				binding.linear23.setVisibility(View.GONE);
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
		_initSlideActivity();
		_removeScollBar(binding.hscroll1);
		button = true;
		binding.linear23.setVisibility(View.GONE);
	}
	
	@Override
	protected void onActivityResult(int _requestCode, int _resultCode, Intent _data) {
		super.onActivityResult(_requestCode, _resultCode, _data);
		
		switch (_requestCode) {
			case REQ_CD_IMAGE_PICKER:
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
				Path = _filePath.get((int)(0));
				Upload.child(Uri.parse(Uri.parse(Path).getLastPathSegment()).getLastPathSegment()).putFile(Uri.fromFile(new File(Path))).addOnFailureListener(_Upload_failure_listener).addOnProgressListener(_Upload_upload_progress_listener).continueWithTask(new Continuation<UploadTask.TaskSnapshot, Task<Uri>>() {
					@Override
					public Task<Uri> then(Task<UploadTask.TaskSnapshot> task) throws Exception {
						return Upload.child(Uri.parse(Uri.parse(Path).getLastPathSegment()).getLastPathSegment()).getDownloadUrl();
					}}).addOnCompleteListener(_Upload_upload_success_listener);
				SketchwareUtil.showMessage(getApplicationContext(), "Upload Start !");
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
				binding.textviewUsername.setTextColor(0xFF000000);
				binding.materialbuttonSubmitChanges.setTextColor(0xFFFFFFFF);
				binding.textviewUid.setTextColor(0xFF000000);
				binding.edittextUsername.setTextColor(0xFF888888);
				binding.textviewPassword.setTextColor(0xFF888888);
				binding.textviewMale.setTextColor(0xFF000000);
				binding.switchGenderChange.setTextColor(0xFFFFFFFF);
				binding.textviewFemale.setTextColor(0xFF000000);
				binding.imageviewCopy.setImageResource(R.drawable.copyb);
				binding.textviewUsername.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.materialbuttonSubmitChanges.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewUid.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.edittextUsername.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewPassword.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewMale.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.switchGenderChange.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewFemale.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearProfileImage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearUid.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearUsername.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearPassword.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearGender.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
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
				binding.textviewUsername.setTextColor(0xFFFFFFFF);
				binding.materialbuttonSubmitChanges.setTextColor(0xFFFFFFFF);
				binding.textviewUid.setTextColor(0xFFFFFFFF);
				binding.edittextUsername.setTextColor(0xFF888888);
				binding.textviewPassword.setTextColor(0xFF888888);
				binding.textviewMale.setTextColor(0xFFFFFFFF);
				binding.switchGenderChange.setTextColor(0xFFFFFFFF);
				binding.textviewFemale.setTextColor(0xFFFFFFFF);
				binding.imageviewCopy.setImageResource(R.drawable.copy);
				binding.textviewUsername.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.materialbuttonSubmitChanges.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewUid.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.edittextUsername.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewPassword.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewMale.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.switchGenderChange.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewFemale.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearProfileImage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearUid.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearUsername.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearPassword.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearGender.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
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
				binding.textviewUsername.setTextColor(0xFFFFFFFF);
				binding.materialbuttonSubmitChanges.setTextColor(0xFFFFFFFF);
				binding.textviewUid.setTextColor(0xFFFFFFFF);
				binding.edittextUsername.setTextColor(0xFF888888);
				binding.textviewPassword.setTextColor(0xFF888888);
				binding.textviewMale.setTextColor(0xFFFFFFFF);
				binding.switchGenderChange.setTextColor(0xFFFFFFFF);
				binding.textviewFemale.setTextColor(0xFFFFFFFF);
				binding.imageviewCopy.setImageResource(R.drawable.copy);
				binding.textviewUsername.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.materialbuttonSubmitChanges.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewUid.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.edittextUsername.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewPassword.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewMale.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.switchGenderChange.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewFemale.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearProfileImage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearUid.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearUsername.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearPassword.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearGender.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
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
				binding.textviewUsername.setTextColor(0xFF000000);
				binding.materialbuttonSubmitChanges.setTextColor(0xFFFFFFFF);
				binding.textviewUid.setTextColor(0xFF000000);
				binding.edittextUsername.setTextColor(0xFF888888);
				binding.textviewPassword.setTextColor(0xFF888888);
				binding.textviewMale.setTextColor(0xFF000000);
				binding.switchGenderChange.setTextColor(0xFFFFFFFF);
				binding.textviewFemale.setTextColor(0xFF000000);
				binding.imageviewCopy.setImageResource(R.drawable.copyb);
				binding.textviewUsername.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.materialbuttonSubmitChanges.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewUid.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.edittextUsername.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewPassword.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewMale.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.switchGenderChange.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewFemale.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearProfileImage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearUid.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearUsername.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearPassword.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearGender.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
			}
		}
	}
	
	
	public void _TransitionManager(final View _view, final double _duration) {
		LinearLayout viewgroup =(LinearLayout) _view;
		
		android.transition.AutoTransition autoTransition = new android.transition.AutoTransition(); autoTransition.setDuration((long)_duration); android.transition.TransitionManager.beginDelayedTransition(viewgroup, autoTransition);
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
	
	
	public void _removeScollBar(final View _view) {
		_view.setVerticalScrollBarEnabled(false); _view.setHorizontalScrollBarEnabled(false);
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