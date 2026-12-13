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
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.pierfrancescosoffritti.androidyoutubeplayer.*;
import com.ratul.user.databinding.*;
import java.io.*;
import java.text.*;
import java.text.DecimalFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.jetbrains.kotlin.*;
import org.json.*;
//DownloadManager
import android.app.DownloadManager;
//Snackbar
import com.google.android.material.snackbar.Snackbar;

public class EpisodesViewActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private ViewGroup rootView;
	private boolean enableSwipe = false;
	private boolean lockSwipe = false;
	private float downX;
	private float downY;
	private float MIN_DISTANCE;
	private EpisodesViewBinding binding;
	private String imageQuality = "";
	private boolean editName = false;
	private double selectedSeason = 0;
	private double selectedPosition = 0;
	private double current_Num_Season = 0;
	private double current_Num_Episodes = 0;
	private double new_Num_Seasons = 0;
	private double new_Num_Episodes = 0;
	private double current_Season = 0;
	private double deleteNum = 0;
	private double numLink = 0;
	private double episode_Count_Num = 0;
	private double countEpisode = 0;
	private double previousEpisods = 0;
	private double count = 0;
	private String fontName = "";
	private String typeace = "";
	private String SeasonsData = "";
	private String EpisodesData = "";
	private String PushKey = "";
	private String tmdbID = "";
	private String Api_key = "";
	private String seriesID = "";
	private boolean resumeEpisode = false;
	private HashMap<String, Object> series_Map = new HashMap<>();
	private String Title = "";
	private String Year = "";
	private double resumeSeason = 0;
	private double selected_Episode = 0;
	private double resumeSeasonNum = 0;
	private double resumeEpisodeNum = 0;
	private Snackbar snackbar1;
	private HashMap<String, Object> map = new HashMap<>();
	private double Views = 0;
	private double clickSounds = 0;
	
	private ArrayList<HashMap<String, Object>> test_map = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> seasons_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> episodes_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> allEpisodesArray = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> link_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> episode_Count = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> episodes_Update = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> resume_Listmap = new ArrayList<>();
	
	private Intent intent = new Intent();
	private SharedPreferences AppTheme;
	private SharedPreferences Episodes_View;
	private SharedPreferences Quality;
	private SharedPreferences Activity_Switch;
	private SharedPreferences Player_Switch;
	private SharedPreferences Resume_Play;
	private TimerTask timer;
	private DatabaseReference Series = _firebase.getReference("Series");
	private ChildEventListener _Series_child_listener;
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = EpisodesViewBinding.inflate(getLayoutInflater());
		setContentView(binding.getRoot());
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		AppTheme = getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		Episodes_View = getSharedPreferences("Episodes_View", Activity.MODE_PRIVATE);
		Quality = getSharedPreferences("Quality", Activity.MODE_PRIVATE);
		Activity_Switch = getSharedPreferences("Activity_Switch", Activity.MODE_PRIVATE);
		Player_Switch = getSharedPreferences("Player_Switch", Activity.MODE_PRIVATE);
		Resume_Play = getSharedPreferences("Resume_Play", Activity.MODE_PRIVATE);
		ClickSound = getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.imageviewBack.setOnClickListener(_v -> {
			_clickAnimation(binding.imageviewBack);
			finish();
		});
		
		_Series_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(seriesID)) {
					if (_childValue.containsKey("Views")) Views = Double.parseDouble(_childValue.get("Views").toString()); else Views = 0;
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(seriesID)) {
					if (_childValue.containsKey("Views")) Views = Double.parseDouble(_childValue.get("Views").toString()); else Views = 0;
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
		Series.addChildEventListener(_Series_child_listener);
	}
	
	private void initializeLogic() {
		_UI();
		_removeScollBar(binding.vscroll1);
		_removeScollBar(binding.recyclerviewEpisodes);
		if (Quality.contains("Quality")) {
			if (Quality.getString("Quality", "").equals("https://image.tmdb.org/t/p/original")) imageQuality = Quality.getString("Quality", ""); else imageQuality = Quality.getString("Quality", "");
		} else {
			imageQuality = "https://image.tmdb.org/t/p/w500";
		}
		_ImageView_Loading(binding.imageviewBackdrop, 15, 80, imageQuality.concat(Episodes_View.getString("Poster_Path", "")));
		Title = Episodes_View.getString("Title", "");
		Year = Episodes_View.getString("Year", "");
		tmdbID = Episodes_View.getString("TmdbID", "");
		seriesID = Episodes_View.getString("SeriesID", "");
		binding.textviewSeasonTitle.setText("Season ".concat(Episodes_View.getString("Season_Number", "")));
		binding.textviewSeasons.setText(new DecimalFormat("00").format(Double.parseDouble(Episodes_View.getString("Season_Number", ""))));
		binding.textviewEpisodes.setText(new DecimalFormat("00").format(Double.parseDouble(Episodes_View.getString("Episode_Count", ""))));
		EpisodesData = Episodes_View.getString("Episode_Data", "");
		series_Map = new Gson().fromJson(Episodes_View.getString("Series_Map", ""), new TypeToken<HashMap<String, Object>>(){}.getType());
		episodes_Listmap = new Gson().fromJson(EpisodesData, new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
		if (Activity_Switch.getString("Resume", "").equals("true")) {
			Activity_Switch.edit().remove("Resume").commit();
			resumeEpisode = true;
			if (series_Map.containsKey("selectedSeason")) resumeSeasonNum = Double.parseDouble(series_Map.get("selectedSeason").toString()); else resumeSeasonNum = 0;
			if (series_Map.containsKey("selectedEpisode")) resumeEpisodeNum = Double.parseDouble(series_Map.get("selectedEpisode").toString()); else resumeEpisodeNum = 0;
			selectedSeason = Double.parseDouble(Episodes_View.getString("Season_Number", ""));
			selected_Episode = Double.parseDouble(Episodes_View.getString("Episode_Count", ""));
			// Get the length of the episodes list
			int length = episodes_Listmap.size();
			
			// Cast selected_Season to an integer for comparison
			int targetSeasonNumber = (int) selectedSeason;
			
			// Use an iterator to safely remove items from the list
			Iterator<HashMap<String, Object>> iterator = episodes_Listmap.iterator();
			
			while (iterator.hasNext()) {
				HashMap<String, Object> episode = iterator.next();
				
				// Get the episode's season number as a double and convert it to an integer
				int episodeSeasonNumber = (int) Double.parseDouble(episode.get("season_number").toString());
				
				// Remove episodes that don't match the target season number
				if (episodeSeasonNumber != targetSeasonNumber) {
					iterator.remove();
				}
			}
			if (selectedSeason == 1) {
				previousEpisods = 0;
			} else {
				previousEpisods = 0;
				count = 0;
				
				for (int i = 0; i < seasons_Listmap.size(); i++) {
					int seasonNumber = Integer.parseInt(seasons_Listmap.get(i).get("season_number").toString());
					
					if (seasonNumber < selectedSeason) {
						previousEpisods += Integer.parseInt(seasons_Listmap.get(i).get("episode_count").toString());
					}
					
					// No need to check further once we reach or exceed the selected season
					if (seasonNumber >= selectedSeason) {
						break;
					}
				}
			}
			binding.recyclerviewEpisodes.setAdapter(new RecyclerviewEpisodesAdapter(episodes_Listmap));
		} else {
			selectedSeason = Double.parseDouble(Episodes_View.getString("Season_Number", ""));
			selected_Episode = Double.parseDouble(Episodes_View.getString("Episode_Count", ""));
			// Get the length of the episodes list
			int length = episodes_Listmap.size();
			
			// Cast selected_Season to an integer for comparison
			int targetSeasonNumber = (int) selectedSeason;
			
			// Use an iterator to safely remove items from the list
			Iterator<HashMap<String, Object>> iterator = episodes_Listmap.iterator();
			
			while (iterator.hasNext()) {
				HashMap<String, Object> episode = iterator.next();
				
				// Get the episode's season number as a double and convert it to an integer
				int episodeSeasonNumber = (int) Double.parseDouble(episode.get("season_number").toString());
				
				// Remove episodes that don't match the target season number
				if (episodeSeasonNumber != targetSeasonNumber) {
					iterator.remove();
				}
			}
			if (selectedSeason == 1) {
				previousEpisods = 0;
			} else {
				previousEpisods = 0;
				count = 0;
				
				for (int i = 0; i < seasons_Listmap.size(); i++) {
					int seasonNumber = Integer.parseInt(seasons_Listmap.get(i).get("season_number").toString());
					
					if (seasonNumber < selectedSeason) {
						previousEpisods += Integer.parseInt(seasons_Listmap.get(i).get("episode_count").toString());
					}
					
					// No need to check further once we reach or exceed the selected season
					if (seasonNumber >= selectedSeason) {
						break;
					}
				}
			}
			binding.recyclerviewEpisodes.setAdapter(new RecyclerviewEpisodesAdapter(episodes_Listmap));
		}
		if (Resume_Play.contains("Resume")) {
			resume_Listmap = new Gson().fromJson(Resume_Play.getString("Resume", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
		} else {
			//Do Nothing
		}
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
		finish();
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
				binding.linearShadow.setBackgroundResource(R.drawable.shadow_white);
				binding.imageviewSeasons.setImageResource(R.drawable.seriesb);
				binding.imageviewEpisodes.setImageResource(R.drawable.episodesb);
				binding.textviewSeasonTitle.setTextColor(0xFF000000);
				binding.textviewSeasons.setTextColor(0xFF000000);
				binding.textviewEpisodes.setTextColor(0xFF000000);
				binding.textviewSeasonTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewSeasons.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewEpisodes.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearSeasons.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearEpisodes.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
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
				binding.linearShadow.setBackgroundResource(R.drawable.shadow_black);
				binding.imageviewSeasons.setImageResource(R.drawable.series);
				binding.imageviewEpisodes.setImageResource(R.drawable.episode);
				binding.textviewSeasonTitle.setTextColor(0xFFFFFFFF);
				binding.textviewSeasons.setTextColor(0xFFFFFFFF);
				binding.textviewEpisodes.setTextColor(0xFFFFFFFF);
				binding.textviewSeasonTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewSeasons.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewEpisodes.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearSeasons.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearEpisodes.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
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
				binding.linearShadow.setBackgroundResource(R.drawable.shadow_black);
				binding.imageviewSeasons.setImageResource(R.drawable.series);
				binding.imageviewEpisodes.setImageResource(R.drawable.episode);
				binding.textviewSeasonTitle.setTextColor(0xFFFFFFFF);
				binding.textviewSeasons.setTextColor(0xFFFFFFFF);
				binding.textviewEpisodes.setTextColor(0xFFFFFFFF);
				binding.textviewSeasonTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewSeasons.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewEpisodes.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearSeasons.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearEpisodes.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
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
				binding.linearShadow.setBackgroundResource(R.drawable.shadow_white);
				binding.imageviewSeasons.setImageResource(R.drawable.seriesb);
				binding.imageviewEpisodes.setImageResource(R.drawable.episodesb);
				binding.textviewSeasonTitle.setTextColor(0xFF000000);
				binding.textviewSeasons.setTextColor(0xFF000000);
				binding.textviewEpisodes.setTextColor(0xFF000000);
				binding.textviewSeasonTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewSeasons.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewEpisodes.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearSeasons.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearEpisodes.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
			}
		}
		binding.recyclerviewEpisodes.setLayoutManager(new LinearLayoutManager(this));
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
	
	
	public void _startDownload() {
	}
	private void downloadFile(String Link, String fileName, String fileSize) {
		DownloadManager downloadManager = (DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE);
		Uri uri = Uri.parse(Link);
		String customDirectory = "MoviesMV";
		DownloadManager.Request request = new DownloadManager.Request(uri)
		.setTitle("Downloading " + fileName)
		.setDescription("Total Movie Size" + fileSize)
		.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
		.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, customDirectory + "/" + fileName)
		.setAllowedOverMetered(true)
		.setAllowedOverRoaming(false);
		SketchwareUtil.showMessage(getApplicationContext(), "Download Starting...");
		
		downloadManager.enqueue(request);
		
	}
	
	{
	}
	
	public class RecyclerviewEpisodesAdapter extends RecyclerView.Adapter<RecyclerviewEpisodesAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewEpisodesAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getLayoutInflater();
			View _v = _inflater.inflate(R.layout.episodes, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			EpisodesBinding binding = EpisodesBinding.bind(_view);
			
			if (AppTheme.contains("AppTheme")) {
				if (AppTheme.getString("AppTheme", "").equals("True")) {
					binding.linearBase.setBackgroundColor(Color.TRANSPARENT);
					binding.linearShadow.setBackgroundResource(R.drawable.simar_shadow_white);
					binding.textviewName.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewTime.setTextColor(0xFFF71B24);
					binding.textviewYear.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewEpi.setTextColor(0xFF000000);
					binding.imageviewPlay.setImageResource(R.drawable.play_banner);
					binding.imageviewDownload.setImageResource(R.drawable.downb);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTime.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewYear.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewEpi.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.linearButtonPlay.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linearDownload.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFF000000, Color.TRANSPARENT));
				} else {
					binding.linearBase.setBackgroundColor(Color.TRANSPARENT);
					binding.linearShadow.setBackgroundResource(R.drawable.simar_shadow_black);
					binding.textviewName.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewTime.setTextColor(0xFFF71B24);
					binding.textviewYear.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewEpi.setTextColor(0xFFFFFFFF);
					binding.imageviewPlay.setImageResource(R.drawable.play_banner);
					binding.imageviewDownload.setImageResource(R.drawable.downloadl);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTime.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewYear.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewEpi.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.linearButtonPlay.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linearDownload.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFFFFFFF, Color.TRANSPARENT));
				}
			} else {
				int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
				
				if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
					binding.linearBase.setBackgroundColor(Color.TRANSPARENT);
					binding.linearShadow.setBackgroundResource(R.drawable.simar_shadow_black);
					binding.textviewName.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewTime.setTextColor(0xFFF71B24);
					binding.textviewYear.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewEpi.setTextColor(0xFFFFFFFF);
					binding.imageviewPlay.setImageResource(R.drawable.play_banner);
					binding.imageviewDownload.setImageResource(R.drawable.downloadl);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTime.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewYear.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewEpi.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.linearButtonPlay.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linearDownload.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFFFFFFF, Color.TRANSPARENT));
				} else {
					binding.linearBase.setBackgroundColor(Color.TRANSPARENT);
					binding.linearShadow.setBackgroundResource(R.drawable.simar_shadow_white);
					binding.textviewName.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewTime.setTextColor(0xFFF71B24);
					binding.textviewYear.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewEpi.setTextColor(0xFF000000);
					binding.imageviewPlay.setImageResource(R.drawable.play_banner);
					binding.imageviewDownload.setImageResource(R.drawable.downb);
					binding.textviewName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewTime.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewYear.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewEpi.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
					binding.linearButtonPlay.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linearDownload.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFF000000, Color.TRANSPARENT));
				}
			}
			if (_data.get((int)_position).containsKey("name")) binding.textviewName.setText(_data.get((int) _position).get("name").toString()); else binding.textviewName.setText("n/a");
			if (_data.get((int)_position).containsKey("overview")) binding.textviewOverview.setText(_data.get((int) _position).get("overview").toString()); else binding.textviewOverview.setText("n/a");
			if (_data.get((int)_position).containsKey("runtime")) binding.textviewTime.setText(_data.get((int) _position).get("runtime").toString().concat(" Min")); else binding.textviewTime.setText("n/a");
			if (_data.get((int)_position).containsKey("air_date")) binding.textviewYear.setText(_data.get((int) _position).get("air_date").toString()); else binding.textviewYear.setText("n/a");
			if (_data.get((int)_position).containsKey("vote_average")) binding.textviewRating.setText(_data.get((int) _position).get("vote_average").toString()); else binding.textviewRating.setText("n/a");
			if (_data.get((int)_position).containsKey("episode_number")) binding.textviewEpi.setText(new DecimalFormat("00").format(Double.parseDouble(_data.get((int) _position).get("episode_number").toString()))); else binding.textviewEpi.setText("n/a");
			if (_data.get((int)_position).containsKey("still_path")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("still_path").toString())); else binding.imageviewPoster.setImageResource(R.drawable.logo);
			if (resumeEpisode) {
				if (String.valueOf((long)(Double.parseDouble(_data.get((int) _position).get("season_number").toString()))).equals(String.valueOf((long)(resumeSeasonNum))) && String.valueOf((long)(Double.parseDouble(_data.get((int) _position).get("episode_number").toString()))).equals(String.valueOf((long)(resumeEpisodeNum)))) {
					if (series_Map.containsKey("Duration")) {
						binding.seekbarProgress.setMax((int)Double.parseDouble(series_Map.get("Duration").toString()));
						if (series_Map.containsKey("CurrentPosition")) binding.seekbarProgress.setProgress((int) Double.parseDouble(series_Map.get("CurrentPosition").toString()));
					} else {
						binding.seekbarProgress.setMax((int)100);
						binding.seekbarProgress.setProgress(40);
					}
					binding.seekbarProgress.setVisibility(View.VISIBLE);
				} else {
					binding.seekbarProgress.setVisibility(View.INVISIBLE);
				}
			} else {
				binding.seekbarProgress.setVisibility(View.INVISIBLE);
			}
			binding.seekbarProgress.setEnabled(false);
			binding.linearButtonPlay.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					binding.linearButtonPlay.startAnimation(fade_in);
					if (_data.get((int)_position).containsKey("link")) {
						//Moveing to player
						intent.setClass(getApplicationContext(), PlayerActivity.class);
						intent.putExtra("Type", "Series");
						intent.putExtra("Name", Title);
						intent.putExtra("Year", Year);
						intent.putExtra("tmdbID", tmdbID);
						intent.putExtra("Seasons", String.valueOf((long)(selectedSeason)));
						intent.putExtra("Episodes", _data.get((int) _position).get("episode_number").toString());
						intent.putExtra("Link", _data.get((int) _position).get("link").toString());
						Player_Switch.edit().putString("Episodes", new Gson().toJson(episodes_Listmap)).commit();
						startActivity(intent);
						series_Map = new HashMap<>();
						series_Map.put("Views", String.valueOf((long)(Views + 1)));
						Series.child(seriesID).updateChildren(series_Map);
						series_Map.clear();
					} else {
						// Initialize and show custom Snackbar for canceling
						snackbar1 = Snackbar.make(binding.linearBase, "No link available!", Snackbar.LENGTH_SHORT);
						snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
						snackbar1.show();
						
					}
				}
			});
			binding.linearDownload.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					binding.linearDownload.startAnimation(fade_in);
					if (_data.get((int)_position).containsKey("link")) {
						Activity_Switch.edit().putString("Download", _data.get((int) _position).get("link").toString()).commit();
						Activity_Switch.edit().putString("Poster", imageQuality.concat(_data.get((int) _position).get("still_path").toString())).commit();
						finish();
					} else {
						// Initialize and show custom Snackbar for canceling
						snackbar1 = Snackbar.make(binding.linearBase, "No link available!", Snackbar.LENGTH_SHORT);
						snackbar1.getView().setBackgroundColor(0xFFDC3545); // Set background color
						snackbar1.show();
						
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