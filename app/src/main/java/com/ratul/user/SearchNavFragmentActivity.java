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
import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.widget.*;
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
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.jetbrains.kotlin.*;
import org.json.*;
import androidx.core.app.ActivityOptionsCompat;

public class SearchNavFragmentActivity extends Fragment {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private SearchNavFragmentBinding binding;
	private double displayWidth = 0;
	private double n1 = 0;
	private double N = 0;
	private String movies_Data = "";
	private String imageQuality = "";
	private String TextFormat = "";
	private HashMap<String, Object> map = new HashMap<>();
	private boolean click = false;
	private double recommendedNum = 0;
	private double languageNum = 0;
	private double clickSounds = 0;
	
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> series_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> movies_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> search_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap1 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> resume_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> recommendedList = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> languageList = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> language_list = new ArrayList<>();
	
	private Intent intent = new Intent();
	private DatabaseReference Movies = _firebase.getReference("Movies");
	private ChildEventListener _Movies_child_listener;
	private DatabaseReference Series = _firebase.getReference("Series");
	private ChildEventListener _Series_child_listener;
	private SharedPreferences Quality;
	private SharedPreferences Resume_Play;
	private TimerTask t;
	private SharedPreferences Activity_Switch;
	private SharedPreferences AppTheme;
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	
	@Override
	public View onCreateView(LayoutInflater _inflater, ViewGroup _container, Bundle _savedInstanceState) {
		binding = SearchNavFragmentBinding.inflate(_inflater, _container, false);
		initialize(_savedInstanceState, binding.getRoot());
		FirebaseApp.initializeApp(getContext());
		initializeLogic();
		return binding.getRoot();
	}
	
	private void initialize(Bundle _savedInstanceState, View _view) {
		Quality = getContext().getSharedPreferences("Quality", Activity.MODE_PRIVATE);
		Resume_Play = getContext().getSharedPreferences("Resume_Play", Activity.MODE_PRIVATE);
		Activity_Switch = getContext().getSharedPreferences("Activity_Switch", Activity.MODE_PRIVATE);
		AppTheme = getContext().getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		ClickSound = getContext().getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.edittextSearch.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				if (_charSeq.equals("")) {
					binding.textviewNoMovies.setVisibility(View.GONE);
					binding.progressbar1.setVisibility(View.GONE);
					binding.linearResult.setVisibility(View.GONE);
					binding.linear5.setVisibility(View.VISIBLE);
					binding.linearRecommended.setVisibility(View.VISIBLE);
					
				}
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		binding.imageview2.setOnClickListener(_v -> {
			if (click) {
				click = false;
				_TransitionManager(binding.linearBase, 250);
				binding.imageview2.setImageResource(R.drawable.upi);
				binding.linearFilter.setVisibility(View.VISIBLE);
			} else {
				click = true;
				_TransitionManager(binding.linearBase, 250);
				binding.imageview2.setImageResource(R.drawable.down);
				binding.linearFilter.setVisibility(View.GONE);
			}
		});
		
		binding.linearRecommendedFilter.setOnClickListener(_v -> {
			_clickAnimation(binding.linearRecommendedFilter);
			binding.textviewNoMovies.setVisibility(View.GONE);
			binding.progressbar1.setVisibility(View.GONE);
			binding.linearResult.setVisibility(View.GONE);
			binding.linear5.setVisibility(View.VISIBLE);
			binding.linearRecommended.setVisibility(View.VISIBLE);
			recommendedNum = 40;
			binding.textview1.setText("Recommended");
			try {
				recommendedNum = 0;
				recommendedList.clear();
				Collections.shuffle(movies_Listmap);
				
				for (int i = 0; i < movies_Listmap.size(); i++) {
					// Ensure recommendedNum is within bounds
					if (recommendedNum >= movies_Listmap.size()) break;
					
					// Get the movie from the movies_Listmap list
					Map<String, Object> movie = movies_Listmap.get((int) recommendedNum);
					
					// Check if the movie contains the "Vote" key
					if (movie.containsKey("Vote")) {
						String vote = movie.get("Vote").toString();
						
						// Skip if imdbRating is "n/a"
						if (vote.equals("n/a")) {
							recommendedNum++;
							continue;
						}
						
						// Check if the imdbRating is greater than 7
						if (Double.parseDouble(vote) > 7) {
							// Add the movie to the recommendedList list if under 30
							if (recommendedList.size() < 30) {
								recommendedList.add((HashMap<String, Object>) movie);
							} else {
								break;  // Stop when recommendedList has 30 movies
							}
						}
					}
					
					recommendedNum++;
				}
				binding.recyclerview2.setAdapter(new Recyclerview2Adapter(recommendedList));
			} catch (Exception e) {
				SketchwareUtil.showMessage(getContext().getApplicationContext(), "Recommended Error");
			}
			
		});
		
		binding.linearEnglish.setOnClickListener(_v -> {
			_clickAnimation(binding.linearEnglish);
			_SetLanguage("en");
			binding.textview1.setText("English");
			binding.recyclerview2.setAdapter(new Recyclerview2Adapter(languageList));
		});
		
		binding.linearHindi.setOnClickListener(_v -> {
			_clickAnimation(binding.linearHindi);
			_SetLanguage("hi");
			binding.textview1.setText("Hindi");
			binding.recyclerview2.setAdapter(new Recyclerview2Adapter(languageList));
		});
		
		binding.linearMalayalam.setOnClickListener(_v -> {
			_clickAnimation(binding.linearMalayalam);
			_SetLanguage("ml");
			binding.textview1.setText("Malayalam");
			binding.recyclerview2.setAdapter(new Recyclerview2Adapter(languageList));
		});
		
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
	}
	
