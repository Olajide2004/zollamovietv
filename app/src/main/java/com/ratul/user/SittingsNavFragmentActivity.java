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
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.CompoundButton;
import android.widget.ListView;
import androidx.annotation.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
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
import java.util.regex.*;
import org.jetbrains.kotlin.*;
import org.json.*;
import java.util.List;
import java.util.HashMap;
import android.widget.ListView;
import android.view.ViewGroup;
import android.view.View;
import android.view.LayoutInflater;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.Observer;
import androidx.fragment.app.Fragment;
import androidx.core.app.ActivityOptionsCompat;
import android.os.StatFs;
import android.os.Environment;
//MaterialButton
import com.google.android.material.button.MaterialButton;;

public class SittingsNavFragmentActivity extends Fragment {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private DownloadViewModel downloadViewModel;
	private DownloadAdapter downloadAdapter;
	private List<HashMap<String, Object>> downloadList = new ArrayList<>();
	private SittingsNavFragmentBinding binding;
	private String imageQuality = "";
	private HashMap<String, Object> map = new HashMap<>();
	private boolean checkAppTheme = false;
	private double totalStorage = 0;
	private double availableStorage = 0;
	private double availablePercentage = 0;
	private double clickSounds = 0;
	
	private Intent page = new Intent();
	private SharedPreferences AppVersion;
	private SharedPreferences AppTheme;
	private SharedPreferences Quality;
	private SharedPreferences Notif_Permission;
	private OnCompleteListener cloudMessage_onCompleteListener;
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
	private SharedPreferences Downloads;
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	
	@Override
	public View onCreateView(LayoutInflater _inflater, ViewGroup _container, Bundle _savedInstanceState) {
		binding = SittingsNavFragmentBinding.inflate(_inflater, _container, false);
		initialize(_savedInstanceState, binding.getRoot());
		FirebaseApp.initializeApp(getContext());
		initializeLogic();
		return binding.getRoot();
	}
	
