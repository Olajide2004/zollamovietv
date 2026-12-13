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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener;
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
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.net.URLDecoder;
import androidx.documentfile.provider.DocumentFile;
import androidx.core.app.ActivityOptionsCompat;
//MaterialButton
import com.google.android.material.button.MaterialButton;;

public class HomeNavFragmentActivity extends Fragment {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private HomeNavFragmentBinding binding;
	private boolean ui = false;
	private HashMap<String, Object> Banner_Map = new HashMap<>();
	private double latest_post_num = 0;
	private String imageQuality = "";
	private double N = 0;
	private String TextFormat = "";
	private double genreNum = 0;
	private double toprated_Num = 0;
	private double newreleasesNum = 0;
	private double newlyNum = 0;
	private double becausewatchedNum = 0;
	private String lastwatched_Genres = "";
	private String userId = "";
	private HashMap<String, Object> map = new HashMap<>();
	private boolean checkAppTheme = false;
	private boolean favorites_Check = false;
	private boolean recentlyplayed_Check = false;
	private double similarNum = 0;
	private double favoritesNum = 0;
	private double favorites_Position = 0;
	private double recentlyplayedNum = 0;
	private double recentlyplayed_Position = 0;
	private double viewsCount = 0;
	private double n = 0;
	private String Similar_Genres = "";
	private String Trailer = "";
	private String Link = "";
	private String castJson = "";
	private String fileName = "";
	private String fileSize = "";
	private String posterLink = "";
	private String PushKey = "";
	private HashMap<String, Object> movies_Map = new HashMap<>();
	private double clickSounds = 0;
	
	private ArrayList<HashMap<String, Object>> movies_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> recentlyplayed_Map = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> resume_Listmap = new ArrayList<>();
	private ArrayList<String> listString = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> genres_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> selectedgenres_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> toprated_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> newreleases_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> movies_Listmap_New = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> newly_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> becausewatched_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> users_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> series_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> list_cast = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> cast_Map = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> similar_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> favorites_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> recentlyplayed_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> comments_Map = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> Favorite_map = new ArrayList<>();
	
	private DatabaseReference Movies = _firebase.getReference("Movies");
	private ChildEventListener _Movies_child_listener;
	private SharedPreferences Lastwatched_Genres;
	private DatabaseReference Series = _firebase.getReference("Series");
	private ChildEventListener _Series_child_listener;
	private Intent intent = new Intent();
	private SharedPreferences RecentlyPlayed;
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
	private SharedPreferences Quality;
	private SharedPreferences Resume_Play;
	private TimerTask timer;
	private AlertDialog.Builder d;
	private SharedPreferences AppTheme;
	private SharedPreferences Favorites;
	private SharedPreferences Activity_Switch;
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	
	@Override
	public View onCreateView(LayoutInflater _inflater, ViewGroup _container, Bundle _savedInstanceState) {
		binding = HomeNavFragmentBinding.inflate(_inflater, _container, false);
		initialize(_savedInstanceState, binding.getRoot());
		FirebaseApp.initializeApp(getContext());
		initializeLogic();
		return binding.getRoot();
	}
	
