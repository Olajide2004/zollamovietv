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
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.pierfrancescosoffritti.androidyoutubeplayer.*;
import com.ratul.user.databinding.*;
import java.io.*;
import java.text.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.regex.*;
import org.jetbrains.kotlin.*;
import org.json.*;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonElement;
//YouTube
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.*;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.*;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.*;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.options.*;
//DownloadManager
import android.app.DownloadManager;
//Snackbar
import com.google.android.material.snackbar.Snackbar;
//MaterialButton
import com.google.android.material.button.MaterialButton;;

public class MoviesViewActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private ViewGroup rootView;
	private boolean enableSwipe = false;
	private boolean lockSwipe = false;
	private float downX;
	private float downY;
	private float MIN_DISTANCE;
	private MoviesViewBinding binding;
	private boolean favorites_Check = false;
	private boolean recentlyplayed_Check = false;
	private double similarNum = 0;
	private double favoritesNum = 0;
	private double favorites_Position = 0;
	private double recentlyplayedNum = 0;
	private double recentlyplayed_Position = 0;
	private double N = 0;
	private String Similar_Genres = "";
	private String Trailer = "";
	private String Link = "";
	private String castJson = "";
	private String fileName = "";
	private String fileSize = "";
	private String imageQuality = "";
	private String posterLink = "";
	private String TextFormat = "";
	private HashMap<String, Object> movies_Map = new HashMap<>();
	private String PushKey = "";
	private double viewsCount = 0;
	YouTubePlayerView tubeview;
	IFramePlayerOptions iframe;
	YouTubePlayer ytplayer;
	private Snackbar snackbar1;
	private double n = 0;
	private HashMap<String, Object> map = new HashMap<>();
	private double Views = 0;
	private String Username = "";
	private String Profile = "";
	private boolean checkAppTheme = false;
	private String Key = "";
	private String shareDomainLink = "";
	private String Comments_Data = "";
	private String Backdrop = "";
	private String Title = "";
	private double clickSounds = 0;
	
	private ArrayList<HashMap<String, Object>> list_cast = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> cast_Map = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> movies_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> similar_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> favorites_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> recentlyplayed_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> resume_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> comments_Map = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> Favorite_map = new ArrayList<>();
	
	private SharedPreferences Favorites;
	private SharedPreferences RecentlyPlayed;
	private SharedPreferences Lastwatched_Genres;
	private SharedPreferences Activity_Switch;
	private Intent intent = new Intent();
	private SharedPreferences Quality;
	private SharedPreferences Resume_Play;
	private SharedPreferences AppTheme;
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
	private Calendar Cal = Calendar.getInstance();
	private DatabaseReference Movies = _firebase.getReference("Movies");
	private ChildEventListener _Movies_child_listener;
	private DatabaseReference Comments = _firebase.getReference("" + Comments_Data + "");
	private ChildEventListener _Comments_child_listener;
	private  dynamic;
	private OnCompleteListener cloudMessage_onCompleteListener;
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = MoviesViewBinding.inflate(getLayoutInflater());
		setContentView(binding.getRoot());
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		Favorites = getSharedPreferences("Favorites", Activity.MODE_PRIVATE);
		RecentlyPlayed = getSharedPreferences("RecentlyPlayed", Activity.MODE_PRIVATE);
		Lastwatched_Genres = getSharedPreferences("Lastwatched_Genres", Activity.MODE_PRIVATE);
		Activity_Switch = getSharedPreferences("Activity_Switch", Activity.MODE_PRIVATE);
		Quality = getSharedPreferences("Quality", Activity.MODE_PRIVATE);
		Resume_Play = getSharedPreferences("Resume_Play", Activity.MODE_PRIVATE);
		AppTheme = getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		Auth = FirebaseAuth.getInstance();
		ClickSound = getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.imageviewBack.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewBack);
			if (getIntent().hasExtra("Notification")) {
				intent.setClass(getApplicationContext(), HomeActivity.class);
				startActivity(intent);
				finish();
			} else {
				finish();
			}
		});
		
		binding.imageviewFavorites.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewFavorites);
			if (favorites_Check) { 
				// Remove item from favorites by title
				removeFromFavorites();
				
				// Re-run the favorites check using the helper function
				updateFavoritesStatus();
			} else {
				// Add item to favorites
				favorites_Listmap.add(movies_Map);
				Favorites.edit().putString("List", new Gson().toJson(favorites_Listmap)).commit();
				
				// Re-run the favorites check using the helper function
				updateFavoritesStatus();
			}
		});
		
		binding.imageviewShare.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewShare);
			Intent i = new Intent(android.content.Intent.ACTION_SEND); i.setType("text/plain"); i.putExtra(android.content.Intent.EXTRA_TEXT, "https://".concat("web.movies-plus.xyz".concat("/".concat("movies".concat("/".concat("?id=".concat(PushKey))))))); startActivity(Intent.createChooser(i,"https://".concat("web.movies-plus.in".concat("/".concat("movies".concat("/".concat("?id=".concat(PushKey))))))));
		});
		
		binding.linearPlay.setOnClickListener(_v -> {
			_clickAnimation(binding.linearPlay);
			if (Link.equals("n/a")) {
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.linearBase, "No link available!", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
				snackbar1.show();
				
			} else {
				if (recentlyplayed_Check) { 
					// Remove the movie from recently played, then add it back
					removeFromRecentlyPlayed();
					recentlyplayed_Listmap.add(movies_Map);
					
					// Save the updated list to SharedPreferences
					RecentlyPlayed.edit().putString("Movies", new Gson().toJson(recentlyplayed_Listmap)).commit();
					
					// Re-run the recently played check using the helper function
					updateRecentlyPlayedStatus();
				} else {
					// Add the movie to recently played
					recentlyplayed_Listmap.add(movies_Map);
					
					// Save the updated list to SharedPreferences
					RecentlyPlayed.edit().putString("Movies", new Gson().toJson(recentlyplayed_Listmap)).commit();
					
					// Re-run the recently played check using the helper function
					updateRecentlyPlayedStatus();
				}
				Lastwatched_Genres.edit().putString("Genres", movies_Map.get("Genres").toString()).commit();
				Lastwatched_Genres.edit().putString("Title", movies_Map.get("Title").toString()).commit();
				//Moveing to player
				intent.setClass(getApplicationContext(), PlayerActivity.class);
				intent.putExtra("Type", "Movies");
				intent.putExtra("Name", movies_Map.get("Title").toString());
				intent.putExtra("Year", movies_Map.get("Year").toString());
				intent.putExtra("tmdbID", movies_Map.get("tmdbID").toString());
				intent.putExtra("Link", Link);
				startActivity(intent);
				map = new HashMap<>();
				map.put("Views", String.valueOf((long)(Views + 1)));
				Movies.child(PushKey).updateChildren(map);
				map.clear();
			}
		});
		
		binding.linearDownload.setOnClickListener(_v -> {
			_clickAnimation(binding.linearDownload);
			if (Link.equals("n/a")) {
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.linearBase, "No link available!", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
				snackbar1.show();
				
			} else {
				Activity_Switch.edit().putString("Download", Link).commit();
				Activity_Switch.edit().putString("Poster", posterLink).commit();
				supportFinishAfterTransition();
			}
		});
		
		binding.linearTrailer.setOnClickListener(_v -> {
			_clickAnimation(binding.linearTrailer);
			binding.linearTab1.setVisibility(View.VISIBLE);
			binding.linearTab2.setVisibility(View.GONE);
			binding.linearTab3.setVisibility(View.GONE);
			binding.linearTabPageTrailer.setVisibility(View.VISIBLE);
			binding.linearTabPageSimilar.setVisibility(View.GONE);
			binding.linearTabPageComments.setVisibility(View.GONE);
		});
		
		binding.linearSimilar.setOnClickListener(_v -> {
			_clickAnimation(binding.linearSimilar);
			binding.linearTab1.setVisibility(View.GONE);
			binding.linearTab2.setVisibility(View.VISIBLE);
			binding.linearTab3.setVisibility(View.GONE);
			binding.linearTabPageTrailer.setVisibility(View.GONE);
			binding.linearTabPageSimilar.setVisibility(View.VISIBLE);
			binding.linearTabPageComments.setVisibility(View.GONE);
		});
		
		binding.linearComments.setOnClickListener(_v -> {
			_clickAnimation(binding.linearComments);
			binding.linearTab1.setVisibility(View.GONE);
			binding.linearTab2.setVisibility(View.GONE);
			binding.linearTab3.setVisibility(View.VISIBLE);
			binding.linearTabPageTrailer.setVisibility(View.GONE);
			binding.linearTabPageSimilar.setVisibility(View.GONE);
			binding.linearTabPageComments.setVisibility(View.VISIBLE);
		});
		
		binding.imageviewSend.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewSend);
			if (binding.edittextComments.getText().toString().equals("")) {
				// Initialize and show custom Snackbar for canceling
				snackbar1 = Snackbar.make(binding.linearBase, "Comment cannot  be empty!", Snackbar.LENGTH_SHORT);
				snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
				snackbar1.show();
				
			} else {
				map = new HashMap<>();
				Key = Comments.push().getKey();
				map.put("Name", Username);
				map.put("Profile", Profile);
				map.put("Date", new SimpleDateFormat("HH:mm dd-MM-yyyy").format(Cal.getTime()));
				map.put("PushKey", Key);
				map.put("Key", PushKey);
				map.put("Message", binding.edittextComments.getText().toString());
				map.put("Uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
				Comments.child(Key).updateChildren(map);
				map.clear();
				binding.edittextComments.setText("");
			}
		});
		
		_Users_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					if (_childValue.containsKey("Username")) Username = _childValue.get("Username").toString();
					if (_childValue.containsKey("Profile")) Profile = _childValue.get("Profile").toString();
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
		
		_Movies_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(PushKey)) {
					if (_childValue.containsKey("Views")) {
						Views = Double.parseDouble(_childValue.get("Views").toString());
						binding.textviewViews.setText(new DecimalFormat("00").format(Views));
					} else {
						Views = 0;
						binding.textviewViews.setText("00");
					}
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(PushKey)) {
					if (_childValue.containsKey("Views")) {
						Views = Double.parseDouble(_childValue.get("Views").toString());
						binding.textviewViews.setText(new DecimalFormat("00").format(Views));
					} else {
						Views = 0;
						binding.textviewViews.setText("00");
					}
				}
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
		
		_Comments_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				Comments.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						comments_Map = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								comments_Map.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						if (comments_Map.size() > 0) {
							binding.linearTextComments.setVisibility(View.GONE);
							binding.recyclerviewComments.setVisibility(View.VISIBLE);
							binding.recyclerviewComments.setAdapter(new RecyclerviewCommentsAdapter(comments_Map));
						} else {
							binding.linearTextComments.setVisibility(View.VISIBLE);
							binding.recyclerviewComments.setVisibility(View.GONE);
							
						}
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
				Comments.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						comments_Map = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								comments_Map.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						if (comments_Map.size() > 0) {
							binding.linearTextComments.setVisibility(View.GONE);
							binding.recyclerviewComments.setVisibility(View.VISIBLE);
							binding.recyclerviewComments.setAdapter(new RecyclerviewCommentsAdapter(comments_Map));
						} else {
							binding.linearTextComments.setVisibility(View.VISIBLE);
							binding.recyclerviewComments.setVisibility(View.GONE);
							
						}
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
				Comments.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						comments_Map = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								comments_Map.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						if (comments_Map.size() > 0) {
							binding.linearTextComments.setVisibility(View.GONE);
							binding.recyclerviewComments.setVisibility(View.VISIBLE);
							binding.recyclerviewComments.setAdapter(new RecyclerviewCommentsAdapter(comments_Map));
						} else {
							binding.linearTextComments.setVisibility(View.VISIBLE);
							binding.recyclerviewComments.setVisibility(View.GONE);
							
						}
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
		Comments.addChildEventListener(_Comments_child_listener);
		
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
		_TransitionManager(binding.linearBase, 300);
		_removeScollBar(binding.vscroll1);
		_removeScollBar(binding.recyclerviewCast);
		if (Quality.contains("Quality")) {
			if (Quality.getString("Quality", "").equals("https://image.tmdb.org/t/p/original")) imageQuality = Quality.getString("Quality", ""); else imageQuality = Quality.getString("Quality", "");
		} else {
			imageQuality = "https://image.tmdb.org/t/p/w500";
		}
		if (Resume_Play.contains("Resume")) {
			resume_Listmap = new Gson().fromJson(Resume_Play.getString("Resume", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
		} else {
			//Do Nothing
		}
		if (Activity_Switch.getString("Resume", "").equals("true")) {
			binding.textviewPlay.setText("Resume");
			binding.imageview11.setImageResource(R.drawable.playpause);
		} else {
			binding.textviewPlay.setText("Play");
			binding.imageview11.setImageResource(R.drawable.play_banner);
		}
		if (Activity_Switch.contains("Movies_Map")) _Set_Movie_Data(Activity_Switch.getString("Movies_Map", "")); else finish();
		Comments.removeEventListener(_Comments_child_listener);
		Comments_Data = "Movies".concat("/".concat(PushKey.concat("/".concat("Comments"))));
		Comments =
		_firebase.getReference(Comments_Data);
		Comments.addChildEventListener(_Comments_child_listener);
		getWindow().getDecorView().setBackgroundResource(android.R.color.transparent); 
		ViewConfiguration vc = ViewConfiguration.get(this);
		MIN_DISTANCE = vc.getScaledTouchSlop();
		
		rootView = (ViewGroup) ((ViewGroup) this.findViewById(android.R.id.content)).getChildAt(0);
		
	}
	// Detect touch events
	@Override
	public boolean dispatchTouchEvent(MotionEvent event) { 
		switch (event.getAction()) { 
			case MotionEvent.ACTION_DOWN: 
			downX = event.getRawX();
			downY = event.getRawY();
			
			enableSwipe = false;
			lockSwipe = false;
			
			// Convert activity to transparent
			try { 	
				java.lang.reflect.Method getActivityOptions = Activity.class.getDeclaredMethod("getActivityOptions"); 
				getActivityOptions.setAccessible(true); 
				Object options = getActivityOptions.invoke(this); 
				
				Class<?>[] classes = Activity.class.getDeclaredClasses(); 
				Class<?> translucentConversionListenerClazz = null; 
				
				for (Class clazz : classes) { 
					if (clazz.getSimpleName().contains("TranslucentConversionListener")) { 
						translucentConversionListenerClazz = clazz; 
					} 
				} 
				
				java.lang.reflect.Method convertToTranslucent = Activity.class.getDeclaredMethod(
				"convertToTranslucent", translucentConversionListenerClazz, ActivityOptions.class
				); 
				convertToTranslucent.setAccessible(true); 
				convertToTranslucent.invoke(this, null, options); 
			} catch (Throwable t) {
				// Handle reflection exception
			}
			break; 
			
			case MotionEvent.ACTION_MOVE: 
			if (!lockSwipe) {
				if (enableSwipe) {
					float translation = event.getRawX() - downX - MIN_DISTANCE;
					
					if (translation >= rootView.getWidth() || translation <= 0) {
						rootView.setTranslationX(0);
					} else {
						rootView.setTranslationX(translation);
					}
				} else {
					float translation = event.getRawX() - downX;
					
					if (Math.abs(event.getRawY() - downY) >= MIN_DISTANCE) {
						enableSwipe = false;
						lockSwipe = true;
					} else {
						enableSwipe = event.getRawX() - downX >= MIN_DISTANCE;
					}
				}
			}
			break; 
			
			case MotionEvent.ACTION_UP: 
			if (rootView.getTranslationX() > rootView.getWidth() / 5) {
				rootView.animate()
				.translationX(rootView.getWidth())
				.setListener(new AnimatorListenerAdapter() { 
					@Override 
					public void onAnimationEnd(Animator animation) { 
						super.onAnimationEnd(animation);
						if (getIntent().hasExtra("Notification")) {
							intent.setClass(getApplicationContext(), HomeActivity.class);
							startActivity(intent);
							finish();
							overridePendingTransition(0, 0);
						}
						else {
							supportFinishAfterTransition();
						}
					}
				});
			} else {
				rootView.animate()
				.translationX(0)
				.setListener(new AnimatorListenerAdapter() { 
					@Override 
					public void onAnimationEnd(Animator animation) { 
						super.onAnimationEnd(animation);
						
						// Convert activity back to normal
						try {
							java.lang.reflect.Method method = Activity.class.getDeclaredMethod("convertFromTranslucent");
							method.setAccessible(true);
							method.invoke(this);
						} catch (Throwable t) {
							// Handle reflection exception
						}
					}
				});
				
				enableSwipe = false;
				lockSwipe = false;
			}
			break; 
			
			default:
			enableSwipe = false;
			lockSwipe = false;
			break; 
		}
		
		if (enableSwipe) {
			event.setAction(MotionEvent.ACTION_CANCEL);
		}
		return super.dispatchTouchEvent(event);
	}
	
	{
	}
	
	
	@Override
	public void onBackPressed() {
		if (getIntent().hasExtra("Notification")) {
			intent.setClass(getApplicationContext(), HomeActivity.class);
			startActivity(intent);
			finish();
		} else {
			finish();
		}
	}
	
	@Override
	public void onStart() {
		super.onStart();
		// Detach linear_main from its existing parent if necessary
		ViewGroup parent = (ViewGroup) linear_main.getParent();
		if (parent != null) {
			parent.removeView(linear_main);
		}
		
		androidx.core.widget.NestedScrollView nestedScrollView = new androidx.core.widget.NestedScrollView(this);
		
		LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
		ViewGroup.LayoutParams.MATCH_PARENT,
		ViewGroup.LayoutParams.MATCH_PARENT
		);
		nestedScrollView.setLayoutParams(layoutParams);
		
		// Clear existing views from linear_base and set up the scroll view
		linear_base.removeAllViews();
		linear_base.addView(nestedScrollView);
		
		// Add linear_main to the scroll view
		nestedScrollView.addView(linear_main);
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
				binding.textviewTitle.setTextColor(0xFF000000);
				binding.textviewRating.setTextColor(0xFFF71B24);
				binding.textviewYear.setTextColor(0xFF000000);
				binding.textviewViews.setTextColor(0xFF000000);
				binding.textviewAge.setTextColor(0xFF000000);
				binding.textviewLanguage.setTextColor(0xFF000000);
				binding.textviewPlay.setTextColor(0xFFFFFFFF);
				binding.textviewDownload.setTextColor(0xFF000000);
				binding.textviewGenres.setTextColor(0xFF000000);
				binding.textviewOverview.setTextColor(0xFF000000);
				binding.textviewSize.setTextColor(0xFF000000);
				binding.textviewCast.setTextColor(0xFF000000);
				binding.textviewTrailer.setTextColor(0xFF000000);
				binding.textviewSimilar.setTextColor(0xFF000000);
				binding.textviewComments.setTextColor(0xFF000000);
				binding.edittextComments.setTextColor(0xFF888888);
				binding.textview1.setTextColor(0xFF000000);
				binding.imageviewViews.setImageResource(R.drawable.eyeb);
				binding.imageviewFavorites.setImageResource(R.drawable.saveb);
				binding.imageviewShare.setImageResource(R.drawable.shareb);
				binding.imageviewDownload.setImageResource(R.drawable.downb);
				binding.linearShadow.setBackgroundResource(R.drawable.shadow_white);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewRating.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewYear.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewViews.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewAge.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewLanguage.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewGenres.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewOverview.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewSize.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewCast.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTrailer.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewSimilar.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewComments.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearViews.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearAge.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearLanguage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearPlay.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.linearDownload.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFF000000, Color.TRANSPARENT));
				binding.linearTab1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
				binding.linearTab2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
				binding.linearTab3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
				binding.linearCommentsBg.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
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
				binding.textviewTitle.setTextColor(0xFFFFFFFF);
				binding.textviewRating.setTextColor(0xFFF71B24);
				binding.textviewYear.setTextColor(0xFFFFFFFF);
				binding.textviewViews.setTextColor(0xFFFFFFFF);
				binding.textviewAge.setTextColor(0xFFFFFFFF);
				binding.textviewLanguage.setTextColor(0xFFFFFFFF);
				binding.textviewPlay.setTextColor(0xFFFFFFFF);
				binding.textviewDownload.setTextColor(0xFFFFFFFF);
				binding.textviewGenres.setTextColor(0xFFFFFFFF);
				binding.textviewOverview.setTextColor(0xFFFFFFFF);
				binding.textviewSize.setTextColor(0xFFFFFFFF);
				binding.textviewCast.setTextColor(0xFFFFFFFF);
				binding.textviewTrailer.setTextColor(0xFFFFFFFF);
				binding.textviewSimilar.setTextColor(0xFFFFFFFF);
				binding.textviewComments.setTextColor(0xFFFFFFFF);
				binding.edittextComments.setTextColor(0xFF888888);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.imageviewViews.setImageResource(R.drawable.views);
				binding.imageviewFavorites.setImageResource(R.drawable.fav);
				binding.imageviewShare.setImageResource(R.drawable.share);
				binding.imageviewDownload.setImageResource(R.drawable.download);
				binding.linearShadow.setBackgroundResource(R.drawable.shadow_black);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewRating.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewYear.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewViews.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewAge.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewLanguage.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewGenres.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewOverview.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewSize.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewCast.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTrailer.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewSimilar.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewComments.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearViews.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearAge.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearLanguage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearPlay.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.linearDownload.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFFFFFFF, Color.TRANSPARENT));
				binding.linearTab1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
				binding.linearTab2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
				binding.linearTab3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
				binding.linearCommentsBg.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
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
				binding.textviewTitle.setTextColor(0xFFFFFFFF);
				binding.textviewRating.setTextColor(0xFFF71B24);
				binding.textviewYear.setTextColor(0xFFFFFFFF);
				binding.textviewViews.setTextColor(0xFFFFFFFF);
				binding.textviewAge.setTextColor(0xFFFFFFFF);
				binding.textviewLanguage.setTextColor(0xFFFFFFFF);
				binding.textviewPlay.setTextColor(0xFFFFFFFF);
				binding.textviewDownload.setTextColor(0xFFFFFFFF);
				binding.textviewGenres.setTextColor(0xFFFFFFFF);
				binding.textviewOverview.setTextColor(0xFFFFFFFF);
				binding.textviewSize.setTextColor(0xFFFFFFFF);
				binding.textviewCast.setTextColor(0xFFFFFFFF);
				binding.textviewTrailer.setTextColor(0xFFFFFFFF);
				binding.textviewSimilar.setTextColor(0xFFFFFFFF);
				binding.textviewComments.setTextColor(0xFFFFFFFF);
				binding.edittextComments.setTextColor(0xFF888888);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.imageviewViews.setImageResource(R.drawable.views);
				binding.imageviewFavorites.setImageResource(R.drawable.fav);
				binding.imageviewShare.setImageResource(R.drawable.share);
				binding.imageviewDownload.setImageResource(R.drawable.download);
				binding.linearShadow.setBackgroundResource(R.drawable.shadow_black);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewRating.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewYear.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewViews.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewAge.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewLanguage.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewGenres.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewOverview.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewSize.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewCast.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTrailer.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewSimilar.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewComments.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearViews.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearAge.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearLanguage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearPlay.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.linearDownload.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFFFFFFF, Color.TRANSPARENT));
				binding.linearTab1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
				binding.linearTab2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
				binding.linearTab3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
				binding.linearCommentsBg.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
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
				binding.textviewTitle.setTextColor(0xFF000000);
				binding.textviewRating.setTextColor(0xFFF71B24);
				binding.textviewYear.setTextColor(0xFF000000);
				binding.textviewViews.setTextColor(0xFF000000);
				binding.textviewAge.setTextColor(0xFF000000);
				binding.textviewLanguage.setTextColor(0xFF000000);
				binding.textviewPlay.setTextColor(0xFFFFFFFF);
				binding.textviewDownload.setTextColor(0xFF000000);
				binding.textviewGenres.setTextColor(0xFF000000);
				binding.textviewOverview.setTextColor(0xFF000000);
				binding.textviewSize.setTextColor(0xFF000000);
				binding.textviewCast.setTextColor(0xFF000000);
				binding.textviewTrailer.setTextColor(0xFF000000);
				binding.textviewSimilar.setTextColor(0xFF000000);
				binding.textviewComments.setTextColor(0xFF000000);
				binding.edittextComments.setTextColor(0xFF888888);
				binding.textview1.setTextColor(0xFF000000);
				binding.imageviewViews.setImageResource(R.drawable.eyeb);
				binding.imageviewFavorites.setImageResource(R.drawable.saveb);
				binding.imageviewShare.setImageResource(R.drawable.shareb);
				binding.imageviewDownload.setImageResource(R.drawable.downb);
				binding.linearShadow.setBackgroundResource(R.drawable.shadow_white);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewRating.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewYear.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewViews.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewAge.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewLanguage.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewGenres.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewOverview.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewSize.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewCast.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTrailer.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewSimilar.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewComments.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearViews.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearAge.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearLanguage.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearPlay.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.linearDownload.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFF000000, Color.TRANSPARENT));
				binding.linearTab1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
				binding.linearTab2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
				binding.linearTab3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xFFF71B24));
				binding.linearCommentsBg.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
			}
		}
		binding.linearTab1.setVisibility(View.GONE);
		binding.linearTab2.setVisibility(View.VISIBLE);
		binding.linearTab3.setVisibility(View.GONE);
		binding.linearTabPageTrailer.setVisibility(View.GONE);
		binding.linearTabPageSimilar.setVisibility(View.VISIBLE);
		binding.linearTabPageComments.setVisibility(View.GONE);
		binding.recyclerviewCast.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL, false));
		binding.recyclerviewSimilar.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL, false));
		binding.recyclerviewComments.setLayoutManager(new LinearLayoutManager(this));
		binding.textviewAge.setText("18+");
		binding.linearTextComments.setVisibility(View.VISIBLE);
		binding.recyclerviewComments.setVisibility(View.GONE);
		
	}
	
	
	public void _removeScollBar(final View _view) {
		_view.setVerticalScrollBarEnabled(false); _view.setHorizontalScrollBarEnabled(false);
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
	
	
	public void _TransitionManager(final View _view, final double _duration) {
		LinearLayout viewgroup =(LinearLayout) _view;
		
		android.transition.AutoTransition autoTransition = new android.transition.AutoTransition(); autoTransition.setDuration((long)_duration); android.transition.TransitionManager.beginDelayedTransition(viewgroup, autoTransition);
	}
	
	
	public void _Set_Movie_Data(final String _Data) {
		try {
			movies_Map = new Gson().fromJson(_Data, new TypeToken<HashMap<String, Object>>(){}.getType());
			if (movies_Map.containsKey("Poster")) {
				if (movies_Map.get("Poster").toString().equals("n/a")) {
					posterLink = "n/a";
				} else {
					if (movies_Map.get("Type").toString().equals("TMDB")) posterLink = imageQuality.concat(movies_Map.get("Poster").toString()); else posterLink = movies_Map.get("Poster").toString();
				}
			} else {
				posterLink = "n/a";
			}
			if (movies_Map.containsKey("Backdrop")) {
				if (movies_Map.get("Backdrop").toString().equals("n/a")) {
					if (movies_Map.containsKey("Poster")) {
						if (movies_Map.get("Poster").toString().equals("n/a")) {
							binding.imageviewBackdrop.setImageResource(R.drawable.logogray);
						} else {
							if (movies_Map.get("Type").toString().equals("TMDB")) {
								Backdrop = movies_Map.get("Poster").toString();
								_ImageView_Loading(binding.imageviewBackdrop, 15, 80, imageQuality.concat(movies_Map.get("Poster").toString()));
							} else {
								Backdrop = movies_Map.get("Poster").toString();
								_ImageView_Loading(binding.imageviewBackdrop, 15, 80, movies_Map.get("Poster").toString());
							}
						}
					} else {
						binding.imageviewBackdrop.setImageResource(R.drawable.logo);
					}
				} else {
					if (movies_Map.get("Type").toString().equals("TMDB")) {
						Backdrop = movies_Map.get("Backdrop").toString();
						_ImageView_Loading(binding.imageviewBackdrop, 15, 80, imageQuality.concat(movies_Map.get("Backdrop").toString()));
					} else {
						Backdrop = movies_Map.get("Backdrop").toString();
						_ImageView_Loading(binding.imageviewBackdrop, 15, 80, movies_Map.get("Backdrop").toString());
					}
				}
			} else {
				if (movies_Map.containsKey("Poster")) {
					if (movies_Map.get("Poster").toString().equals("n/a")) {
						binding.imageviewBackdrop.setImageResource(R.drawable.logo);
						posterLink = "n/a";
					} else {
						if (movies_Map.get("Type").toString().equals("TMDB")) {
							_ImageView_Loading(binding.imageviewBackdrop, 15, 80, imageQuality.concat(movies_Map.get("Poster").toString()));
							posterLink = imageQuality.concat(movies_Map.get("Poster").toString());
							Backdrop = movies_Map.get("Poster").toString();
						} else {
							_ImageView_Loading(binding.imageviewBackdrop, 15, 80, movies_Map.get("Poster").toString());
							posterLink = movies_Map.get("Poster").toString();
							Backdrop = movies_Map.get("Poster").toString();
						}
					}
				} else {
					posterLink = "n/a";
					binding.imageviewBackdrop.setImageResource(R.drawable.logo);
				}
			}
			if (movies_Map.containsKey("Logo")) {
				if (movies_Map.get("Logo").toString().equals("n/a")) {
					if (movies_Map.containsKey("Title")) binding.textviewTitle.setText(movies_Map.get("Title").toString()); else binding.textviewTitle.setText("n/a");
					binding.textviewTitle.setVisibility(View.VISIBLE);
					binding.imageviewLogo.setVisibility(View.GONE);
				} else {
					if (movies_Map.get("Type").toString().equals("TMDB")) Glide.with(getApplicationContext()).load(Uri.parse(imageQuality.concat(movies_Map.get("Logo").toString()))).into(binding.imageviewLogo); else Glide.with(getApplicationContext()).load(Uri.parse(movies_Map.get("Logo").toString())).into(binding.imageviewLogo);
					binding.textviewTitle.setVisibility(View.GONE);
					binding.imageviewLogo.setVisibility(View.VISIBLE);
				}
			} else {
				if (movies_Map.containsKey("Title")) binding.textviewTitle.setText(movies_Map.get("Title").toString()); else binding.textviewTitle.setText("n/a");
				binding.textviewTitle.setVisibility(View.VISIBLE);
				binding.imageviewLogo.setVisibility(View.GONE);
			}
			if (movies_Map.containsKey("Title")) Title = movies_Map.get("Title").toString(); else Title = "n/a";
			if (movies_Map.containsKey("Year")) binding.textviewYear.setText(movies_Map.get("Year").toString()); else binding.textviewYear.setText("n/a");
			if (movies_Map.containsKey("Language")) binding.textviewLanguage.setText(movies_Map.get("Language").toString().toUpperCase()); else binding.textviewLanguage.setText("n/a");
			if (movies_Map.containsKey("Vote")) binding.textviewRating.setText(movies_Map.get("Vote").toString()); else binding.textviewRating.setText("n/a");
			if (movies_Map.containsKey("Genres")) {
				binding.textviewGenres.setText(movies_Map.get("Genres").toString().replace(",", "▫️"));
				Similar_Genres = movies_Map.get("Genres").toString().split(",")[0];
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
						try {
							similarNum = 0;
							similar_Listmap.clear();
							Collections.shuffle(movies_Listmap);
							
							for (int i = 0; i < movies_Listmap.size(); i++) {
								// Ensure genre_num is within bounds
								if (similarNum >= movies_Listmap.size()) break;
								
								// Cast genreNum to int and get the movie
								Map<String, Object> movie = movies_Listmap.get((int) similarNum);
								
								// Check if the movie contains the "Genre" key
								if (movie.containsKey("Genres")) {
									String genre = movie.get("Genres").toString();
									
									// Skip if genre is "n/a"
									if (genre.equals("n/a")) {
										similarNum++;
										continue;
									}
									
									// Check if genre matches the provided _genre
									if (genre.contains(Similar_Genres)) {
										// Add the movie to the Genre_List if under 40
										if (similar_Listmap.size() < 40) {
											// Cast movie to HashMap<String, Object> and add
											similar_Listmap.add((HashMap<String, Object>) movie);
										} else {
											break;  // Stop when Genre_List has 40 movies
										}
									}
								}
								
								similarNum++;
							}
							binding.recyclerviewSimilar.setAdapter(new RecyclerviewSimilarAdapter(similar_Listmap));
							binding.linearTabPageSimilar.setVisibility(View.VISIBLE);
						} catch (Exception e) {
							binding.linearTabPageSimilar.setVisibility(View.GONE);
						}
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			} else {
				Similar_Genres = "n/a";
				binding.textviewGenres.setText("n/a");
				binding.linearTabPageSimilar.setVisibility(View.GONE);
			}
			if (movies_Map.containsKey("Overview")) binding.textviewOverview.setText(movies_Map.get("Overview").toString()); else binding.textviewOverview.setText("n/a");
			if (movies_Map.containsKey("Size")) {
				binding.textviewSize.setText(movies_Map.get("Size").toString());
				fileSize = movies_Map.get("Size").toString();
			} else {
				binding.textviewSize.setText("n/a");
				fileSize = "n/a";
			}
			if (movies_Map.containsKey("Trailer")) {
				Trailer = movies_Map.get("Trailer").toString();
				tubeview = new YouTubePlayerView(MoviesViewActivity.this);
				getLifecycle().addObserver(tubeview);
				binding.videoview.addView(binding.tubeview);
				iframe = new IFramePlayerOptions.Builder()
				.controls((int)1)
				.fullscreen((int)0)
				.autoplay((int)0)
				.build();
				tubeview.setEnableAutomaticInitialization(false);
				tubeview.initialize(new AbstractYouTubePlayerListener() {
					@Override
					public void onReady(@NonNull YouTubePlayer youTubePlayer) {
						youTubePlayer.cueVideo(Trailer,0);
					}
				},false, iframe);
			} else {
				Trailer = "n/a";
			}
			if (movies_Map.containsKey("Link")) Link = movies_Map.get("Link").toString(); else Link = "n/a";
			if (movies_Map.containsKey("PushKey")) PushKey = movies_Map.get("PushKey").toString(); else PushKey = "n/a";
			Gson gson = new Gson();
			try {
				JsonObject jsonObject = JsonParser.parseString(new Gson().toJson(movies_Map)).getAsJsonObject();
				if (jsonObject.has("Cast")) {
					castJson = jsonObject.get("Cast").toString();
					
					
					cast_Map = new Gson().fromJson(castJson, new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
					binding.recyclerviewCast.setAdapter(new RecyclerviewCastAdapter(cast_Map));
					binding.linear24.setVisibility(View.VISIBLE);
				} else {
					binding.linear24.setVisibility(View.GONE);
				}
			} catch (Exception e) {
				binding.linear24.setVisibility(View.GONE);
			}
			if (AppTheme.contains("AppTheme")) {
				if (AppTheme.getString("AppTheme", "").equals("True")) {
					//Favorite list check
					// Favorite list check 
					favorites_Listmap.clear();
					
					if (Favorites.contains("List")) {
						favorites_Listmap = new Gson().fromJson(Favorites.getString("List", ""), 
						new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
						
						boolean itemFound = false;
						
						// Loop through the favorites list and check for the current movie
						for (int i = 0; i < favorites_Listmap.size(); i++) {
							if (movies_Map.get("Title").toString().equals(favorites_Listmap.get(i).get("Title").toString())) {
								imageview_favorites.setImageResource(R.drawable.favsel);
								favorites_Position = i; // Store the position of the found item
								favorites_Check = true; // Set the check to true
								itemFound = true; // Mark that we found the item
								break;
							}
						}
						
						// If the item was not found in the favorites list, set the default state
						if (!itemFound) {
							imageview_favorites.setImageResource(R.drawable.saveb);
							favorites_Check = false;
						}
					} else {
						// No favorites exist, set the default state
						imageview_favorites.setImageResource(R.drawable.fav);
						favorites_Check = false;
					}
					
					//RecentlyPlayed Check
					// Recently Played Check 
					recentlyplayed_Listmap.clear();
					
					if (RecentlyPlayed.contains("List")) {
						recentlyplayed_Listmap = new Gson().fromJson(RecentlyPlayed.getString("List", ""), 
						new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
						
						boolean itemFound = false;
						
						// Loop through the recently played list and check for the current movie
						for (int i = 0; i < recentlyplayed_Listmap.size(); i++) {
							if (movies_Map.get("Title").toString().equals(recentlyplayed_Listmap.get(i).get("Title").toString())) {
								recentlyplayed_Position = i; // Store the position of the found item
								recentlyplayed_Check = true; // Set the check to true
								itemFound = true; // Mark that we found the item
								break;
							}
						}
						
						// If the item was not found in the recently played list, set the check to false
						if (!itemFound) {
							recentlyplayed_Check = false;
						}
					} else {
						recentlyplayed_Check = false; // No recently played movies, set the check to false
					}
				} else {
					//Favorite list check
					// Favorite list check 
					favorites_Listmap.clear();
					
					if (Favorites.contains("List")) {
						favorites_Listmap = new Gson().fromJson(Favorites.getString("List", ""), 
						new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
						
						boolean itemFound = false;
						
						// Loop through the favorites list and check for the current movie
						for (int i = 0; i < favorites_Listmap.size(); i++) {
							if (movies_Map.get("Title").toString().equals(favorites_Listmap.get(i).get("Title").toString())) {
								imageview_favorites.setImageResource(R.drawable.favsel);
								favorites_Position = i; // Store the position of the found item
								favorites_Check = true; // Set the check to true
								itemFound = true; // Mark that we found the item
								break;
							}
						}
						
						// If the item was not found in the favorites list, set the default state
						if (!itemFound) {
							imageview_favorites.setImageResource(R.drawable.fav);
							favorites_Check = false;
						}
					} else {
						// No favorites exist, set the default state
						imageview_favorites.setImageResource(R.drawable.fav);
						favorites_Check = false;
					}
					
					//RecentlyPlayed Check
					// Recently Played Check 
					recentlyplayed_Listmap.clear();
					
					if (RecentlyPlayed.contains("List")) {
						recentlyplayed_Listmap = new Gson().fromJson(RecentlyPlayed.getString("List", ""), 
						new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
						
						boolean itemFound = false;
						
						// Loop through the recently played list and check for the current movie
						for (int i = 0; i < recentlyplayed_Listmap.size(); i++) {
							if (movies_Map.get("Title").toString().equals(recentlyplayed_Listmap.get(i).get("Title").toString())) {
								recentlyplayed_Position = i; // Store the position of the found item
								recentlyplayed_Check = true; // Set the check to true
								itemFound = true; // Mark that we found the item
								break;
							}
						}
						
						// If the item was not found in the recently played list, set the check to false
						if (!itemFound) {
							recentlyplayed_Check = false;
						}
					} else {
						recentlyplayed_Check = false; // No recently played movies, set the check to false
					}
				}
			} else {
				//Favorite list check
				// Favorite list check 
				favorites_Listmap.clear();
				
				if (Favorites.contains("List")) {
					favorites_Listmap = new Gson().fromJson(Favorites.getString("List", ""), 
					new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
					
					boolean itemFound = false;
					
					// Loop through the favorites list and check for the current movie
					for (int i = 0; i < favorites_Listmap.size(); i++) {
						if (movies_Map.get("Title").toString().equals(favorites_Listmap.get(i).get("Title").toString())) {
							imageview_favorites.setImageResource(R.drawable.favsel);
							favorites_Position = i; // Store the position of the found item
							favorites_Check = true; // Set the check to true
							itemFound = true; // Mark that we found the item
							break;
						}
					}
					
					// If the item was not found in the favorites list, set the default state
					if (!itemFound) {
						imageview_favorites.setImageResource(R.drawable.fav);
						favorites_Check = false;
					}
				} else {
					// No favorites exist, set the default state
					imageview_favorites.setImageResource(R.drawable.fav);
					favorites_Check = false;
				}
				
				//RecentlyPlayed Check
				// Recently Played Check 
				recentlyplayed_Listmap.clear();
				
				if (RecentlyPlayed.contains("List")) {
					recentlyplayed_Listmap = new Gson().fromJson(RecentlyPlayed.getString("List", ""), 
					new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
					
					boolean itemFound = false;
					
					// Loop through the recently played list and check for the current movie
					for (int i = 0; i < recentlyplayed_Listmap.size(); i++) {
						if (movies_Map.get("Title").toString().equals(recentlyplayed_Listmap.get(i).get("Title").toString())) {
							recentlyplayed_Position = i; // Store the position of the found item
							recentlyplayed_Check = true; // Set the check to true
							itemFound = true; // Mark that we found the item
							break;
						}
					}
					
					// If the item was not found in the recently played list, set the check to false
					if (!itemFound) {
						recentlyplayed_Check = false;
					}
				} else {
					recentlyplayed_Check = false; // No recently played movies, set the check to false
				}
			}
		} catch (Exception e) {
			finish();
		}
	}
	
	
	public void _Favorites_Method() {
	}
	// Function to update favorites status based on the current list and movie
	private void updateFavoritesStatus() {
		// Clear and reload the favorites list from SharedPreferences
		favorites_Listmap.clear();
		favorites_Listmap = new Gson().fromJson(Favorites.getString("List", ""), 
		new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
		
		favoritesNum = 0;
		boolean itemFound = false;
		
		// Loop through the favorites list and update UI accordingly
		for (int i = 0; i < favorites_Listmap.size(); i++) {
			if (movies_Map.get("Title").toString().equals(favorites_Listmap.get(i).get("Title").toString())) {
				imageview_favorites.setImageResource(R.drawable.favsel);
				favorites_Position = i;
				favorites_Check = true;
				itemFound = true;
				break;
			}
		}
		
		// If the item wasn't found, mark as not a favorite
		if (!itemFound) {
			if (AppTheme.contains("AppTheme")) {
				if (AppTheme.getString("AppTheme", "").equals("True")) {
					imageview_favorites.setImageResource(R.drawable.saveb);
				} else {
					imageview_favorites.setImageResource(R.drawable.fav);
				}
			} else {
				imageview_favorites.setImageResource(R.drawable.fav);
			}
			favorites_Check = false;
		}
	}
	
	// Function to remove a movie from the favorites list based on the title
	private void removeFromFavorites() {
		for (int i = 0; i < favorites_Listmap.size(); i++) {
			if (movies_Map.get("Title").toString().equals(favorites_Listmap.get(i).get("Title").toString())) {
				favorites_Listmap.remove(i);
				Favorites.edit().putString("List", new Gson().toJson(favorites_Listmap)).commit();
				break;
			}
		}
	}
	{
	}
	
	
	public void _Recently_Method() {
	}
	// Function to update the recently played status
	private void updateRecentlyPlayedStatus() {
		// Clear and reload the recently played list from SharedPreferences
		recentlyplayed_Listmap.clear();
		if (RecentlyPlayed.contains("List")) {
			recentlyplayed_Listmap = new Gson().fromJson(RecentlyPlayed.getString("List", ""), 
			new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
			
			recentlyplayedNum = 0;
			boolean itemFound = false;
			
			// Loop through the recently played list and update the check accordingly
			for (int i = 0; i < recentlyplayed_Listmap.size(); i++) {
				if (movies_Map.get("Title").toString().equals(recentlyplayed_Listmap.get(i).get("Title").toString())) {
					recentlyplayed_Position = i;
					recentlyplayed_Check = true;
					itemFound = true;
					break;
				}
			}
			
			if (!itemFound) {
				recentlyplayed_Check = false;
			}
		} else {
			recentlyplayed_Check = false;
		}
	}
	
	// Function to remove a movie from the recently played list based on the title
	private void removeFromRecentlyPlayed() {
		for (int i = 0; i < recentlyplayed_Listmap.size(); i++) {
			if (movies_Map.get("Title").toString().equals(recentlyplayed_Listmap.get(i).get("Title").toString())) {
				recentlyplayed_Listmap.remove(i);
				break;
			}
		}
	}
	{
	}
	
	
	public void _ShareLink(final String _domain, final String _type, final String _key) {
		shareDomainLink = "https://".concat(_domain.concat("/".concat(_type.concat("/?".concat(_key)))));
		Intent i = new Intent(android.content.Intent.ACTION_SEND); i.setType("text/plain"); i.putExtra(android.content.Intent.EXTRA_TEXT, shareDomainLink); startActivity(Intent.createChooser(i,shareDomainLink));
	}
	
	public class RecyclerviewCastAdapter extends RecyclerView.Adapter<RecyclerviewCastAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewCastAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getLayoutInflater();
			View _v = _inflater.inflate(R.layout.cast, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			CastBinding binding = CastBinding.bind(_view);
			
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_view.setLayoutParams(_lp);
			if (AppTheme.contains("AppTheme")) {
				if (AppTheme.getString("AppTheme", "").equals("True")) {
					binding.linearBase.setBackgroundColor(Color.TRANSPARENT);
					binding.textviewName.setTextColor(0xFF000000);
					binding.textviewCharacter.setTextColor(0xFF000000);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewCharacter.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				} else {
					binding.linearBase.setBackgroundColor(Color.TRANSPARENT);
					binding.textviewName.setTextColor(0xFFFFFFFF);
					binding.textviewCharacter.setTextColor(0xFFFFFFFF);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewCharacter.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				}
			} else {
				binding.linearBase.setBackgroundColor(Color.TRANSPARENT);
				binding.textviewName.setTextColor(0xFFFFFFFF);
				binding.textviewCharacter.setTextColor(0xFFFFFFFF);
				binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewCharacter.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
			}
			if (_data.get((int)_position).containsKey("name")) binding.textviewName.setText(_data.get((int) _position).get("name").toString()); else binding.textviewName.setText("n/a");
			if (_data.get((int)_position).containsKey("character")) binding.textviewCharacter.setText(_data.get((int) _position).get("character").toString()); else binding.textviewCharacter.setText("n/a");
			if (_data.get((int)_position).containsKey("profile_path")) Glide.with(getApplicationContext()).load(Uri.parse(imageQuality.concat(_data.get((int) _position).get("profile_path").toString()))).into(binding.circleimageviewProfilePath); else binding.circleimageviewProfilePath.setImageResource(R.drawable.logo);
			binding.linearBase.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					_clickAnimation(binding.linearBase);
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
	
	public class RecyclerviewSimilarAdapter extends RecyclerView.Adapter<RecyclerviewSimilarAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewSimilarAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getLayoutInflater();
			View _v = _inflater.inflate(R.layout.movies, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			MoviesBinding binding = MoviesBinding.bind(_view);
			
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_view.setLayoutParams(_lp);
			if (AppTheme.contains("AppTheme")) {
				if (AppTheme.getString("AppTheme", "").equals("True")) {
					binding.linearBase.setBackgroundColor(Color.TRANSPARENT);
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.linearBase.setBackgroundColor(Color.TRANSPARENT);
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				}
			} else {
				binding.linearBase.setBackgroundColor(Color.TRANSPARENT);
				binding.textviewTitle.setTextColor(0xFFFFFFFF);
				binding.textviewRating.setTextColor(0xFFFFFFFF);
				binding.textviewOverview.setTextColor(0xFFFFFFFF);
				binding.textviewRating.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewOverview.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
			}
			if (_data.get((int)_position).containsKey("Vote")) {
				if (_data.get((int) _position).get("Vote").toString().equals("n/a")) binding.textviewRating.setText("n/a"); else binding.textviewRating.setText(_data.get((int) _position).get("Vote").toString());
			} else {
				binding.textviewRating.setText("n/a");
			}
			if (_data.get((int)_position).containsKey("Title")) {
				if (_data.get((int) _position).get("Title").toString().equals("n/a")) binding.textviewTitle.setText("n/a"); else binding.textviewTitle.setText(_data.get((int) _position).get("Title").toString());
			} else {
				binding.textviewTitle.setText("n/a");
			}
			if (_data.get((int)_position).containsKey("Overview")) {
				if (_data.get((int) _position).get("Overview").toString().equals("n/a")) binding.textviewOverview.setText("n/a"); else binding.textviewOverview.setText(_data.get((int) _position).get("Overview").toString());
			} else {
				binding.textviewOverview.setText("n/a");
			}
			if (_data.get((int) _position).get("Poster").toString().equals("n/a")) {
				binding.imageviewPoster.setImageResource(R.drawable.logo);
			} else {
				if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Poster").toString());
			}
			binding.linearBase.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					binding.linearBase.startAnimation(fade_in);
					try {
						if (resume_Listmap.size() > 0) {
							String currentMovieTitle = _data.get((int) _position).get("Title").toString();
							int foundPosition = -1;
							boolean itemFound = false;
							for (int i = 0; i < resume_Listmap.size(); i++) {
								HashMap<String, Object> item = resume_Listmap.get(i);
								
								if (currentMovieTitle != null && currentMovieTitle.equals(item.get("Title").toString())) {
									itemFound = true;
									foundPosition = i;
									break;
								}
								
							}
							if (!itemFound) {
								intent.setClass(getApplicationContext(), MoviesViewActivity.class);
								Activity_Switch.edit().putString("Resume", "false").commit();
								Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
								startActivity(intent);
								overridePendingTransition(android.
								R.anim.fade_in,
								android.R.anim.fade_out);
								finish();
							}else{
								intent.setClass(getApplicationContext(), MoviesViewActivity.class);
								Activity_Switch.edit().putString("Resume", "true").commit();
								Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(resume_Listmap.get((int)(foundPosition)))).commit();
								startActivity(intent);
								overridePendingTransition(android.
								R.anim.fade_in,
								android.R.anim.fade_out);
								finish();
							}
						} else {
							intent.setClass(getApplicationContext(), MoviesViewActivity.class);
							Activity_Switch.edit().putString("Resume", "false").commit();
							Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
							startActivity(intent);
							overridePendingTransition(android.
							R.anim.fade_in,
							android.R.anim.fade_out);
							finish();
						}
					} catch (Exception e) {
						SketchwareUtil.showMessage(getApplicationContext(), "Please try again!");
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
	
	public class RecyclerviewCommentsAdapter extends RecyclerView.Adapter<RecyclerviewCommentsAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewCommentsAdapter(ArrayList<HashMap<String, Object>> _arr) {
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
					binding.textviewTimeAndDate.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				} else {
					binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
					binding.textviewName.setTextColor(0xFF888888);
					binding.textviewComments.setTextColor(0xFF888888);
					binding.textviewTimeAndDate.setTextColor(0xFFF71B24);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewComments.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTimeAndDate.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				}
			} else {
				int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
				
				if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
					binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
					binding.textviewName.setTextColor(0xFF888888);
					binding.textviewComments.setTextColor(0xFF888888);
					binding.textviewTimeAndDate.setTextColor(0xFFF71B24);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewComments.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTimeAndDate.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				} else {
					binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
					binding.textviewName.setTextColor(0xFF000000);
					binding.textviewComments.setTextColor(0xFF000000);
					binding.textviewTimeAndDate.setTextColor(0xFFF71B24);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewComments.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTimeAndDate.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
				}
			}
			if (_data.get((int)_position).containsKey("Name")) binding.textviewName.setText(_data.get((int) _position).get("Name").toString()); else binding.textviewName.setText("n/a");
			if (_data.get((int)_position).containsKey("Message")) binding.textviewComments.setText(_data.get((int) _position).get("Message").toString()); else binding.textviewComments.setText("n/a");
			if (_data.get((int)_position).containsKey("Date")) binding.textviewTimeAndDate.setText(_data.get((int) _position).get("Date").toString()); else binding.textviewTimeAndDate.setText("n/a");
			if (_data.get((int)_position).containsKey("Key")) {
				if (_data.get((int) _position).get("Key").toString().equals(PushKey)) binding.linearBase.setVisibility(View.VISIBLE); else binding.linearBase.setVisibility(View.GONE);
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
					if (_data.get((int) _position).get("Uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						if (checkAppTheme) {
							final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(MoviesViewActivity.this);
							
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
							binding.textviewMessage.setText("Do you really want to delete this from comment?");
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
									Comments.child(_data.get((int) _position).get("PushKey").toString()).removeValue();
									bottomSheetDialog.dismiss();
								}
							});
							bottomSheetDialog.show();
						} else {
							final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(MoviesViewActivity.this);
							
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
							binding.textviewMessage.setText("Do you really want to delete this from comment?");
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
									Comments.child(_data.get((int) _position).get("PushKey").toString()).removeValue();
									bottomSheetDialog.dismiss();
								}
							});
							bottomSheetDialog.show();
						}
					} else {
						_clickAnimation(binding.linearBase);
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