	private void initialize(Bundle _savedInstanceState, View _view) {
		AppVersion = getContext().getSharedPreferences("AppVersion", Activity.MODE_PRIVATE);
		AppTheme = getContext().getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		Quality = getContext().getSharedPreferences("Quality", Activity.MODE_PRIVATE);
		Notif_Permission = getContext().getSharedPreferences("Notif_Permission", Activity.MODE_PRIVATE);
		Auth = FirebaseAuth.getInstance();
		Downloads = getContext().getSharedPreferences("Downloads", Activity.MODE_PRIVATE);
		ClickSound = getContext().getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.linearEditProfile.setOnClickListener(_v -> {
			_clickAnimation(binding.linearEditProfile);
			page.setClass(getContext().getApplicationContext(), EditProfileActivity.class);
			page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
			startActivity(page);
		});
		
		binding.linearHelpInformation.setOnClickListener(_v -> {
			_clickAnimation(binding.linearHelpInformation);
			page.setClass(getContext().getApplicationContext(), HelpInformationActivity.class);
			page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
			startActivity(page);
		});
		
		binding.linearUserRequests.setOnClickListener(_v -> {
			_clickAnimation(binding.linearUserRequests);
			page.setClass(getContext().getApplicationContext(), UserRequestsActivity.class);
			page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
			startActivity(page);
		});
		
		binding.switchNotifications.setOnClickListener(_v -> {
			if (binding.switchNotifications.isChecked()) {
				if (SketchwareUtil.isConnected(getContext().getApplicationContext())) {
					FirebaseMessaging.getInstance().subscribeToTopic("all").addOnCompleteListener(new OnCompleteListener<Void>() {
						@Override
						public void onComplete(@NonNull Task<Void> task) {
							if (task.isSuccessful()) {
								Notif_Permission.edit().putString("-Notification", "True").commit();
							} else {
								Notif_Permission.edit().putString("-Notification", "False").commit();
								SketchwareUtil.showMessage(getContext().getApplicationContext(), "Failed to subscribe, please try again later!");
							}
						}
					});
				} else {
					SketchwareUtil.showMessage(getContext().getApplicationContext(), "No Internet Connection...");
				}
			} else {
				if (SketchwareUtil.isConnected(getContext().getApplicationContext())) {
					FirebaseMessaging.getInstance().unsubscribeFromTopic("all").addOnCompleteListener(new OnCompleteListener<Void>() {
						@Override
						public void onComplete(@NonNull Task<Void> task) {
							if (task.isSuccessful()) {
								Notif_Permission.edit().putString("-Notification", "False").commit();
							} else {
								Notif_Permission.edit().putString("-Notification", "False").commit();
								SketchwareUtil.showMessage(getContext().getApplicationContext(), "Failed to unsubscribe, please try again later!");
							}
						}
					});
				} else {
					SketchwareUtil.showMessage(getContext().getApplicationContext(), "No Internet Connection...");
				}
			}
		});
		
		binding.switchImageQuality.setOnCheckedChangeListener((_buttonView, _isChecked) -> {
			if (_isChecked) {
				imageQuality = "https://image.tmdb.org/t/p/original";
				Quality.edit().putString("Quality", imageQuality).commit();
			} else {
				imageQuality = "https://image.tmdb.org/t/p/w500";
				Quality.edit().putString("Quality", imageQuality).commit();
			}
		});
		
		binding.switchAppTheme.setOnClickListener(_v -> {
			if (checkAppTheme) {
				final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(requireActivity());
				
				View bottomSheetView; bottomSheetView = getActivity().getLayoutInflater().inflate(R.layout.buttom_dialog,null );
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
				binding.textviewMessage.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
				binding.materialbutton1.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.materialbutton2.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF111111));
				binding.linear4.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.materialbutton1.setText("Later");
				binding.materialbutton2.setText("Restart");
				binding.materialbutton1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						bottomSheetDialog.dismiss();
					}
				});
				binding.materialbutton2.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						page.setClass(getContext().getApplicationContext(), MainActivity.class);
						page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
						startActivity(page);
						bottomSheetDialog.dismiss();
						AppTheme.edit().putString("AppTheme", "True").commit();
					}
				});
				bottomSheetDialog.show();
			} else {
				final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(requireActivity());
				
				View bottomSheetView; bottomSheetView = getActivity().getLayoutInflater().inflate(R.layout.buttom_dialog,null );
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
				binding.textviewMessage.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
				binding.materialbutton1.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.materialbutton2.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFFFFFFF));
				binding.linear4.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.materialbutton1.setText("Later");
				binding.materialbutton2.setText("Restart");
				binding.materialbutton1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						bottomSheetDialog.dismiss();
					}
				});
				binding.materialbutton2.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						page.setClass(getContext().getApplicationContext(), MainActivity.class);
						page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
						startActivity(page);
						bottomSheetDialog.dismiss();
						AppTheme.edit().putString("AppTheme", "False").commit();
					}
				});
				bottomSheetDialog.show();
			}
		});
		
		binding.switchClickSound.setOnClickListener(_v -> {
			if (binding.switchClickSound.isChecked()) ClickSound.edit().putString("ClickSound", "True").commit(); else ClickSound.edit().putString("ClickSound", "False").commit();
		});
		
		binding.textviewPrivacyPolicy.setOnClickListener(_v -> {
			_clickAnimation(binding.textviewPrivacyPolicy);
			page.setClass(getContext().getApplicationContext(), PrivacyPolicyActivity.class);
			page.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
			startActivity(page);
		});
		
		cloudMessage_onCompleteListener = new OnCompleteListener<InstanceIdResult>() {
			@Override
			public void onComplete(Task<InstanceIdResult> task) {
				final boolean _success = task.isSuccessful();
				final String _token = task.isSuccessful() ? task.getResult().getToken() : "";
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_Users_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					if (_childValue.containsKey("Username")) binding.textviewUsername.setText(_childValue.get("Username").toString()); else binding.textviewUsername.setText("n/a");
					if (_childValue.containsKey("Email")) binding.textviewEmail.setText(_childValue.get("Email").toString()); else binding.textviewEmail.setText("n/a");
					if (_childValue.get("Profile").toString().equals("Profile_1")) {
						binding.circleimageviewProfile.setImageResource(R.drawable.sample_user);
					} else {
						if (_childValue.get("Profile").toString().equals("Profile_2")) {
							binding.circleimageviewProfile.setImageResource(R.drawable.profile_1);
						} else {
							if (_childValue.get("Profile").toString().equals("Profile_3")) {
								binding.circleimageviewProfile.setImageResource(R.drawable.profile_2);
							} else {
								if (_childValue.get("Profile").toString().equals("Profile_4")) {
									binding.circleimageviewProfile.setImageResource(R.drawable.profile_3);
								} else {
									if (_childValue.get("Profile").toString().equals("Profile_5")) {
										binding.circleimageviewProfile.setImageResource(R.drawable.profile_4);
									} else {
										if (_childValue.get("Profile").toString().equals("Profile_6")) {
											binding.circleimageviewProfile.setImageResource(R.drawable.profile_5);
										} else {
											if (_childValue.get("Profile").toString().equals("Profile_7")) {
												binding.circleimageviewProfile.setImageResource(R.drawable.profile_6);
											} else {
												if (_childValue.get("Profile").toString().equals("Profile_8")) {
													binding.circleimageviewProfile.setImageResource(R.drawable.profile_7);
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
		downloadAdapter = new DownloadAdapter(getContext(), downloadList); listViewDownloads.setAdapter(downloadAdapter);
		setListViewHeightBasedOnItems(listViewDownloads);
		_UI();
		_removeScollBar(binding.vscroll1);
		binding.textviewVersion.setText(AppVersion.getString("Version", ""));
		//Subscribed to notification
		if (Notif_Permission.contains("-Notification")) {
			if (Notif_Permission.getString("-Notification", "").equals("True")) binding.switchNotifications.setChecked(true); else binding.switchNotifications.setChecked(false);
		} else {
			binding.switchNotifications.setChecked(false);
		}
		//Image Quality
		if (Quality.contains("Quality")) {
			if (Quality.getString("Quality", "").equals("https://image.tmdb.org/t/p/original")) binding.switchImageQuality.setChecked(true); else binding.switchImageQuality.setChecked(false);
		} else {
			binding.switchImageQuality.setChecked(false);
			Quality.edit().putString("Quality", "https://image.tmdb.org/t/p/w500").commit();
		}
		//AppTheme
		if (AppTheme.contains("AppTheme")) {
			if (AppTheme.getString("AppTheme", "").equals("True")) {
				checkAppTheme = false;
				binding.switchAppTheme.setChecked(false);
			} else {
				checkAppTheme = true;
				binding.switchAppTheme.setChecked(true);
			}
		} else {
			checkAppTheme = true;
			binding.switchAppTheme.setChecked(true);
		}
	}
	@Override
	public void onViewCreated(View view, Bundle savedInstanceState) {
		super.onViewCreated(view, savedInstanceState);
		
		// Initialize the ViewModel
		downloadViewModel = new ViewModelProvider(requireActivity()).get(DownloadViewModel.class);
		
		// Observe the download list
		downloadViewModel.getDownloadList().observe(getViewLifecycleOwner(), new Observer<List<HashMap<String, Object>>>() {
			@Override
			public void onChanged(List<HashMap<String, Object>> newDownloadList) {
				if (newDownloadList != null) {
					downloadList.clear();
					downloadList.addAll(newDownloadList);
					downloadAdapter.notifyDataSetChanged();
					setListViewHeightBasedOnItems(listViewDownloads);
				}
			}
		});
	}
	
	public void updateDownloadProgress(String url, long progressPercent, long totalBytes, long downloadedBytes) { 
		downloadViewModel.updateProgress(url, progressPercent, totalBytes, downloadedBytes);
	}
	{
	}
	
	
	@Override
	public void onStart() {
		super.onStart();
		soundNum = new SoundPool((int)(1), AudioManager.STREAM_MUSIC, 0);
		clickSounds = soundNum.load(getContext().getApplicationContext(), R.raw.click, 1);;
		if (ClickSound.contains("ClickSound")) {
			if (ClickSound.getString("ClickSound", "").equals("True")) binding.switchClickSound.setChecked(true); else binding.switchClickSound.setChecked(false);
		} else {
			binding.switchClickSound.setChecked(false);
		}
	}
	public void _UI() {
		if (AppTheme.contains("AppTheme")) {
			if (AppTheme.getString("AppTheme", "").equals("True")) {
				binding.linearBase.setBackgroundColor(0xFFFFFFFF);
				binding.imageviewEditProfile.setImageResource(R.drawable.userb);
				binding.imageviewNotifications.setImageResource(R.drawable.bellnotificationb);
				binding.imageviewImageQuality.setImageResource(R.drawable.imageb);
				binding.imageviewAppTheme.setImageResource(R.drawable.darkmodeb);
				binding.imageviewClickSound.setImageResource(R.drawable.clickb);
				binding.imageviewHelpInformation.setImageResource(R.drawable.interrogationb);
				binding.imageviewUserRequests.setImageResource(R.drawable.requestb);
				binding.textviewUsername.setTextColor(0xFF000000);
				binding.textviewEmail.setTextColor(0xFF000000);
				binding.textviewEditProfile.setTextColor(0xFF000000);
				binding.textviewNotifications.setTextColor(0xFF000000);
				binding.textviewImageQuality.setTextColor(0xFF000000);
				binding.textviewAppTheme.setTextColor(0xFF000000);
				binding.textviewClickSound.setTextColor(0xFF000000);
				binding.textviewHelpInformation.setTextColor(0xFF000000);
				binding.textviewUserRequests.setTextColor(0xFF000000);
				binding.textviewTotalStorage.setTextColor(0xFF000000);
				binding.textviewAvailableStorage.setTextColor(0xFF000000);
				binding.textviewDownloadManager.setTextColor(0xFF000000);
				binding.textviewAboutMe.setTextColor(0xFF000000);
				binding.textviewPrivacyPolicy.setTextColor(0xFF2196F3);
				binding.textviewVersion.setTextColor(0xFF000000);
				binding.textviewUsername.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewEmail.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewEditProfile.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewNotifications.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewImageQuality.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewAppTheme.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewClickSound.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewHelpInformation.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewUserRequests.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewTotalStorage.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewAvailableStorage.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewDownloadManager.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewAboutMe.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
				binding.textviewPrivacyPolicy.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
				binding.textviewVersion.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.linearEditProfile.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearNotifications.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearImageQuality.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearAppTheme.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearClickSound.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearHelpInformation.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearUserRequests.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearStorage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearCredit.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
			} else {
				binding.linearBase.setBackgroundColor(0xFF111111);
				binding.imageviewEditProfile.setImageResource(R.drawable.useredit);
				binding.imageviewNotifications.setImageResource(R.drawable.bellnotification);
				binding.imageviewImageQuality.setImageResource(R.drawable.image);
				binding.imageviewAppTheme.setImageResource(R.drawable.darkmode);
				binding.imageviewClickSound.setImageResource(R.drawable.click);
				binding.imageviewHelpInformation.setImageResource(R.drawable.interrogation);
				binding.imageviewUserRequests.setImageResource(R.drawable.request);
				binding.textviewUsername.setTextColor(0xFFFFFFFF);
				binding.textviewEmail.setTextColor(0xFFFFFFFF);
				binding.textviewEditProfile.setTextColor(0xFFFFFFFF);
				binding.textviewNotifications.setTextColor(0xFFFFFFFF);
				binding.textviewImageQuality.setTextColor(0xFFFFFFFF);
				binding.textviewAppTheme.setTextColor(0xFFFFFFFF);
				binding.textviewClickSound.setTextColor(0xFFFFFFFF);
				binding.textviewHelpInformation.setTextColor(0xFFFFFFFF);
				binding.textviewUserRequests.setTextColor(0xFFFFFFFF);
				binding.textviewTotalStorage.setTextColor(0xFFFFFFFF);
				binding.textviewAvailableStorage.setTextColor(0xFFFFFFFF);
				binding.textviewDownloadManager.setTextColor(0xFFFFFFFF);
				binding.textviewAboutMe.setTextColor(0xFFFFFFFF);
				binding.textviewPrivacyPolicy.setTextColor(0xFF2196F3);
				binding.textviewVersion.setTextColor(0xFFFFFFFF);
				binding.textviewUsername.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewEmail.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewEditProfile.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewNotifications.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewImageQuality.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewAppTheme.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewClickSound.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewHelpInformation.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewUserRequests.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewTotalStorage.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewAvailableStorage.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewDownloadManager.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewAboutMe.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
				binding.textviewPrivacyPolicy.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
				binding.textviewVersion.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.linearEditProfile.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearNotifications.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearImageQuality.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearAppTheme.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearClickSound.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearHelpInformation.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearUserRequests.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearStorage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearCredit.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
			}
		} else {
			int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
			
			if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
				binding.linearBase.setBackgroundColor(0xFF111111);
				binding.imageviewEditProfile.setImageResource(R.drawable.useredit);
				binding.imageviewNotifications.setImageResource(R.drawable.bellnotification);
				binding.imageviewImageQuality.setImageResource(R.drawable.image);
				binding.imageviewAppTheme.setImageResource(R.drawable.darkmode);
				binding.imageviewClickSound.setImageResource(R.drawable.click);
				binding.imageviewHelpInformation.setImageResource(R.drawable.interrogation);
				binding.imageviewUserRequests.setImageResource(R.drawable.request);
				binding.textviewUsername.setTextColor(0xFFFFFFFF);
				binding.textviewEmail.setTextColor(0xFFFFFFFF);
				binding.textviewEditProfile.setTextColor(0xFFFFFFFF);
				binding.textviewNotifications.setTextColor(0xFFFFFFFF);
				binding.textviewImageQuality.setTextColor(0xFFFFFFFF);
				binding.textviewAppTheme.setTextColor(0xFFFFFFFF);
				binding.textviewClickSound.setTextColor(0xFFFFFFFF);
				binding.textviewHelpInformation.setTextColor(0xFFFFFFFF);
				binding.textviewUserRequests.setTextColor(0xFFFFFFFF);
				binding.textviewTotalStorage.setTextColor(0xFFFFFFFF);
				binding.textviewAvailableStorage.setTextColor(0xFFFFFFFF);
				binding.textviewDownloadManager.setTextColor(0xFFFFFFFF);
				binding.textviewAboutMe.setTextColor(0xFFFFFFFF);
				binding.textviewPrivacyPolicy.setTextColor(0xFF2196F3);
				binding.textviewVersion.setTextColor(0xFFFFFFFF);
				binding.textviewUsername.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewEmail.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewEditProfile.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewNotifications.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewImageQuality.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewAppTheme.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewClickSound.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewHelpInformation.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewUserRequests.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewTotalStorage.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewAvailableStorage.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewDownloadManager.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewAboutMe.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
				binding.textviewPrivacyPolicy.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
				binding.textviewVersion.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.linearEditProfile.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearNotifications.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearImageQuality.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearAppTheme.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearClickSound.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearHelpInformation.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearUserRequests.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearStorage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearCredit.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
			} else {
				binding.linearBase.setBackgroundColor(0xFFFFFFFF);
				binding.imageviewEditProfile.setImageResource(R.drawable.userb);
				binding.imageviewNotifications.setImageResource(R.drawable.bellnotificationb);
				binding.imageviewImageQuality.setImageResource(R.drawable.imageb);
				binding.imageviewAppTheme.setImageResource(R.drawable.darkmodeb);
				binding.imageviewClickSound.setImageResource(R.drawable.clickb);
				binding.imageviewHelpInformation.setImageResource(R.drawable.interrogationb);
				binding.imageviewUserRequests.setImageResource(R.drawable.requestb);
				binding.textviewUsername.setTextColor(0xFF000000);
				binding.textviewEmail.setTextColor(0xFF000000);
				binding.textviewEditProfile.setTextColor(0xFF000000);
				binding.textviewNotifications.setTextColor(0xFF000000);
				binding.textviewImageQuality.setTextColor(0xFF000000);
				binding.textviewAppTheme.setTextColor(0xFF000000);
				binding.textviewClickSound.setTextColor(0xFF000000);
				binding.textviewHelpInformation.setTextColor(0xFF000000);
				binding.textviewUserRequests.setTextColor(0xFF000000);
				binding.textviewTotalStorage.setTextColor(0xFF000000);
				binding.textviewAvailableStorage.setTextColor(0xFF000000);
				binding.textviewDownloadManager.setTextColor(0xFF000000);
				binding.textviewAboutMe.setTextColor(0xFF000000);
				binding.textviewPrivacyPolicy.setTextColor(0xFF2196F3);
				binding.textviewVersion.setTextColor(0xFF000000);
				binding.textviewUsername.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewEmail.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewEditProfile.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewNotifications.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewImageQuality.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewAppTheme.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewClickSound.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewHelpInformation.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewUserRequests.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewTotalStorage.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewAvailableStorage.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewDownloadManager.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewAboutMe.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
				binding.textviewPrivacyPolicy.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
				binding.textviewVersion.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.linearEditProfile.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearNotifications.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearImageQuality.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearAppTheme.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearClickSound.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearHelpInformation.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearUserRequests.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearStorage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearCredit.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
			}
		}
		// Get the full internal storage (not just app storage)
		StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
		
		long total = (long) statFs.getBlockCountLong() * statFs.getBlockSizeLong();
		long available = (long) statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
		
		// Convert bytes to GB
		double totalGB = total / (1024.0 * 1024.0 * 1024.0);
		double availableGB = available / (1024.0 * 1024.0 * 1024.0);
		
		// Calculate available storage percentage
		double percentage = (availableGB / totalGB) * 100;
		
		// Store values in Sketchware variables
		totalStorage = (float) totalGB;
		availableStorage = (float) availableGB;
		availablePercentage = (float) percentage;
		
		// Set text in TextViews
		textview_total_storage.setText("Total Storage: " + String.format("%.2f GB", totalStorage));
		textview_available_storage.setText("Available Storage: " + String.format("%.2f GB", availableStorage));
		
		// Set ProgressBar value (0-100)
		progressbar_storage.setProgress((int) availablePercentage);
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
	
	
	public void _removeScollBar(final View _view) {
		_view.setVerticalScrollBarEnabled(false); _view.setHorizontalScrollBarEnabled(false);
	}
	
	
	public void _TransitionManager(final View _view, final double _duration) {
		LinearLayout viewgroup =(LinearLayout) _view;
		
		android.transition.AutoTransition autoTransition = new android.transition.AutoTransition(); autoTransition.setDuration((long)_duration); android.transition.TransitionManager.beginDelayedTransition(viewgroup, autoTransition);
	}
	
	
	public void _SetHeight() {
	}
	private void setListViewHeightBasedOnItems(ListView listView) {
		ListAdapter adapter = listView.getAdapter();
		if (adapter == null) return;
		
		int totalHeight = 0;
		for (int i = 0; i < adapter.getCount(); i++) {
			View listItem = adapter.getView(i, null, listView);
			listItem.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
			totalHeight += listItem.getMeasuredHeight();
		}
		
		// Add dividers height
		totalHeight += listView.getDividerHeight() * (adapter.getCount() - 1);
		
		// Set ListView height
		ViewGroup.LayoutParams params = listView.getLayoutParams();
		params.height = totalHeight + (listView.getPaddingTop() + listView.getPaddingBottom());
		listView.setLayoutParams(params);
	}
	{
	}
	
	
	public void _ImageView_Loading(final ImageView _view, final double _strokewidth, final double _centerradius, final String _url) {
		
		androidx.swiperefreshlayout.widget.CircularProgressDrawable iTicon = new androidx.swiperefreshlayout.widget.CircularProgressDrawable(getContext().getApplicationContext());
		iTicon.setStrokeWidth((int)_strokewidth);
		iTicon.setCenterRadius((int)_centerradius);
		iTicon.start();
		Glide.with(getContext().getApplicationContext())
		.load(Uri.parse(_url))
		.placeholder(iTicon)
		.into(_view);
	}
	
}