	private void initialize(Bundle _savedInstanceState, View _view) {
		Lastwatched_Genres = getContext().getSharedPreferences("Lastwatched_Genres", Activity.MODE_PRIVATE);
		RecentlyPlayed = getContext().getSharedPreferences("RecentlyPlayed", Activity.MODE_PRIVATE);
		Auth = FirebaseAuth.getInstance();
		Quality = getContext().getSharedPreferences("Quality", Activity.MODE_PRIVATE);
		Resume_Play = getContext().getSharedPreferences("Resume_Play", Activity.MODE_PRIVATE);
		d = new AlertDialog.Builder(getActivity());
		AppTheme = getContext().getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		Favorites = getContext().getSharedPreferences("Favorites", Activity.MODE_PRIVATE);
		Activity_Switch = getContext().getSharedPreferences("Activity_Switch", Activity.MODE_PRIVATE);
		ClickSound = getContext().getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.linearNotification.setOnClickListener(_v -> _clickAnimation(binding.linearNotification));
		
		binding.linearPlay.setOnClickListener(_v -> {
			_clickAnimation(binding.linearPlay);
			if (Banner_Map.containsKey("Seasons")) {
				try {
					if (resume_Listmap.size() > 0) {
						String currentMovieTitle = Banner_Map.get("Title").toString();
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
							Activity_Switch.edit().putString("Series_Map", new Gson().toJson(Banner_Map)).commit();
							startActivity(intent);
						}else{
							intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
							Activity_Switch.edit().putString("Resume", "true").commit();
							Activity_Switch.edit().putString("Series_Map", new Gson().toJson(Banner_Map)).commit();
							startActivity(intent);
						}
					} else {
						intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
						Activity_Switch.edit().putString("Resume", "false").commit();
						Activity_Switch.edit().putString("Series_Map", new Gson().toJson(Banner_Map)).commit();
						startActivity(intent);
					}
				} catch (Exception e) {
					SketchwareUtil.showMessage(getContext().getApplicationContext(), "Please try again!");
				}
			} else {
				try {
					if (resume_Listmap.size() > 0) {
						String currentMovieTitle = Banner_Map.get("Title").toString();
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
							Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(Banner_Map)).commit();
							startActivity(intent);
						}else{
							intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
							Activity_Switch.edit().putString("Resume", "true").commit();
							Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(Banner_Map)).commit();
							startActivity(intent);
						}
					} else {
						intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
						Activity_Switch.edit().putString("Resume", "false").commit();
						Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(Banner_Map)).commit();
						startActivity(intent);
					}
				} catch (Exception e) {
					SketchwareUtil.showMessage(getContext().getApplicationContext(), "Please try again!");
				}
			}
		});
		
		binding.linearMyList.setOnClickListener(_v -> {
			_clickAnimation(binding.linearMyList);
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
		
		_Users_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				Users.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						users_Listmap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								users_Listmap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							if (_childValue.containsKey("Username")) binding.textviewName.setText(_childValue.get("Username").toString()); else binding.textviewName.setText("n/a");
							if (_childValue.containsKey("Notification_count")) _Number_TextFormat(binding.textviewNotificationCount, Double.parseDouble(_childValue.get("Notification_count").toString())); else binding.textviewNotificationCount.setText("0");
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
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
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
		_UI();
		_Genres_List(genres_Listmap);
		_removeScollBar(binding.vscrollMain);
		swiperefreshlayout1.setColorSchemeColors(Color.parseColor("#FFF71B24")); // Red color using hex code
		binding.swiperefreshlayout1.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
			@Override
			public void onRefresh() {
				_Banner_List();
				_TransitionManager(binding.linearBase, 300);
				binding.swiperefreshlayout1.setRefreshing(false);
			}
		});
		if (Quality.contains("Quality")) {
			if (Quality.getString("Quality", "").equals("https://image.tmdb.org/t/p/original")) imageQuality = Quality.getString("Quality", ""); else imageQuality = Quality.getString("Quality", "");
		} else {
			imageQuality = "https://image.tmdb.org/t/p/w500";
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
				movies_Listmap_New = new Gson().fromJson(new Gson().toJson(movies_Listmap), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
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
						if (series_Listmap.size() > 0) {
							movies_Listmap.addAll(series_Listmap);
							Collections.reverse(series_Listmap);
							binding.recyclerviewTvshows.setAdapter(new RecyclerviewTvshowsAdapter(series_Listmap));
							binding.linearTvshow.setVisibility(View.VISIBLE);
							Collections.shuffle(movies_Listmap);
							_Banner_List();
							try {
								genreNum = 0;
								selectedgenres_Listmap.clear();
								Collections.shuffle(movies_Listmap);
								
								for (int i = 0; i < movies_Listmap.size(); i++) {
									// Ensure genre_num is within bounds
									if (genreNum >= movies_Listmap.size()) break;
									
									// Cast genreNum to int and get the movie
									Map<String, Object> movie = movies_Listmap.get((int) genreNum);
									
									// Check if the movie contains the "Genre" key
									if (movie.containsKey("Genres")) {
										String genre = movie.get("Genres").toString();
										
										// Skip if genre is "n/a"
										if (genre.equals("n/a")) {
											genreNum++;
											continue;
										}
										
										// Check if genre matches the provided _genre
										if (genre.contains("Action")) {
											// Add the movie to the Genre_List if under 40
											if (selectedgenres_Listmap.size() < 40) {
												// Cast movie to HashMap<String, Object> and add
												selectedgenres_Listmap.add((HashMap<String, Object>) movie);
											} else {
												break;  // Stop when Genre_List has 40 movies
											}
										}
									}
									
									genreNum++;
								}
								binding.textviewGenresSelection.setText("Action");
								binding.recyclerviewGenreSelection.setAdapter(new RecyclerviewGenreSelectionAdapter(selectedgenres_Listmap));
								binding.linearGenreSelection.setVisibility(View.VISIBLE);
								_RecentlyPlayedSetup();
								_TransitionManager(binding.linearBackground, 500);
							} catch (Exception e) {
								SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting Genres");
							}
							try {
								toprated_Num = 0;
								toprated_Listmap.clear();
								Collections.shuffle(movies_Listmap);
								
								for (int i = 0; i < movies_Listmap.size(); i++) {
									// Ensure toprated_Num is within bounds
									if (toprated_Num >= movies_Listmap.size()) break;
									
									// Get the movie from the movies_Listmap list
									Map<String, Object> movie = movies_Listmap.get((int) toprated_Num);
									
									// Check if the movie contains the "Vote" key
									if (movie.containsKey("Vote")) {
										String vote = movie.get("Vote").toString();
										
										// Skip if imdbRating is "n/a"
										if (vote.equals("n/a")) {
											toprated_Num++;
											continue;
										}
										
										// Check if the imdbRating is greater than 7
										if (Double.parseDouble(vote) > 7) {
											// Add the movie to the toprated_Listmap list if under 30
											if (toprated_Listmap.size() < 30) {
												toprated_Listmap.add((HashMap<String, Object>) movie);
											} else {
												break;  // Stop when toprated_Listmap has 30 movies
											}
										}
									}
									
									toprated_Num++;
								}
								binding.recyclerviewToprated.setAdapter(new RecyclerviewTopratedAdapter(toprated_Listmap));
								binding.linearToprated.setVisibility(View.VISIBLE);
								_TransitionManager(binding.linearBackground, 500);
							} catch (Exception e) {
								SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting Toprated");
							}
							
							try {
								newreleasesNum = 0;
								newreleases_Listmap.clear();
								Collections.shuffle(movies_Listmap);
								
								for (int i = 0; i < movies_Listmap.size(); i++) {
									// Ensure newreleasesNum is within bounds
									if (newreleasesNum >= movies_Listmap.size()) break;
									
									// Get the movie from the movies_Listmap list
									Map<String, Object> movie = movies_Listmap.get((int) newreleasesNum);
									
									// Check if the movie contains the "Year" key
									if (movie.containsKey("Year")) {
										String year = movie.get("Year").toString();
										
										// Skip if the year is "n/a"
										if (year.equals("n/a")) {
											newreleasesNum++;
											continue;
										}
										
										// Check if the year is greater than 2023
										if (Double.parseDouble(year) > 2023) {
											// Add the movie to the newreleases_Listmap list if under 30
											if (newreleases_Listmap.size() < 30) {
												newreleases_Listmap.add((HashMap<String, Object>) movie);
											} else {
												break;  // Stop when newreleases_Listmap has 30 movies
											}
										}
									}
									
									newreleasesNum++;
								}
								binding.recyclerviewNewreleases.setAdapter(new RecyclerviewNewreleasesAdapter(newreleases_Listmap));
								binding.linearNewreleses.setVisibility(View.VISIBLE);
								_TransitionManager(binding.linearBackground, 500);
							} catch (Exception e) {
								SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting New Releases");
							}
							try {
								Collections.reverse(movies_Listmap_New); // Reverse the list (e.g., movies_Listmap_New)
								newlyNum = 0; // newlyNum should be an int
								newly_Listmap.clear(); // Clear the target list (e.g., newly_Listmap)
								
								for (int i = 0; i < movies_Listmap_New.size(); i++) {
									// Check if the map contains the "Title" key
									if (movies_Listmap_New.get((int)newlyNum).containsKey("Title")) { // Ensure newlyNum is cast to int
										// Add the item to the list if it's under the limit of 30
										if (newly_Listmap.size() < 30) {
											newly_Listmap.add(new HashMap<String, Object>(movies_Listmap_New.get((int)newlyNum))); // Cast newlyNum to int in get()
											newlyNum++; // Increment newlyNum
										} else {
											break;
										}
									} else {
										newlyNum++; // Increment newlyNum if no "Title" key
									}
								}
								binding.recyclerviewNewlyadded.setAdapter(new RecyclerviewNewlyaddedAdapter(newly_Listmap));
								binding.linearNewlyadded.setVisibility(View.VISIBLE);
								_TransitionManager(binding.linearBackground, 500); // Additional action
							} catch (Exception e) {
								SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting Newly Added"); // Handle the exception with the desired action (e.g., show a message)
							}
							if (Lastwatched_Genres.contains("Genres")) {
								lastwatched_Genres = Lastwatched_Genres.getString("Genres", "");
								if (lastwatched_Genres.contains(",")) {
									try {
										becausewatchedNum = 0;
										becausewatched_Listmap.clear();
										Collections.shuffle(movies_Listmap);
										
										for (int i = 0; i < movies_Listmap.size(); i++) {
											// Ensure genre_num is within bounds
											if (becausewatchedNum >= movies_Listmap.size()) break;
											
											// Cast genreNum to int and get the movie
											Map<String, Object> movie = movies_Listmap.get((int) becausewatchedNum);
											
											// Check if the movie contains the "Genre" key
											if (movie.containsKey("Genres")) {
												String genre = movie.get("Genres").toString();
												
												// Skip if genre is "n/a"
												if (genre.equals("n/a")) {
													becausewatchedNum++;
													continue;
												}
												
												// Check if genre matches the provided _genre
												if (genre.contains(lastwatched_Genres.split(",")[0])) {
													// Add the movie to the Genre_List if under 40
													if (becausewatched_Listmap.size() < 40) {
														// Cast movie to HashMap<String, Object> and add
														becausewatched_Listmap.add((HashMap<String, Object>) movie);
													} else {
														break;  // Stop when Genre_List has 40 movies
													}
												}
											}
											
											becausewatchedNum++;
										}
										binding.textviewBecauseyouwatchedMovie.setText(Lastwatched_Genres.getString("Title", ""));
										binding.recyclerviewBecauseyouwatched.setAdapter(new RecyclerviewBecauseyouwatchedAdapter(becausewatched_Listmap));
										binding.linearBecauseYouWatched.setVisibility(View.VISIBLE);
										_TransitionManager(binding.linearBackground, 500);
									} catch (Exception e) {
										SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting Because You Watched");
									}
								} else {
									try {
										becausewatchedNum = 0;
										becausewatched_Listmap.clear();
										Collections.shuffle(movies_Listmap);
										
										for (int i = 0; i < movies_Listmap.size(); i++) {
											// Ensure genre_num is within bounds
											if (becausewatchedNum >= movies_Listmap.size()) break;
											
											// Cast genreNum to int and get the movie
											Map<String, Object> movie = movies_Listmap.get((int) becausewatchedNum);
											
											// Check if the movie contains the "Genre" key
											if (movie.containsKey("Genres")) {
												String genre = movie.get("Genres").toString();
												
												// Skip if genre is "n/a"
												if (genre.equals("n/a")) {
													becausewatchedNum++;
													continue;
												}
												
												// Check if genre matches the provided _genre
												if (genre.contains(lastwatched_Genres)) {
													// Add the movie to the Genre_List if under 40
													if (becausewatched_Listmap.size() < 40) {
														// Cast movie to HashMap<String, Object> and add
														becausewatched_Listmap.add((HashMap<String, Object>) movie);
													} else {
														break;  // Stop when Genre_List has 40 movies
													}
												}
											}
											
											becausewatchedNum++;
										}
										binding.textviewBecauseyouwatchedMovie.setText(Lastwatched_Genres.getString("Title", ""));
										binding.recyclerviewBecauseyouwatched.setAdapter(new RecyclerviewBecauseyouwatchedAdapter(becausewatched_Listmap));
										binding.linearBecauseYouWatched.setVisibility(View.VISIBLE);
										_TransitionManager(binding.linearBackground, 500);
									} catch (Exception e) {
										SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting Because You Watched");
									}
								}
							} else {
								binding.linearBecauseYouWatched.setVisibility(View.GONE);
								_TransitionManager(binding.linearBackground, 500);
							}
						} else {
							Collections.shuffle(movies_Listmap);
							_Banner_List();
							try {
								genreNum = 0;
								selectedgenres_Listmap.clear();
								Collections.shuffle(movies_Listmap);
								
								for (int i = 0; i < movies_Listmap.size(); i++) {
									// Ensure genre_num is within bounds
									if (genreNum >= movies_Listmap.size()) break;
									
									// Cast genreNum to int and get the movie
									Map<String, Object> movie = movies_Listmap.get((int) genreNum);
									
									// Check if the movie contains the "Genre" key
									if (movie.containsKey("Genres")) {
										String genre = movie.get("Genres").toString();
										
										// Skip if genre is "n/a"
										if (genre.equals("n/a")) {
											genreNum++;
											continue;
										}
										
										// Check if genre matches the provided _genre
										if (genre.contains("Action")) {
											// Add the movie to the Genre_List if under 40
											if (selectedgenres_Listmap.size() < 40) {
												// Cast movie to HashMap<String, Object> and add
												selectedgenres_Listmap.add((HashMap<String, Object>) movie);
											} else {
												break;  // Stop when Genre_List has 40 movies
											}
										}
									}
									
									genreNum++;
								}
								binding.textviewGenresSelection.setText("Action");
								binding.recyclerviewGenreSelection.setAdapter(new RecyclerviewGenreSelectionAdapter(selectedgenres_Listmap));
								binding.linearGenreSelection.setVisibility(View.VISIBLE);
								_RecentlyPlayedSetup();
								_TransitionManager(binding.linearBackground, 500);
							} catch (Exception e) {
								SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting Genres");
							}
							try {
								toprated_Num = 0;
								toprated_Listmap.clear();
								Collections.shuffle(movies_Listmap);
								
								for (int i = 0; i < movies_Listmap.size(); i++) {
									// Ensure toprated_Num is within bounds
									if (toprated_Num >= movies_Listmap.size()) break;
									
									// Get the movie from the movies_Listmap list
									Map<String, Object> movie = movies_Listmap.get((int) toprated_Num);
									
									// Check if the movie contains the "Vote" key
									if (movie.containsKey("Vote")) {
										String vote = movie.get("Vote").toString();
										
										// Skip if imdbRating is "n/a"
										if (vote.equals("n/a")) {
											toprated_Num++;
											continue;
										}
										
										// Check if the imdbRating is greater than 7
										if (Double.parseDouble(vote) > 7) {
											// Add the movie to the toprated_Listmap list if under 30
											if (toprated_Listmap.size() < 30) {
												toprated_Listmap.add((HashMap<String, Object>) movie);
											} else {
												break;  // Stop when toprated_Listmap has 30 movies
											}
										}
									}
									
									toprated_Num++;
								}
								binding.recyclerviewToprated.setAdapter(new RecyclerviewTopratedAdapter(toprated_Listmap));
								binding.linearToprated.setVisibility(View.VISIBLE);
								_TransitionManager(binding.linearBackground, 500);
							} catch (Exception e) {
								SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting Toprated");
							}
							
							try {
								newreleasesNum = 0;
								newreleases_Listmap.clear();
								Collections.shuffle(movies_Listmap);
								
								for (int i = 0; i < movies_Listmap.size(); i++) {
									// Ensure newreleasesNum is within bounds
									if (newreleasesNum >= movies_Listmap.size()) break;
									
									// Get the movie from the movies_Listmap list
									Map<String, Object> movie = movies_Listmap.get((int) newreleasesNum);
									
									// Check if the movie contains the "Year" key
									if (movie.containsKey("Year")) {
										String year = movie.get("Year").toString();
										
										// Skip if the year is "n/a"
										if (year.equals("n/a")) {
											newreleasesNum++;
											continue;
										}
										
										// Check if the year is greater than 2023
										if (Double.parseDouble(year) > 2023) {
											// Add the movie to the newreleases_Listmap list if under 30
											if (newreleases_Listmap.size() < 30) {
												newreleases_Listmap.add((HashMap<String, Object>) movie);
											} else {
												break;  // Stop when newreleases_Listmap has 30 movies
											}
										}
									}
									
									newreleasesNum++;
								}
								binding.recyclerviewNewreleases.setAdapter(new RecyclerviewNewreleasesAdapter(newreleases_Listmap));
								binding.linearNewreleses.setVisibility(View.VISIBLE);
								_TransitionManager(binding.linearBackground, 500);
							} catch (Exception e) {
								SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting New Releases");
							}
							try {
								Collections.reverse(movies_Listmap_New); // Reverse the list (e.g., movies_Listmap_New)
								newlyNum = 0; // newlyNum should be an int
								newly_Listmap.clear(); // Clear the target list (e.g., newly_Listmap)
								
								for (int i = 0; i < movies_Listmap_New.size(); i++) {
									// Check if the map contains the "Title" key
									if (movies_Listmap_New.get((int)newlyNum).containsKey("Title")) { // Ensure newlyNum is cast to int
										// Add the item to the list if it's under the limit of 30
										if (newly_Listmap.size() < 30) {
											newly_Listmap.add(new HashMap<String, Object>(movies_Listmap_New.get((int)newlyNum))); // Cast newlyNum to int in get()
											newlyNum++; // Increment newlyNum
										} else {
											break;
										}
									} else {
										newlyNum++; // Increment newlyNum if no "Title" key
									}
								}
								binding.recyclerviewNewlyadded.setAdapter(new RecyclerviewNewlyaddedAdapter(newly_Listmap));
								binding.linearNewlyadded.setVisibility(View.VISIBLE);
								_TransitionManager(binding.linearBackground, 500); // Additional action
							} catch (Exception e) {
								SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting Newly Added"); // Handle the exception with the desired action (e.g., show a message)
							}
							if (Lastwatched_Genres.contains("Genres")) {
								lastwatched_Genres = Lastwatched_Genres.getString("Genres", "");
								if (lastwatched_Genres.contains(",")) {
									try {
										becausewatchedNum = 0;
										becausewatched_Listmap.clear();
										Collections.shuffle(movies_Listmap);
										
										for (int i = 0; i < movies_Listmap.size(); i++) {
											// Ensure genre_num is within bounds
											if (becausewatchedNum >= movies_Listmap.size()) break;
											
											// Cast genreNum to int and get the movie
											Map<String, Object> movie = movies_Listmap.get((int) becausewatchedNum);
											
											// Check if the movie contains the "Genre" key
											if (movie.containsKey("Genres")) {
												String genre = movie.get("Genres").toString();
												
												// Skip if genre is "n/a"
												if (genre.equals("n/a")) {
													becausewatchedNum++;
													continue;
												}
												
												// Check if genre matches the provided _genre
												if (genre.contains(lastwatched_Genres.split(",")[0])) {
													// Add the movie to the Genre_List if under 40
													if (becausewatched_Listmap.size() < 40) {
														// Cast movie to HashMap<String, Object> and add
														becausewatched_Listmap.add((HashMap<String, Object>) movie);
													} else {
														break;  // Stop when Genre_List has 40 movies
													}
												}
											}
											
											becausewatchedNum++;
										}
										binding.textviewBecauseyouwatchedMovie.setText(Lastwatched_Genres.getString("Title", ""));
										binding.recyclerviewBecauseyouwatched.setAdapter(new RecyclerviewBecauseyouwatchedAdapter(becausewatched_Listmap));
										binding.linearBecauseYouWatched.setVisibility(View.VISIBLE);
										_TransitionManager(binding.linearBackground, 500);
									} catch (Exception e) {
										SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting Because You Watched");
									}
								} else {
									try {
										becausewatchedNum = 0;
										becausewatched_Listmap.clear();
										Collections.shuffle(movies_Listmap);
										
										for (int i = 0; i < movies_Listmap.size(); i++) {
											// Ensure genre_num is within bounds
											if (becausewatchedNum >= movies_Listmap.size()) break;
											
											// Cast genreNum to int and get the movie
											Map<String, Object> movie = movies_Listmap.get((int) becausewatchedNum);
											
											// Check if the movie contains the "Genre" key
											if (movie.containsKey("Genres")) {
												String genre = movie.get("Genres").toString();
												
												// Skip if genre is "n/a"
												if (genre.equals("n/a")) {
													becausewatchedNum++;
													continue;
												}
												
												// Check if genre matches the provided _genre
												if (genre.contains(lastwatched_Genres)) {
													// Add the movie to the Genre_List if under 40
													if (becausewatched_Listmap.size() < 40) {
														// Cast movie to HashMap<String, Object> and add
														becausewatched_Listmap.add((HashMap<String, Object>) movie);
													} else {
														break;  // Stop when Genre_List has 40 movies
													}
												}
											}
											
											becausewatchedNum++;
										}
										binding.textviewBecauseyouwatchedMovie.setText(Lastwatched_Genres.getString("Title", ""));
										binding.recyclerviewBecauseyouwatched.setAdapter(new RecyclerviewBecauseyouwatchedAdapter(becausewatched_Listmap));
										binding.linearBecauseYouWatched.setVisibility(View.VISIBLE);
										_TransitionManager(binding.linearBackground, 500);
									} catch (Exception e) {
										SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting Because You Watched");
									}
								}
							} else {
								binding.linearBecauseYouWatched.setVisibility(View.GONE);
								_TransitionManager(binding.linearBackground, 500);
							}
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
	}
	
	
	@Override
	public void onStart() {
		super.onStart();
		if (Lastwatched_Genres.contains("Genres")) {
			lastwatched_Genres = Lastwatched_Genres.getString("Genres", "");
			if (lastwatched_Genres.contains(",")) {
				try {
					becausewatchedNum = 0;
					becausewatched_Listmap.clear();
					Collections.shuffle(movies_Listmap);
					
					for (int i = 0; i < movies_Listmap.size(); i++) {
						// Ensure genre_num is within bounds
						if (becausewatchedNum >= movies_Listmap.size()) break;
						
						// Cast genreNum to int and get the movie
						Map<String, Object> movie = movies_Listmap.get((int) becausewatchedNum);
						
						// Check if the movie contains the "Genre" key
						if (movie.containsKey("Genres")) {
							String genre = movie.get("Genres").toString();
							
							// Skip if genre is "n/a"
							if (genre.equals("n/a")) {
								becausewatchedNum++;
								continue;
							}
							
							// Check if genre matches the provided _genre
							if (genre.contains(lastwatched_Genres.split(",")[0])) {
								// Add the movie to the Genre_List if under 40
								if (becausewatched_Listmap.size() < 40) {
									// Cast movie to HashMap<String, Object> and add
									becausewatched_Listmap.add((HashMap<String, Object>) movie);
								} else {
									break;  // Stop when Genre_List has 40 movies
								}
							}
						}
						
						becausewatchedNum++;
					}
					binding.textviewBecauseyouwatchedMovie.setText(Lastwatched_Genres.getString("Title", ""));
					binding.recyclerviewBecauseyouwatched.setAdapter(new RecyclerviewBecauseyouwatchedAdapter(becausewatched_Listmap));
					binding.linearLine1.setVisibility(View.GONE);
					binding.linearLine2.setVisibility(View.VISIBLE);
					binding.linearBecauseYouWatched.setVisibility(View.VISIBLE);
				} catch (Exception e) {
					SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting Because You Watched");
				}
			} else {
				try {
					becausewatchedNum = 0;
					becausewatched_Listmap.clear();
					Collections.shuffle(movies_Listmap);
					
					for (int i = 0; i < movies_Listmap.size(); i++) {
						// Ensure genre_num is within bounds
						if (becausewatchedNum >= movies_Listmap.size()) break;
						
						// Cast genreNum to int and get the movie
						Map<String, Object> movie = movies_Listmap.get((int) becausewatchedNum);
						
						// Check if the movie contains the "Genre" key
						if (movie.containsKey("Genres")) {
							String genre = movie.get("Genres").toString();
							
							// Skip if genre is "n/a"
							if (genre.equals("n/a")) {
								becausewatchedNum++;
								continue;
							}
							
							// Check if genre matches the provided _genre
							if (genre.contains(lastwatched_Genres)) {
								// Add the movie to the Genre_List if under 40
								if (becausewatched_Listmap.size() < 40) {
									// Cast movie to HashMap<String, Object> and add
									becausewatched_Listmap.add((HashMap<String, Object>) movie);
								} else {
									break;  // Stop when Genre_List has 40 movies
								}
							}
						}
						
						becausewatchedNum++;
					}
					binding.textviewBecauseyouwatchedMovie.setText(Lastwatched_Genres.getString("Title", ""));
					binding.recyclerviewBecauseyouwatched.setAdapter(new RecyclerviewBecauseyouwatchedAdapter(becausewatched_Listmap));
					binding.linearLine1.setVisibility(View.GONE);
					binding.linearLine2.setVisibility(View.VISIBLE);
					binding.linearBecauseYouWatched.setVisibility(View.VISIBLE);
				} catch (Exception e) {
					SketchwareUtil.showMessage(getContext().getApplicationContext(), "Error Getting Because You Watched");
				}
			}
		} else {
			binding.linearLine1.setVisibility(View.VISIBLE);
			binding.linearLine2.setVisibility(View.GONE);
			binding.linearBecauseYouWatched.setVisibility(View.GONE);
		}
		soundNum = new SoundPool((int)(1), AudioManager.STREAM_MUSIC, 0);
		clickSounds = soundNum.load(getContext().getApplicationContext(), R.raw.click, 1);;
	}
	public void _UI() {
		ui = true;
		binding.recyclerviewGenre.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL, false));
		binding.recyclerviewGenreSelection.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL, false));
		binding.recyclerviewResume.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL, false));
		binding.recyclerviewNewreleases.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL, false));
		binding.recyclerviewToprated.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL, false));
		binding.recyclerviewTvshows.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL, false));
		binding.recyclerviewNewlyadded.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL, false));
		binding.recyclerviewBecauseyouwatched.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL, false));
		if (AppTheme.contains("AppTheme")) {
			if (AppTheme.getString("AppTheme", "").equals("True")) {
				checkAppTheme = false;
				binding.linearBase.setBackgroundColor(0xFFFFFFFF);
				binding.linearTopmovieinfo.setBackgroundResource(R.drawable.shadow_white);
				binding.textview1.setTextColor(0xFF000000);
				binding.textviewName.setTextColor(0xFF000000);
				binding.textviewBio.setTextColor(0xFF000000);
				binding.textviewNotificationCount.setTextColor(0xFFF71B24);
				binding.textviewTitleBanner.setTextColor(0xFF000000);
				binding.textviewBio.setTextColor(0xFF000000);
				binding.textviewPlay.setTextColor(0xFFFFFFFF);
				binding.textviewMyList.setTextColor(0xFF000000);
				binding.textviewGenresSelection.setTextColor(0xFF000000);
				binding.textviewResume.setTextColor(0xFF000000);
				binding.textviewNewreleases.setTextColor(0xFF000000);
				binding.textviewToprated.setTextColor(0xFF000000);
				binding.textviewTvshows.setTextColor(0xFF000000);
				binding.textviewNewlyadded.setTextColor(0xFF000000);
				binding.textviewNewlyMoviePlus.setTextColor(0xFFF71B24);
				binding.textviewBecauseyouwatch.setTextColor(0xFF000000);
				binding.textviewBecauseyouwatchedMovie.setTextColor(0xFFF71B24);
				binding.textviewName.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewBio.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewTitleBanner.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewBio.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewPlay.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewMyList.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNotificationCount.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTitleBanner.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewGenresSelection.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewResume.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNewreleases.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewToprated.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTvshows.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNewlyadded.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNewlyMoviePlus.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewBecauseyouwatch.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewBecauseyouwatchedMovie.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearPlay.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.linearMyList.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFF000000, Color.TRANSPARENT));
			} else {
				checkAppTheme = true;
				binding.linearBase.setBackgroundColor(0xFF111111);
				binding.linearTopmovieinfo.setBackgroundResource(R.drawable.shadow_black);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.textviewName.setTextColor(0xFFFFFFFF);
				binding.textviewBio.setTextColor(0xFFFFFFFF);
				binding.textviewNotificationCount.setTextColor(0xFFF71B24);
				binding.textviewTitleBanner.setTextColor(0xFFFFFFFF);
				binding.textviewBio.setTextColor(0xFFFFFFFF);
				binding.textviewPlay.setTextColor(0xFFFFFFFF);
				binding.textviewMyList.setTextColor(0xFFFFFFFF);
				binding.textviewGenresSelection.setTextColor(0xFFFFFFFF);
				binding.textviewResume.setTextColor(0xFFFFFFFF);
				binding.textviewNewreleases.setTextColor(0xFFFFFFFF);
				binding.textviewToprated.setTextColor(0xFFFFFFFF);
				binding.textviewTvshows.setTextColor(0xFFFFFFFF);
				binding.textviewNewlyadded.setTextColor(0xFFFFFFFF);
				binding.textviewNewlyMoviePlus.setTextColor(0xFFF71B24);
				binding.textviewBecauseyouwatch.setTextColor(0xFFFFFFFF);
				binding.textviewBecauseyouwatchedMovie.setTextColor(0xFFF71B24);
				binding.textviewName.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewBio.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewTitleBanner.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewBio.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewPlay.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewMyList.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNotificationCount.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTitleBanner.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewGenresSelection.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewResume.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNewreleases.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewToprated.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTvshows.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNewlyadded.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNewlyMoviePlus.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewBecauseyouwatch.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewBecauseyouwatchedMovie.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearPlay.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.linearMyList.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFFFFFFF, Color.TRANSPARENT));
			}
		} else {
			int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
			
			if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
				checkAppTheme = true;
				binding.linearBase.setBackgroundColor(0xFF111111);
				binding.linearTopmovieinfo.setBackgroundResource(R.drawable.shadow_black);
				binding.textview1.setTextColor(0xFFFFFFFF);
				binding.textviewName.setTextColor(0xFFFFFFFF);
				binding.textviewBio.setTextColor(0xFFFFFFFF);
				binding.textviewNotificationCount.setTextColor(0xFFF71B24);
				binding.textviewTitleBanner.setTextColor(0xFFFFFFFF);
				binding.textviewBio.setTextColor(0xFFFFFFFF);
				binding.textviewPlay.setTextColor(0xFFFFFFFF);
				binding.textviewMyList.setTextColor(0xFFFFFFFF);
				binding.textviewGenresSelection.setTextColor(0xFFFFFFFF);
				binding.textviewResume.setTextColor(0xFFFFFFFF);
				binding.textviewNewreleases.setTextColor(0xFFFFFFFF);
				binding.textviewToprated.setTextColor(0xFFFFFFFF);
				binding.textviewTvshows.setTextColor(0xFFFFFFFF);
				binding.textviewNewlyadded.setTextColor(0xFFFFFFFF);
				binding.textviewNewlyMoviePlus.setTextColor(0xFFF71B24);
				binding.textviewBecauseyouwatch.setTextColor(0xFFFFFFFF);
				binding.textviewBecauseyouwatchedMovie.setTextColor(0xFFF71B24);
				binding.textviewName.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewBio.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewTitleBanner.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewBio.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewPlay.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewMyList.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNotificationCount.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTitleBanner.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewGenresSelection.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewResume.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNewreleases.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewToprated.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTvshows.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNewlyadded.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNewlyMoviePlus.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewBecauseyouwatch.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewBecauseyouwatchedMovie.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearPlay.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.linearMyList.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFFFFFFFF, Color.TRANSPARENT));
			} else {
				checkAppTheme = false;
				binding.linearBase.setBackgroundColor(0xFFFFFFFF);
				binding.linearTopmovieinfo.setBackgroundResource(R.drawable.shadow_white);
				binding.textview1.setTextColor(0xFF000000);
				binding.textviewName.setTextColor(0xFF000000);
				binding.textviewBio.setTextColor(0xFF000000);
				binding.textviewNotificationCount.setTextColor(0xFFF71B24);
				binding.textviewTitleBanner.setTextColor(0xFF000000);
				binding.textviewBio.setTextColor(0xFF000000);
				binding.textviewPlay.setTextColor(0xFFFFFFFF);
				binding.textviewMyList.setTextColor(0xFF000000);
				binding.textviewGenresSelection.setTextColor(0xFF000000);
				binding.textviewResume.setTextColor(0xFF000000);
				binding.textviewNewreleases.setTextColor(0xFF000000);
				binding.textviewToprated.setTextColor(0xFF000000);
				binding.textviewTvshows.setTextColor(0xFF000000);
				binding.textviewNewlyadded.setTextColor(0xFF000000);
				binding.textviewNewlyMoviePlus.setTextColor(0xFFF71B24);
				binding.textviewBecauseyouwatch.setTextColor(0xFF000000);
				binding.textviewBecauseyouwatchedMovie.setTextColor(0xFFF71B24);
				binding.textviewName.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textview1.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewBio.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
				binding.textviewTitleBanner.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewBio.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewPlay.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewMyList.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNotificationCount.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTitleBanner.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewGenresSelection.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewResume.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNewreleases.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewToprated.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewTvshows.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNewlyadded.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewNewlyMoviePlus.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewBecauseyouwatch.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.textviewBecauseyouwatchedMovie.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearPlay.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				binding.linearMyList.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)4, 0xFF000000, Color.TRANSPARENT));
			}
		}
	}
	
	
	public void _Genres_List(final ArrayList<HashMap<String, Object>> _map) {
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Action");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Adventure");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Animation");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Comedy");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Crime");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Documentary");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Drama");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Family");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Fantasy");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Horror");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Mystery");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Romance");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Science Fiction");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "Thriller");
			_map.add(_item);
		}
		{
			HashMap<String, Object> _item = new HashMap<>();
			_item.put("Genre", "War");
			_map.add(_item);
		}
		binding.recyclerviewGenre.setAdapter(new RecyclerviewGenreAdapter(_map));
	}
	
	
	public void _removeScollBar(final View _view) {
		_view.setVerticalScrollBarEnabled(false); _view.setHorizontalScrollBarEnabled(false);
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
	
	
	public void _addCardView(final View _layoutView, final double _margins, final double _cornerRadius, final double _cardElevation, final double _cardMaxElevation, final boolean _preventCornerOverlap, final String _backgroundColor) {
		androidx.cardview.widget.CardView cv = new androidx.cardview.widget.CardView(getContext());
		LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);
		int m = (int)_margins;
		lp.setMargins(m,m,m,m);
		cv.setLayoutParams(lp);
		int c = Color.parseColor(_backgroundColor);
		cv.setCardBackgroundColor(c);
		cv.setRadius((float)_cornerRadius);
		cv.setCardElevation((float)_cardElevation);
		cv.setMaxCardElevation((float)_cardMaxElevation);
		cv.setPreventCornerOverlap(_preventCornerOverlap);
		if(_layoutView.getParent() instanceof LinearLayout){
			ViewGroup vg = ((ViewGroup)_layoutView.getParent());
			vg.removeView(_layoutView);
			vg.removeAllViews();
			vg.addView(cv);
			cv.addView(_layoutView);
		}else{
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
	
	
	public void _Banner_List() {
		try {
			Banner_Map.clear();
			latest_post_num = 0;
			if (movies_Listmap.size() > 0) {
				latest_post_num = SketchwareUtil.getRandom((int)(0), (int)(movies_Listmap.size()));
				Banner_Map = new Gson().fromJson(new Gson().toJson(movies_Listmap.get((int)(latest_post_num))), new TypeToken<HashMap<String, Object>>(){}.getType());
				movies_Map = new Gson().fromJson(new Gson().toJson(movies_Listmap.get((int)(latest_post_num))), new TypeToken<HashMap<String, Object>>(){}.getType());
				if (Banner_Map.containsKey("Title")) binding.textviewTitleBanner.setText(Banner_Map.get("Title").toString()); else binding.textviewTitleBanner.setText("n/a");
				if (Banner_Map.containsKey("Genres")) binding.textviewBio.setText(Banner_Map.get("Genres").toString().replace(",", "▫️".concat(Banner_Map.get("Year").toString()))); else binding.textviewBio.setText("n/a");
				if (Banner_Map.get("Logo").toString().equals("n/a")) {
					binding.textviewTitleBanner.setVisibility(View.VISIBLE);
					binding.imageviewMovieLogo.setVisibility(View.GONE);
				} else {
					binding.textviewTitleBanner.setVisibility(View.GONE);
					binding.imageviewMovieLogo.setVisibility(View.VISIBLE);
					if (Banner_Map.containsKey("Seasons")) {
						Glide.with(getContext().getApplicationContext()).load(Uri.parse(imageQuality.concat(Banner_Map.get("Logo").toString()))).into(binding.imageviewMovieLogo);
					} else {
						if (Banner_Map.get("Type").toString().equals("TMDB")) Glide.with(getContext().getApplicationContext()).load(Uri.parse(imageQuality.concat(Banner_Map.get("Logo").toString()))).into(binding.imageviewMovieLogo); else Glide.with(getContext().getApplicationContext()).load(Uri.parse(Banner_Map.get("Logo").toString())).into(binding.imageviewMovieLogo);
					}
				}
				if (Banner_Map.containsKey("Backdrop")) {
					if (Banner_Map.get("Backdrop").toString().equals("n/a")) {
						if (Banner_Map.containsKey("Poster")) {
							if (Banner_Map.get("Poster").toString().equals("n/a")) {
								binding.imageviewTopmovie.setImageResource(R.drawable.logo);
							} else {
								if (Banner_Map.containsKey("Seasons")) {
									_ImageView_Loading(binding.imageviewTopmovie, 15, 80, imageQuality.concat(Banner_Map.get("Backdrop").toString()));
								} else {
									if (Banner_Map.get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewTopmovie, 15, 80, imageQuality.concat(Banner_Map.get("Backdrop").toString())); else _ImageView_Loading(binding.imageviewTopmovie, 15, 80, Banner_Map.get("Backdrop").toString());
								}
							}
						} else {
							binding.imageviewTopmovie.setImageResource(R.drawable.logo);
						}
					} else {
						if (Banner_Map.containsKey("Seasons")) {
							_ImageView_Loading(binding.imageviewTopmovie, 15, 80, imageQuality.concat(Banner_Map.get("Backdrop").toString()));
						} else {
							if (Banner_Map.get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewTopmovie, 15, 80, imageQuality.concat(Banner_Map.get("Backdrop").toString())); else _ImageView_Loading(binding.imageviewTopmovie, 15, 80, Banner_Map.get("Backdrop").toString());
						}
					}
				} else {
					if (Banner_Map.containsKey("Poster")) {
						if (Banner_Map.get("Poster").toString().equals("n/a")) {
							binding.imageviewTopmovie.setImageResource(R.drawable.logo);
						} else {
							if (Banner_Map.containsKey("Seasons")) {
								_ImageView_Loading(binding.imageviewTopmovie, 15, 80, imageQuality.concat(Banner_Map.get("Poster").toString()));
							} else {
								if (Banner_Map.get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewTopmovie, 15, 80, imageQuality.concat(Banner_Map.get("Poster").toString())); else _ImageView_Loading(binding.imageviewTopmovie, 15, 80, Banner_Map.get("Poster").toString());
							}
						}
					} else {
						binding.imageviewTopmovie.setImageResource(R.drawable.logo);
					}
				}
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
			//Prevent Crash
			_Banner_List();
			SketchwareUtil.showMessage(getContext().getApplicationContext(), e.getMessage());
		}
	}
	
	
	public void _TransitionManager(final View _view, final double _duration) {
		LinearLayout viewgroup =(LinearLayout) _view;
		
		android.transition.AutoTransition autoTransition = new android.transition.AutoTransition(); autoTransition.setDuration((long)_duration); android.transition.TransitionManager.beginDelayedTransition(viewgroup, autoTransition);
	}
	
	
	public void _RecentlyPlayedSetup() {
		resume_Listmap.clear();
		if (Resume_Play.contains("Resume")) {
			resume_Listmap = new Gson().fromJson(Resume_Play.getString("Resume", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
			if (resume_Listmap.size() > 0) {
				Collections.reverse(resume_Listmap);
				binding.recyclerviewResume.setAdapter(new RecyclerviewResumeAdapter(resume_Listmap));
				binding.linearResume.setVisibility(View.VISIBLE);
			} else {
				binding.linearResume.setVisibility(View.GONE);
			}
		} else {
			binding.linearResume.setVisibility(View.GONE);
		}
	}
	
	
	public void _Activities_Transition(final View _view, final String _transitionName, final Intent _intent) {
		// Get the view to transition (e.g., an ImageView or other UI element)
		_view.setTransitionName(_transitionName);
		
		// Create an Intent for the target activity
		Intent intent = new Intent(getContext(), MoviesViewActivity.class);
		
		// Use ActivityOptionsCompat to create the shared element transition
		ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(
		getActivity(),
		_view,  // The shared element view in the fragment
		_transitionName  // The transition name
		);
		
		// Start the activity with the transition
		startActivity(intent, options.toBundle());
		
	}
	
	
	public void _Activities_Transition_Series(final View _view, final String _transitionName, final Intent _intent) {
		// Get the view to transition (e.g., an ImageView or other UI element)
		_view.setTransitionName(_transitionName);
		
		// Create an Intent for the target activity
		Intent intent = new Intent(getContext(), SeriesViewActivity.class);
		
		// Use ActivityOptionsCompat to create the shared element transition
		ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(
		getActivity(),
		_view,  // The shared element view in the fragment
		_transitionName  // The transition name
		);
		
		// Start the activity with the transition
		startActivity(intent, options.toBundle());
		
	}
	
	
	public void _Number_TextFormat(final TextView _textview, final double _numbar) {
		listString.add("");
		listString.add("K");
		listString.add("M");
		listString.add("B");
		listString.add("T");
		N = Math.floor((String.valueOf((long)(_numbar)).length() - 1) / 3);
		if (N > 4) N = 4;
		TextFormat = "###,###.##".concat(listString.get((int)(N)));
		_textview.setText(new DecimalFormat(TextFormat).format(_numbar / Math.pow(1000, N)));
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
	
	public class RecyclerviewGenreAdapter extends RecyclerView.Adapter<RecyclerviewGenreAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewGenreAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getActivity().getLayoutInflater();
			View _v = _inflater.inflate(R.layout.genres, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			GenresBinding binding = GenresBinding.bind(_view);
			
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_view.setLayoutParams(_lp);
			binding.textviewGenre.setText(genres_Listmap.get((int) _position).get("Genre").toString());
			if (AppTheme.contains("AppTheme")) {
				if (AppTheme.getString("AppTheme", "").equals("True")) {
					binding.textviewGenre.setTextColor(0xFF000000);
					binding.textviewGenre.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)30, (int)5, 0xFFF71B24, Color.TRANSPARENT));
				} else {
					binding.textviewGenre.setTextColor(0xFFFFFFFF);
					binding.textviewGenre.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)30, (int)5, 0xFFF71B24, Color.TRANSPARENT));
				}
			} else {
				binding.textviewGenre.setTextColor(0xFFFFFFFF);
				binding.textviewGenre.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
				binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)30, (int)5, 0xFFF71B24, Color.TRANSPARENT));
			}
			binding.linearBase.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					_clickAnimation(binding.linearBase);
					_TransitionManager(binding.linearBase, 300);
					try {
						genreNum = 0;
						selectedgenres_Listmap.clear();
						Collections.shuffle(movies_Listmap);
						
						for (int i = 0; i < movies_Listmap.size(); i++) {
							// Ensure genre_num is within bounds
							if (genreNum >= movies_Listmap.size()) break;
							
							// Cast genreNum to int and get the movie
							Map<String, Object> movie = movies_Listmap.get((int) genreNum);
							
							// Check if the movie contains the "Genre" key
							if (movie.containsKey("Genres")) {
								String genre = movie.get("Genres").toString();
								
								// Skip if genre is "n/a"
								if (genre.equals("n/a")) {
									genreNum++;
									continue;
								}
								
								// Check if genre matches the provided _genre
								if (genre.contains(_data.get((int) _position).get("Genre").toString())) {
									// Add the movie to the Genre_List if under 40
									if (selectedgenres_Listmap.size() < 40) {
										// Cast movie to HashMap<String, Object> and add
										selectedgenres_Listmap.add((HashMap<String, Object>) movie);
									} else {
										break;  // Stop when Genre_List has 40 movies
									}
								}
							}
							
							genreNum++;
						}
						binding.textviewGenresSelection.setText(_data.get((int) _position).get("Genre").toString());
						binding.recyclerviewGenreSelection.setAdapter(new RecyclerviewGenreSelectionAdapter(selectedgenres_Listmap));
					} catch (Exception e) {
						SketchwareUtil.showMessage(getContext().getApplicationContext(), "Genres Error");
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
	
	public class RecyclerviewGenreSelectionAdapter extends RecyclerView.Adapter<RecyclerviewGenreSelectionAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewGenreSelectionAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getActivity().getLayoutInflater();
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
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				}
			} else {
				int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
				
				if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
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
			if (_data.get((int)_position).containsKey("Genres")) {
				if (_data.get((int) _position).get("Genres").toString().equals("n/a")) binding.textviewOverview.setText("n/a"); else binding.textviewOverview.setText(_data.get((int) _position).get("Genres").toString());
			} else {
				binding.textviewOverview.setText("n/a");
			}
			if (_data.get((int) _position).get("Poster").toString().equals("n/a")) {
				binding.imageviewPoster.setImageResource(R.drawable.logo);
			} else {
				if (_data.get((int)_position).containsKey("Seasons")) {
					_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString()));
				} else {
					if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Poster").toString());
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
	
	public class RecyclerviewResumeAdapter extends RecyclerView.Adapter<RecyclerviewResumeAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewResumeAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getActivity().getLayoutInflater();
			View _v = _inflater.inflate(R.layout.resume, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			ResumeBinding binding = ResumeBinding.bind(_view);
			
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_view.setLayoutParams(_lp);
			if (AppTheme.contains("AppTheme")) {
				if (AppTheme.getString("AppTheme", "").equals("True")) {
					binding.textviewSeries.setTextColor(0xFF000000);
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewGenres.setTextColor(0xFF000000);
					binding.imageviewRemove.setImageResource(R.drawable.closeb);
					binding.textviewSeries.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewGenres.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linearShadow.setBackgroundResource(R.drawable.simar_shadow_white);
				} else {
					binding.textviewSeries.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewGenres.setTextColor(0xFFFFFFFF);
					binding.imageviewRemove.setImageResource(R.drawable.close);
					binding.textviewSeries.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewGenres.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linearShadow.setBackgroundResource(R.drawable.simar_shadow_black);
				}
			} else {
				int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
				
				if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
					binding.textviewSeries.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewGenres.setTextColor(0xFFFFFFFF);
					binding.imageviewRemove.setImageResource(R.drawable.close);
					binding.textviewSeries.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewGenres.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linearShadow.setBackgroundResource(R.drawable.simar_shadow_black);
				} else {
					binding.textviewSeries.setTextColor(0xFF000000);
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewGenres.setTextColor(0xFF000000);
					binding.imageviewRemove.setImageResource(R.drawable.closeb);
					binding.textviewSeries.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewGenres.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linearShadow.setBackgroundResource(R.drawable.simar_shadow_white);
				}
			}
			if (_data.get((int)_position).containsKey("Title")) {
				if (_data.get((int) _position).get("Title").toString().equals("n/a")) binding.textviewTitle.setText("n/a"); else binding.textviewTitle.setText(_data.get((int) _position).get("Title").toString());
			} else {
				binding.textviewTitle.setText("n/a");
			}
			if (_data.get((int)_position).containsKey("Genres")) {
				if (_data.get((int) _position).get("Genres").toString().equals("n/a")) binding.textviewGenres.setText("n/a"); else binding.textviewGenres.setText(_data.get((int) _position).get("Genres").toString());
			} else {
				binding.textviewGenres.setText("n/a");
			}
			if (_data.get((int) _position).get("Poster").toString().equals("n/a")) {
				binding.imageviewPoster.setImageResource(R.drawable.logogray);
			} else {
				if (_data.get((int)_position).containsKey("Seasons")) {
					_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString()));
				} else {
					if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Poster").toString());
				}
			}
			if (_data.get((int)_position).containsKey("Seasons")) {
				binding.textviewSeries.setVisibility(View.VISIBLE);
				binding.textviewSeries.setText("S".concat(new DecimalFormat("00").format(Double.parseDouble(_data.get((int) _position).get("selectedSeason").toString())).concat("  ".concat("E".concat(new DecimalFormat("00").format(Double.parseDouble(_data.get((int) _position).get("selectedEpisode").toString())))))));
			} else {
				binding.textviewSeries.setVisibility(View.GONE);
			}
			if (_data.get((int)_position).containsKey("Duration")) {
				binding.seekbarProgress.setMax((int)Double.parseDouble(_data.get((int) _position).get("Duration").toString()));
				binding.seekbarProgress.setProgress((int) Double.parseDouble(_data.get((int) _position).get("CurrentPosition").toString()));
			} else {
				binding.seekbarProgress.setMax((int)100);
				binding.seekbarProgress.setProgress(40);
			}
			binding.seekbarProgress.setEnabled(false);
			binding.linearBase.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					binding.linearBase.startAnimation(fade_in);
					if (_data.get((int)_position).containsKey("Seasons")) {
						try {
							intent.setClass(getContext().getApplicationContext(), SeriesViewActivity.class);
							Activity_Switch.edit().putString("Resume", "true").commit();
							Activity_Switch.edit().putString("Series_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
							startActivity(intent);
						} catch (Exception e) {
							SketchwareUtil.showMessage(getContext().getApplicationContext(), "Please try again!");
						}
					} else {
						try {
							intent.setClass(getContext().getApplicationContext(), MoviesViewActivity.class);
							Activity_Switch.edit().putString("Resume", "true").commit();
							Activity_Switch.edit().putString("Movies_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
							startActivity(intent);
						} catch (Exception e) {
							SketchwareUtil.showMessage(getContext().getApplicationContext(), "Please try again!");
						}
					}
				}
			});
			binding.imageviewRemove.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					binding.imageviewRemove.startAnimation(fade_in);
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
						binding.textviewMessage.setText("Do you really want to delete this from history?");
						binding.textviewMessage.setTextColor(0xFFFFFFFF);
						binding.textviewMessage.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
						binding.materialbutton1.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
						binding.materialbutton2.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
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
								resume_Listmap.remove((int)(_position));
								if (resume_Listmap.size() > 0) {
									Collections.reverse(resume_Listmap);
									Resume_Play.edit().putString("Resume", new Gson().toJson(resume_Listmap)).commit();
									Collections.reverse(resume_Listmap);
									recyclerview_resume.getAdapter().notifyDataSetChanged();
									binding.linearResume.setVisibility(View.VISIBLE);
								} else {
									binding.linearResume.setVisibility(View.GONE);
								}
								bottomSheetDialog.dismiss();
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
						binding.textviewMessage.setText("Do you really want to delete this from history?");
						binding.textviewMessage.setTextColor(0xFF000000);
						binding.textviewMessage.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 1);
						binding.materialbutton1.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
						binding.materialbutton2.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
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
								resume_Listmap.remove((int)(_position));
								if (resume_Listmap.size() > 0) {
									Collections.reverse(resume_Listmap);
									Resume_Play.edit().putString("Resume", new Gson().toJson(resume_Listmap)).commit();
									Collections.reverse(resume_Listmap);
									recyclerview_resume.getAdapter().notifyDataSetChanged();
									binding.linearResume.setVisibility(View.VISIBLE);
								} else {
									binding.linearResume.setVisibility(View.GONE);
								}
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
	
	public class RecyclerviewTopratedAdapter extends RecyclerView.Adapter<RecyclerviewTopratedAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewTopratedAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getActivity().getLayoutInflater();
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
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				}
			} else {
				int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
				
				if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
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
			if (_data.get((int)_position).containsKey("Genres")) {
				if (_data.get((int) _position).get("Genres").toString().equals("n/a")) binding.textviewOverview.setText("n/a"); else binding.textviewOverview.setText(_data.get((int) _position).get("Genres").toString());
			} else {
				binding.textviewOverview.setText("n/a");
			}
			if (_data.get((int) _position).get("Poster").toString().equals("n/a")) {
				binding.imageviewPoster.setImageResource(R.drawable.logogray);
			} else {
				if (_data.get((int)_position).containsKey("Seasons")) {
					_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString()));
				} else {
					if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Poster").toString());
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
	
	public class RecyclerviewTvshowsAdapter extends RecyclerView.Adapter<RecyclerviewTvshowsAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewTvshowsAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getActivity().getLayoutInflater();
			View _v = _inflater.inflate(R.layout.tv_series, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			TvSeriesBinding binding = TvSeriesBinding.bind(_view);
			
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_view.setLayoutParams(_lp);
			if (AppTheme.contains("AppTheme")) {
				if (AppTheme.getString("AppTheme", "").equals("True")) {
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				}
			} else {
				int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
				
				if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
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
			if (_data.get((int)_position).containsKey("Genres")) {
				if (_data.get((int) _position).get("Genres").toString().equals("n/a")) binding.textviewOverview.setText("n/a"); else binding.textviewOverview.setText(_data.get((int) _position).get("Genres").toString());
			} else {
				binding.textviewOverview.setText("n/a");
			}
			if (_data.get((int)_position).containsKey("Poster")) {
				if (_data.get((int) _position).get("Poster").toString().equals("n/a")) {
					if (_data.get((int)_position).containsKey("Backdrop")) {
						if (_data.get((int) _position).get("Backdrop").toString().equals("n/a")) binding.imageviewPoster.setImageResource(R.drawable.logogray); else _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Backdrop").toString()));
					} else {
						binding.imageviewPoster.setImageResource(R.drawable.logogray);
					}
				} else {
					_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString()));
				}
			} else {
				if (_data.get((int)_position).containsKey("Backdrop")) {
					if (_data.get((int) _position).get("Backdrop").toString().equals("n/a")) binding.imageviewPoster.setImageResource(R.drawable.logogray); else _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Backdrop").toString()));
				} else {
					binding.imageviewPoster.setImageResource(R.drawable.logogray);
				}
			}
			binding.linearBase.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					_clickAnimation(binding.linearBase);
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
						SketchwareUtil.showMessage(getContext().getApplicationContext(), e.getMessage());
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
	
	public class RecyclerviewNewreleasesAdapter extends RecyclerView.Adapter<RecyclerviewNewreleasesAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewNewreleasesAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getActivity().getLayoutInflater();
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
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				}
			} else {
				int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
				
				if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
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
			if (_data.get((int)_position).containsKey("Genres")) {
				if (_data.get((int) _position).get("Genres").toString().equals("n/a")) binding.textviewOverview.setText("n/a"); else binding.textviewOverview.setText(_data.get((int) _position).get("Genres").toString());
			} else {
				binding.textviewOverview.setText("n/a");
			}
			if (_data.get((int) _position).get("Poster").toString().equals("n/a")) {
				binding.imageviewPoster.setImageResource(R.drawable.logogray);
			} else {
				if (_data.get((int)_position).containsKey("Seasons")) {
					_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString()));
				} else {
					if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Poster").toString());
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
	
	public class RecyclerviewNewlyaddedAdapter extends RecyclerView.Adapter<RecyclerviewNewlyaddedAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewNewlyaddedAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getActivity().getLayoutInflater();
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
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				}
			} else {
				int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
				
				if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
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
			if (_data.get((int)_position).containsKey("Genres")) {
				if (_data.get((int) _position).get("Genres").toString().equals("n/a")) binding.textviewOverview.setText("n/a"); else binding.textviewOverview.setText(_data.get((int) _position).get("Genres").toString());
			} else {
				binding.textviewOverview.setText("n/a");
			}
			if (_data.get((int) _position).get("Poster").toString().equals("n/a")) {
				binding.imageviewPoster.setImageResource(R.drawable.logogray);
			} else {
				if (_data.get((int)_position).containsKey("Seasons")) {
					_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString()));
				} else {
					if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Poster").toString());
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
	
	public class RecyclerviewBecauseyouwatchedAdapter extends RecyclerView.Adapter<RecyclerviewBecauseyouwatchedAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerviewBecauseyouwatchedAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getActivity().getLayoutInflater();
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
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				}
			} else {
				int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
				
				if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
					binding.textviewTitle.setTextColor(0xFFFFFFFF);
					binding.textviewOverview.setTextColor(0xFFFFFFFF);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
				} else {
					binding.textviewTitle.setTextColor(0xFF000000);
					binding.textviewOverview.setTextColor(0xFF000000);
					binding.textviewRating.setTextColor(0xFFFFFFFF);
					binding.textviewTitle.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
					binding.textviewOverview.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.textviewRating.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/font_st.ttf"), 0);
					binding.linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFF71B24));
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
			if (_data.get((int)_position).containsKey("Genres")) {
				if (_data.get((int) _position).get("Genres").toString().equals("n/a")) binding.textviewOverview.setText("n/a"); else binding.textviewOverview.setText(_data.get((int) _position).get("Genres").toString());
			} else {
				binding.textviewOverview.setText("n/a");
			}
			if (_data.get((int) _position).get("Poster").toString().equals("n/a")) {
				binding.imageviewPoster.setImageResource(R.drawable.logogray);
			} else {
				if (_data.get((int)_position).containsKey("Seasons")) {
					_ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString()));
				} else {
					if (_data.get((int) _position).get("Type").toString().equals("TMDB")) _ImageView_Loading(binding.imageviewPoster, 15, 80, imageQuality.concat(_data.get((int) _position).get("Poster").toString())); else _ImageView_Loading(binding.imageviewPoster, 15, 80, _data.get((int) _position).get("Poster").toString());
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