	private void initializeLogic() {
		_UI();
		_removeScollBar(binding.recyclerview1);
		_removeScollBar(binding.recyclerview2);
		if (Quality.contains("Quality")) {
			if (Quality.getString("Quality", "").equals("https://image.tmdb.org/t/p/original")) imageQuality = Quality.getString("Quality", ""); else imageQuality = Quality.getString("Quality", "");
		} else {
			imageQuality = "https://image.tmdb.org/t/p/w500";
		}
		if (Resume_Play.contains("Resume")) {
			resume_Listmap = new Gson().fromJson(Resume_Play.getString("Resume", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
		} else {
			//DoNothing
		}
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
						try {
							if (series_Listmap.size() > 0) {
								movies_Listmap.addAll(series_Listmap);
								Collections.shuffle(movies_Listmap);
								movies_Data = new Gson().toJson(movies_Listmap);
								binding.edittextSearch.setEnabled(true);
								recommendedNum = 40;
								binding.textview1.setText("Recommended");
								try {
									recommendedNum = 0;
									recommendedList.clear();
									Collections.shuffle(movies_Listmap);
									
									for (int i = 0; i < movies_Listmap.size(); i++) {
										// Ensure recommendedNum is within bounds
										if (recommendedNum >= movies_Listmap.size()) break;
										
										// Get the movie from the movies_Listmap list
										Map<String, Object> movie = movies_Listmap.get((int) recommendedNum);
										
										// Check if the movie contains the "Vote" key
										if (movie.containsKey("Vote")) {
											String vote = movie.get("Vote").toString();
											
											// Skip if imdbRating is "n/a"
											if (vote.equals("n/a")) {
												recommendedNum++;
												continue;
											}
											
											// Check if the imdbRating is greater than 7
											if (Double.parseDouble(vote) > 7) {
												// Add the movie to the recommendedList list if under 30
												if (recommendedList.size() < 30) {
													recommendedList.add((HashMap<String, Object>) movie);
												} else {
													break;  // Stop when recommendedList has 30 movies
												}
											}
										}
										
										recommendedNum++;
									}
									binding.recyclerview2.setAdapter(new Recyclerview2Adapter(recommendedList));
								} catch (Exception e) {
									SketchwareUtil.showMessage(getContext().getApplicationContext(), "Recommended Error");
								}
								
							} else {
								Collections.shuffle(movies_Listmap);
								movies_Data = new Gson().toJson(movies_Listmap);
								binding.edittextSearch.setEnabled(true);
								recommendedNum = 40;
								binding.textview1.setText("Recommended");
								try {
									recommendedNum = 0;
									recommendedList.clear();
									Collections.shuffle(movies_Listmap);
									
									for (int i = 0; i < movies_Listmap.size(); i++) {
										// Ensure recommendedNum is within bounds
										if (recommendedNum >= movies_Listmap.size()) break;
										
										// Get the movie from the movies_Listmap list
										Map<String, Object> movie = movies_Listmap.get((int) recommendedNum);
										
										// Check if the movie contains the "Vote" key
										if (movie.containsKey("Vote")) {
											String vote = movie.get("Vote").toString();
											
											// Skip if imdbRating is "n/a"
											if (vote.equals("n/a")) {
												recommendedNum++;
												continue;
											}
											
											// Check if the imdbRating is greater than 7
											if (Double.parseDouble(vote) > 7) {
												// Add the movie to the recommendedList list if under 30
												if (recommendedList.size() < 30) {
													recommendedList.add((HashMap<String, Object>) movie);
												} else {
													break;  // Stop when recommendedList has 30 movies
												}
											}
										}
										
										recommendedNum++;
									}
									binding.recyclerview2.setAdapter(new Recyclerview2Adapter(recommendedList));
								} catch (Exception e) {
									SketchwareUtil.showMessage(getContext().getApplicationContext(), "Recommended Error");
								}
								
							}
						} catch (Exception e) {
							//Prevent Crash
						}
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			}
			@Override
			public void onCancelled(DatabaseError _databaseError) {
			}
		});
		linear_search.setTransitionName("Search");
		binding.progressbar1.setVisibility(View.GONE);
		binding.textviewNoMovies.setVisibility(View.GONE);
		edittext_search.setOnEditorActionListener(new EditText.OnEditorActionListener() {
			@Override
			public boolean onEditorAction(TextView v, int _actionId, KeyEvent event) { if (_actionId== _actionId){ 
					
					
					_Result(binding.edittextSearch.getText().toString().trim());
					return true;
				}
				return false;
			}
		});
	}
	
	
	@Override
	public void onStart() {
		super.onStart();
		soundNum = new SoundPool((int)(1), AudioManager.STREAM_MUSIC, 0);
		clickSounds = soundNum.load(getContext().getApplicationContext(), R.raw.click, 1);;
	}
	public void _UI() {
		binding.textviewNoMovies.setVisibility(View.GONE);
		binding.progressbar1.setVisibility(View.GONE);
		binding.linearResult.setVisibility(View.GONE);
		binding.linearFilter.setVisibility(View.GONE);
		binding.edittextSearch.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
		binding.textview1.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewNoMovies.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
		binding.textviewRecommended.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewEnglish.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewHindi.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewMalayalam.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
		binding.recyclerview1.setLayoutManager(new LinearLayoutManager(getContext()));
		binding.recyclerview2.setLayoutManager(new LinearLayoutManager(getContext()));
		click = true;
		if (AppTheme.contains("AppTheme")) {
			if (AppTheme.getString("AppTheme", "").equals("True")) {
				binding.linearBase.setBackgroundColor(0xFFFFFFFF);
				binding.linearSearch.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFFEEEEEE, 0xFFEEEEEE));
				binding.linearFilter.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFFEEEEEE, 0xFFEEEEEE));
				binding.linearRecommendedFilter.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearEnglish.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearHindi.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearMalayalam.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.edittextSearch.setTextColor(0xFF000000);
				binding.textviewNoMovies.setTextColor(0xFF000000);
				binding.textview1.setTextColor(0xFF000000);
				binding.textviewRecommended.setTextColor(0xFF000000);
				binding.textviewEnglish.setTextColor(0xFF000000);
				binding.textviewHindi.setTextColor(0xFF000000);
				binding.textviewMalayalam.setTextColor(0xFF000000);
			} else {
				binding.linearBase.setBackgroundColor(0xFF111111);
				binding.linearSearch.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF292929, 0xFF292929));
				binding.linearFilter.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF292929, 0xFF292929));
				binding.linearRecommendedFilter.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearEnglish.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearHindi.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearMalayalam.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.edittextSearch.setTextColor(0xFF888888);
				binding.textviewNoMovies.setTextColor(0xFFFFFFFF);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.textviewRecommended.setTextColor(0xFFFFFFFF);
				binding.textviewEnglish.setTextColor(0xFFFFFFFF);
				binding.textviewHindi.setTextColor(0xFFFFFFFF);
				binding.textviewMalayalam.setTextColor(0xFFFFFFFF);
			}
		} else {
			int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
			
			if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
				binding.linearBase.setBackgroundColor(0xFF111111);
				binding.linearSearch.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF292929, 0xFF292929));
				binding.linearFilter.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFF292929, 0xFF292929));
				binding.linearRecommendedFilter.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearEnglish.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearHindi.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearMalayalam.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.edittextSearch.setTextColor(0xFF888888);
				binding.textviewNoMovies.setTextColor(0xFFFFFFFF);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.textviewRecommended.setTextColor(0xFFFFFFFF);
				binding.textviewEnglish.setTextColor(0xFFFFFFFF);
				binding.textviewHindi.setTextColor(0xFFFFFFFF);
				binding.textviewMalayalam.setTextColor(0xFFFFFFFF);
			} else {
				binding.linearBase.setBackgroundColor(0xFFFFFFFF);
				binding.linearSearch.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFFEEEEEE, 0xFFEEEEEE));
				binding.linearFilter.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)0, 0xFFEEEEEE, 0xFFEEEEEE));
				binding.linearRecommendedFilter.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearEnglish.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearHindi.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.linearMalayalam.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFF71B24, Color.TRANSPARENT));
				binding.edittextSearch.setTextColor(0xFF000000);
				binding.textviewNoMovies.setTextColor(0xFF000000);
				binding.textview1.setTextColor(0xFF000000);
				binding.textviewRecommended.setTextColor(0xFF000000);
				binding.textviewEnglish.setTextColor(0xFF000000);
				binding.textviewHindi.setTextColor(0xFF000000);
				binding.textviewMalayalam.setTextColor(0xFF000000);
			}
		}
	}
	
	
	public void _ImageView_Loading(final ImageView _view, final double _strokewidth, final double _centerradius, final String _url) {
		
		androidx.swiperefreshlayout.widget.CircularProgressDrawable iTicon = new androidx.swiperefreshlayout.widget.CircularProgressDrawable(getContext().getApplicationContext());
		iTicon.setStrokeWidth((int)_strokewidth);
		iTicon.setCenterRadius((int)_centerradius);
		iTicon.setColorSchemeColors(Color.parseColor("#FFF71B24")); // Red color code
		iTicon.start();
		
		Glide.with(getContext().getApplicationContext())
		.load(Uri.parse(_url))
		.placeholder(iTicon)
		.into(_view);
		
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
	
	
	public void _Result(final String _Str) {
		if (_Str.equals("")) {
			SketchwareUtil.hideKeyboard(getContext().getApplicationContext());
		} else {
			try {
				search_Listmap = new Gson().fromJson(movies_Data, new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
				if (_Str.length() > 0) {
					String searchQuery = _Str.toLowerCase(); // Convert the search query to lowercase once
					Iterator<HashMap<String, Object>> iterator = search_Listmap.iterator();
					
					while (iterator.hasNext()) {
						HashMap<String, Object> movie = iterator.next();
						String title = movie.get("Title").toString().toLowerCase(); // Convert title to lowercase for comparison
						
						if (!title.contains(searchQuery)) {
							iterator.remove(); // Remove movie if it doesn't match the search query
						}
					}
				}
				binding.recyclerview1.setAdapter(new Recyclerview1Adapter(search_Listmap));
				binding.textviewNoMovies.setVisibility(View.GONE);
				binding.progressbar1.setVisibility(View.VISIBLE);
				binding.linearResult.setVisibility(View.GONE);
				binding.linear5.setVisibility(View.VISIBLE);
				binding.linearRecommended.setVisibility(View.VISIBLE);
				t = new TimerTask() {
					@Override
					public void run() {
						if (!isAdded()) return;
						requireActivity().runOnUiThread(() -> {
							SketchwareUtil.hideKeyboard(getContext().getApplicationContext());
							if (search_Listmap.size() > 0) {
								binding.textviewNoMovies.setVisibility(View.GONE);
								binding.progressbar1.setVisibility(View.GONE);
								binding.linearResult.setVisibility(View.VISIBLE);
								binding.linear5.setVisibility(View.GONE);
								binding.linearRecommended.setVisibility(View.GONE);
								
							} else {
								binding.textviewNoMovies.setVisibility(View.VISIBLE);
								binding.progressbar1.setVisibility(View.GONE);
								binding.linearResult.setVisibility(View.GONE);
								binding.linear5.setVisibility(View.GONE);
								binding.linearRecommended.setVisibility(View.GONE);
								
							}
						});
					}
				};
				_timer.schedule(t, 1500);
			} catch (Exception e) {
				//Search error
			}
		}
	}
	
	
	public void _TransitionManager(final View _view, final double _duration) {
		LinearLayout viewgroup =(LinearLayout) _view;
		
		android.transition.AutoTransition autoTransition = new android.transition.AutoTransition(); autoTransition.setDuration((long)_duration); android.transition.TransitionManager.beginDelayedTransition(viewgroup, autoTransition);
	}
	
	
	public void _SetLanguage(final String _Language) {
		try {
			languageNum = 0;
			languageList.clear();
			Collections.shuffle(movies_Listmap);
			for(int _repeat14 = 0; _repeat14 < (int)(movies_Listmap.size()); _repeat14++) {
				if (movies_Listmap.get((int)languageNum).containsKey("Language")) {
					if (movies_Listmap.get((int) languageNum).get("Language").toString().equals("n/a")) {
						languageNum++;
					} else {
						if (movies_Listmap.get((int) languageNum).get("Language").toString().contains(_Language)) {
							if (language_list.size() < 40) {
								languageList.add(movies_Listmap.get((int)(languageNum)));
								languageNum++;
							} else {
								break;
							}
						} else {
							languageNum++;
						}
					}
				} else {
					languageNum++;
				}
			}
		} catch (Exception e) {
			SketchwareUtil.showMessage(getContext().getApplicationContext(), "Language Error");
		}
	}
	
	public class Recyclerview1Adapter extends RecyclerView.Adapter<Recyclerview1Adapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Recyclerview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getActivity().getLayoutInflater();
			View _v = _inflater.inflate(R.layout.search, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			SearchBinding binding = SearchBinding.bind(_view);
			
			binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
			binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 0);
			binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
			binding.textview3.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 0);
			binding.linear10.setVisibility(View.GONE);
			if (AppTheme.contains("AppTheme")) {
				if (AppTheme.getString("AppTheme", "").equals("True")) {
					binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linearRating.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textview3.setTextColor(0xFFFFFFFF);
				} else {
					binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linearRating.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textview3.setTextColor(0xFFFFFFFF);
				}
			} else {
				int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
				
				if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
					binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linearRating.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textview3.setTextColor(0xFFFFFFFF);
				} else {
					binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linearRating.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textview3.setTextColor(0xFFFFFFFF);
				}
			}
			if (_data.get((int)_position).containsKey("Title")) {
				if (_data.get((int) _position).get("Title").toString().equals("n/a")) binding.textviewTitle.setText("n/a"); else binding.textviewTitle.setText(_data.get((int) _position).get("Title").toString());
			} else {
				binding.textviewTitle.setText("n/a");
			}
			if (_data.get((int)_position).containsKey("Vote")) {
				if (_data.get((int) _position).get("Vote").toString().equals("n/a")) binding.textviewRating.setText("n/a"); else binding.textviewRating.setText(_data.get((int) _position).get("Vote").toString());
			} else {
				binding.textviewRating.setText("n/a");
			}
			if ((_data.size() - 1) == _position) binding.linear10.setVisibility(View.VISIBLE); else binding.linear10.setVisibility(View.GONE);
			if (_data.get((int)_position).containsKey("Poster")) {
				if (_data.get((int) _position).get("Poster").toString().equals("n/a")) {
					if (_data.get((int)_position).containsKey("Backdrop")) {
						if (_data.get((int) _position).get("Backdrop").toString().equals("n/a")) {
							binding.imageviewPoster.setImageResource(R.drawable.logo);
						} else {
							if (_data.get((int)_position).containsKey("Type")) {
								if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Backdrop").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Backdrop").toString());
							} else {
								_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Backdrop").toString()));
							}
						}
					} else {
						binding.imageviewPoster.setImageResource(R.drawable.logo);
					}
				} else {
					if (_data.get((int)_position).containsKey("Type")) {
						if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Poster").toString());
					} else {
						_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString()));
					}
				}
			} else {
				if (_data.get((int)_position).containsKey("Backdrop")) {
					if (_data.get((int) _position).get("Backdrop").toString().equals("n/a")) {
						binding.imageviewPoster.setImageResource(R.drawable.logo);
					} else {
						if (_data.get((int)_position).containsKey("Type")) {
							if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Backdrop").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Backdrop").toString());
						} else {
							_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Backdrop").toString()));
						}
					}
				} else {
					binding.imageviewPoster.setImageResource(R.drawable.logo);
				}
			}
			binding.linearBase.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					_clickAnimation(binding.linearBase);
					if (_data.get((int)_position).containsKey("Seasons")) {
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
									intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "false").commit();
									Activity_Switch.edit().putString("Series_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
									startActivity(intent);
								}else{
									intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "true").commit();
									Activity_Switch.edit().putString("Series_Map", new Gson().toJson(resume_Listmap.get((int)(foundPosition)))).commit();
									startActivity(intent);
								}
							} else {
								intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
								Activity_Switch.edit().putString("Resume", "false").commit();
								Activity_Switch.edit().putString("Series_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
								startActivity(intent);
							}
						} catch (Exception e) {
							SketchwareUtil.showMessage(getContext().getApplicationContext(), "Please try again!");
						}
					} else {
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
									intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "false").commit();
									Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
									startActivity(intent);
								}else{
									intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "true").commit();
									Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(resume_Listmap.get((int)(foundPosition)))).commit();
									startActivity(intent);
								}
							} else {
								intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
								Activity_Switch.edit().putString("Resume", "false").commit();
								Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
								startActivity(intent);
							}
						} catch (Exception e) {
							SketchwareUtil.showMessage(getContext().getApplicationContext(), "Please try again!");
						}
					}
				}
			});
			binding.linearButton.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					_clickAnimation(binding.linearButton);
					if (_data.get((int)_position).containsKey("Seasons")) {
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
									intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "false").commit();
									Activity_Switch.edit().putString("Series_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
									startActivity(intent);
								}else{
									intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "true").commit();
									Activity_Switch.edit().putString("Series_Map", new Gson().toJson(resume_Listmap.get((int)(foundPosition)))).commit();
									startActivity(intent);
								}
							} else {
								intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
								Activity_Switch.edit().putString("Resume", "false").commit();
								Activity_Switch.edit().putString("Series_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
								startActivity(intent);
							}
						} catch (Exception e) {
							SketchwareUtil.showMessage(getContext().getApplicationContext(), "Please try again!");
						}
					} else {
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
									intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "false").commit();
									Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
									startActivity(intent);
								}else{
									intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "true").commit();
									Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(resume_Listmap.get((int)(foundPosition)))).commit();
									startActivity(intent);
								}
							} else {
								intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
								Activity_Switch.edit().putString("Resume", "false").commit();
								Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
								startActivity(intent);
							}
						} catch (Exception e) {
							SketchwareUtil.showMessage(getContext().getApplicationContext(), "Please try again!");
						}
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
	
	public class Recyclerview2Adapter extends RecyclerView.Adapter<Recyclerview2Adapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Recyclerview2Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getActivity().getLayoutInflater();
			View _v = _inflater.inflate(R.layout.search, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			SearchBinding binding = SearchBinding.bind(_view);
			
			binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
			binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 0);
			binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
			binding.textview3.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 0);
			binding.linear10.setVisibility(View.GONE);
			if (AppTheme.contains("AppTheme")) {
				if (AppTheme.getString("AppTheme", "").equals("True")) {
					binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linearRating.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textview3.setTextColor(0xFFFFFFFF);
				} else {
					binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linearRating.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textview3.setTextColor(0xFFFFFFFF);
				}
			} else {
				int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
				
				if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
					binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linearRating.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textview3.setTextColor(0xFFFFFFFF);
				} else {
					binding.linearButton.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.linearRating.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textview3.setTextColor(0xFFFFFFFF);
				}
			}
			if (_data.get((int)_position).containsKey("Title")) {
				if (_data.get((int) _position).get("Title").toString().equals("n/a")) binding.textviewTitle.setText("n/a"); else binding.textviewTitle.setText(_data.get((int) _position).get("Title").toString());
			} else {
				binding.textviewTitle.setText("n/a");
			}
			if (_data.get((int)_position).containsKey("Vote")) {
				if (_data.get((int) _position).get("Vote").toString().equals("n/a")) binding.textviewRating.setText("n/a"); else binding.textviewRating.setText(_data.get((int) _position).get("Vote").toString());
			} else {
				binding.textviewRating.setText("n/a");
			}
			if ((_data.size() - 1) == _position) binding.linear10.setVisibility(View.VISIBLE); else binding.linear10.setVisibility(View.GONE);
			if (_data.get((int)_position).containsKey("Poster")) {
				if (_data.get((int) _position).get("Poster").toString().equals("n/a")) {
					if (_data.get((int)_position).containsKey("Backdrop")) {
						if (_data.get((int) _position).get("Backdrop").toString().equals("n/a")) {
							binding.imageviewPoster.setImageResource(R.drawable.logo);
						} else {
							if (_data.get((int)_position).containsKey("Type")) {
								if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Backdrop").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Backdrop").toString());
							} else {
								_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Backdrop").toString()));
							}
						}
					} else {
						binding.imageviewPoster.setImageResource(R.drawable.logo);
					}
				} else {
					if (_data.get((int)_position).containsKey("Type")) {
						if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Poster").toString());
					} else {
						_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString()));
					}
				}
			} else {
				if (_data.get((int)_position).containsKey("Backdrop")) {
					if (_data.get((int) _position).get("Backdrop").toString().equals("n/a")) {
						binding.imageviewPoster.setImageResource(R.drawable.logo);
					} else {
						if (_data.get((int)_position).containsKey("Type")) {
							if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Backdrop").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Backdrop").toString());
						} else {
							_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Backdrop").toString()));
						}
					}
				} else {
					binding.imageviewPoster.setImageResource(R.drawable.logo);
				}
			}
			binding.linearBase.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					_clickAnimation(binding.linearBase);
					if (_data.get((int)_position).containsKey("Seasons")) {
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
									intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "false").commit();
									Activity_Switch.edit().putString("Series_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
									startActivity(intent);
								}else{
									intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "true").commit();
									Activity_Switch.edit().putString("Series_Map", new Gson().toJson(resume_Listmap.get((int)(foundPosition)))).commit();
									startActivity(intent);
								}
							} else {
								intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
								Activity_Switch.edit().putString("Resume", "false").commit();
								Activity_Switch.edit().putString("Series_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
								startActivity(intent);
							}
						} catch (Exception e) {
							SketchwareUtil.showMessage(getContext().getApplicationContext(), "Please try again!");
						}
					} else {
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
									intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "false").commit();
									Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
									startActivity(intent);
								}else{
									intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "true").commit();
									Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(resume_Listmap.get((int)(foundPosition)))).commit();
									startActivity(intent);
								}
							} else {
								intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
								Activity_Switch.edit().putString("Resume", "false").commit();
								Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
								startActivity(intent);
							}
						} catch (Exception e) {
							SketchwareUtil.showMessage(getContext().getApplicationContext(), "Please try again!");
						}
					}
				}
			});
			binding.linearButton.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					_clickAnimation(binding.linearButton);
					if (_data.get((int)_position).containsKey("Seasons")) {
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
									intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "false").commit();
									Activity_Switch.edit().putString("Series_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
									startActivity(intent);
								}else{
									intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "true").commit();
									Activity_Switch.edit().putString("Series_Map", new Gson().toJson(resume_Listmap.get((int)(foundPosition)))).commit();
									startActivity(intent);
								}
							} else {
								intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
								Activity_Switch.edit().putString("Resume", "false").commit();
								Activity_Switch.edit().putString("Series_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
								startActivity(intent);
							}
						} catch (Exception e) {
							SketchwareUtil.showMessage(getContext().getApplicationContext(), "Please try again!");
						}
					} else {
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
									intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "false").commit();
									Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
									startActivity(intent);
								}else{
									intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
									Activity_Switch.edit().putString("Resume", "true").commit();
									Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(resume_Listmap.get((int)(foundPosition)))).commit();
									startActivity(intent);
								}
							} else {
								intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
								Activity_Switch.edit().putString("Resume", "false").commit();
								Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
								startActivity(intent);
							}
						} catch (Exception e) {
							SketchwareUtil.showMessage(getContext().getApplicationContext(), "Please try again!");
						}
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