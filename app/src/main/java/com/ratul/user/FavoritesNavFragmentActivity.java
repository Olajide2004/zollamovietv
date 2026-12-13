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
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener;
import com.bumptech.glide.Glide;
import com.downloader.*;
import com.google.firebase.FirebaseApp;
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

public class FavoritesNavFragmentActivity extends Fragment {
	
	private Timer _timer = new Timer();
	
	private FavoritesNavFragmentBinding binding;
	private boolean type = false;
	private boolean refresh = false;
	private String imageQuality = "";
	private String TextFormat = "";
	private double displayWidth = 0;
	private HashMap<String, Object> map = new HashMap<>();
	private double n = 0;
	private double clickSounds = 0;
	private String movies_Data = "";
	
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> list_movies = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> list_series = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> favorites_movies_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> resume_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> favorites_series_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> favourite_list = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> search_Listmap = new ArrayList<>();
	
	private SharedPreferences Display;
	private SharedPreferences Favorites;
	private Intent intent = new Intent();
	private SharedPreferences Activity_Switch;
	private SharedPreferences Quality;
	private SharedPreferences Resume_Play;
	private SharedPreferences AppTheme;
	private SoundPool soundNum;
	private SharedPreferences ClickSound;
	private TimerTask t;
	
	@Override
	public View onCreateView(LayoutInflater _inflater, ViewGroup _container, Bundle _savedInstanceState) {
		binding = FavoritesNavFragmentBinding.inflate(_inflater, _container, false);
		initialize(_savedInstanceState, binding.getRoot());
		FirebaseApp.initializeApp(getContext());
		initializeLogic();
		return binding.getRoot();
	}
	
	private void initialize(Bundle _savedInstanceState, View _view) {
		Display = getContext().getSharedPreferences("Display", Activity.MODE_PRIVATE);
		Favorites = getContext().getSharedPreferences("Favorites", Activity.MODE_PRIVATE);
		Activity_Switch = getContext().getSharedPreferences("Activity_Switch", Activity.MODE_PRIVATE);
		Quality = getContext().getSharedPreferences("Quality", Activity.MODE_PRIVATE);
		Resume_Play = getContext().getSharedPreferences("Resume_Play", Activity.MODE_PRIVATE);
		AppTheme = getContext().getSharedPreferences("AppTheme", Activity.MODE_PRIVATE);
		ClickSound = getContext().getSharedPreferences("ClickSound", Activity.MODE_PRIVATE);
		
		binding.edittextSearch.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				if (_charSeq.equals("")) {
					if (Favorites.contains("List")) {
						favourite_list = new Gson().fromJson(Favorites.getString("List", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
						binding.recyclerview1.setAdapter(new Recyclerview1Adapter(favourite_list));
						if (favourite_list.size() > 0) {
							binding.linear7.setVisibility(View.GONE);
							binding.recyclerview1.setVisibility(View.VISIBLE);
						} else {
							binding.linear7.setVisibility(View.VISIBLE);
							binding.recyclerview1.setVisibility(View.GONE);
						}
					} else {
						favourite_list = new Gson().fromJson("[]", new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
						binding.linear7.setVisibility(View.VISIBLE);
						binding.recyclerview1.setVisibility(View.GONE);
					}
				}
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
	}
	
	private void initializeLogic() {
		_UI();
		_removeScollBar(binding.recyclerview1);
		swiperefreshlayout1.setColorSchemeColors(Color.parseColor("#FFF71B24")); // Red color using hex code
		binding.swiperefreshlayout1.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
			@Override
			public void onRefresh() {
				binding.swiperefreshlayout1.setRefreshing(false);
				if (Favorites.contains("List")) {
					favourite_list = new Gson().fromJson(Favorites.getString("List", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
					binding.recyclerview1.setAdapter(new Recyclerview1Adapter(favourite_list));
					if (favourite_list.size() > 0) {
						binding.linear7.setVisibility(View.GONE);
						binding.recyclerview1.setVisibility(View.VISIBLE);
					} else {
						binding.linear7.setVisibility(View.VISIBLE);
						binding.recyclerview1.setVisibility(View.GONE);
					}
				} else {
					favourite_list = new Gson().fromJson("[]", new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
					binding.linear7.setVisibility(View.VISIBLE);
					binding.recyclerview1.setVisibility(View.GONE);
				}
			}
		});
		if (Resume_Play.contains("Resume")) {
			resume_Listmap = new Gson().fromJson(Resume_Play.getString("Resume", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
		} else {
			//Do Nothing
		}
		if (Quality.contains("Quality")) {
			if (Quality.getString("Quality", "").equals("https://image.tmdb.org/t/p/original")) imageQuality = Quality.getString("Quality", ""); else imageQuality = Quality.getString("Quality", "");
		} else {
			imageQuality = "https://image.tmdb.org/t/p/w500";
		}
		linear_search.setTransitionName("Search");
		binding.linear7.setVisibility(View.GONE);
		binding.progressbar1.setVisibility(View.GONE);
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
		if (Favorites.contains("List")) {
			favourite_list = new Gson().fromJson(Favorites.getString("List", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
			binding.recyclerview1.setAdapter(new Recyclerview1Adapter(favourite_list));
			if (favourite_list.size() > 0) {
				binding.linear7.setVisibility(View.GONE);
				binding.recyclerview1.setVisibility(View.VISIBLE);
			} else {
				binding.linear7.setVisibility(View.VISIBLE);
				binding.recyclerview1.setVisibility(View.GONE);
			}
		} else {
			favourite_list = new Gson().fromJson("[]", new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
			binding.linear7.setVisibility(View.VISIBLE);
			binding.recyclerview1.setVisibility(View.GONE);
		}
		soundNum = new SoundPool((int)(1), AudioManager.STREAM_MUSIC, 0);
		clickSounds = soundNum.load(getContext().getApplicationContext(), R.raw.click, 1);;
	}
	
	@Override
	public void onResume() {
		super.onResume();
		if (Favorites.contains("List")) {
			favourite_list = new Gson().fromJson(Favorites.getString("List", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
			binding.recyclerview1.setAdapter(new Recyclerview1Adapter(favourite_list));
			if (favourite_list.size() > 0) {
				binding.linear7.setVisibility(View.GONE);
				binding.recyclerview1.setVisibility(View.VISIBLE);
			} else {
				binding.linear7.setVisibility(View.VISIBLE);
				binding.recyclerview1.setVisibility(View.GONE);
			}
		} else {
			favourite_list = new Gson().fromJson("[]", new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
			binding.linear7.setVisibility(View.VISIBLE);
			binding.recyclerview1.setVisibility(View.GONE);
		}
	}
	public void _UI() {
		binding.textview2.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 1);
		binding.edittextSearch.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 0);
		binding.textview5.setTypeface(Typeface.createFromAsset(getContext().getAssets(),"fonts/good_font.ttf"), 0);
		type = true;
		binding.recyclerview1.setLayoutManager(new LinearLayoutManager(getContext()));
		if (AppTheme.contains("AppTheme")) {
			if (AppTheme.getString("AppTheme", "").equals("True")) {
				binding.linearBase.setBackgroundColor(0xFFFFFFFF);
				binding.textview2.setTextColor(0xFF000000);
				binding.edittextSearch.setTextColor(0xFF888888);
				binding.textview5.setTextColor(0xFF000000);
				binding.linearFavourites.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearSearch.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.imageview2.setImageResource(R.drawable.saveb);
			} else {
				binding.linearBase.setBackgroundColor(0xFF111111);
				binding.textview2.setTextColor(0xFFFFFFFF);
				binding.edittextSearch.setTextColor(0xFFFFFFFF);
				binding.textview5.setTextColor(0xFFFFFFFF);
				binding.linearFavourites.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearSearch.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.imageview2.setImageResource(R.drawable.fav);
			}
		} else {
			int nightModeMask = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
			
			if (nightModeMask == android.content.res.Configuration.UI_MODE_NIGHT_YES) {		
				binding.linearBase.setBackgroundColor(0xFF111111);
				binding.textview2.setTextColor(0xFFFFFFFF);
				binding.edittextSearch.setTextColor(0xFFFFFFFF);
				binding.textview5.setTextColor(0xFFFFFFFF);
				binding.linearFavourites.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.linearSearch.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
				binding.imageview2.setImageResource(R.drawable.fav);
			} else {
				binding.linearBase.setBackgroundColor(0xFFFFFFFF);
				binding.textview2.setTextColor(0xFF000000);
				binding.edittextSearch.setTextColor(0xFF888888);
				binding.textview5.setTextColor(0xFF000000);
				binding.linearFavourites.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.linearSearch.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEEEEEE));
				binding.imageview2.setImageResource(R.drawable.saveb);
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
	
	
	public void _removeScollBar(final View _view) {
		_view.setVerticalScrollBarEnabled(false); _view.setHorizontalScrollBarEnabled(false);
	}
	
	
	public void _TransitionManager(final View _view, final double _duration) {
		LinearLayout viewgroup =(LinearLayout) _view;
		
		android.transition.AutoTransition autoTransition = new android.transition.AutoTransition(); autoTransition.setDuration((long)_duration); android.transition.TransitionManager.beginDelayedTransition(viewgroup, autoTransition);
	}
	
	
	public void _Result(final String _Str) {
		if (_Str.equals("")) {
			SketchwareUtil.hideKeyboard(getContext().getApplicationContext());
		} else {
			try {
				search_Listmap = new Gson().fromJson(Favorites.getString("List", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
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
				binding.linear7.setVisibility(View.GONE);
				binding.progressbar1.setVisibility(View.VISIBLE);
				binding.recyclerview1.setVisibility(View.GONE);
				t = new TimerTask() {
					@Override
					public void run() {
						if (!isAdded()) return;
						requireActivity().runOnUiThread(() -> {
							SketchwareUtil.hideKeyboard(getContext().getApplicationContext());
							if (search_Listmap.size() > 0) {
								binding.linear7.setVisibility(View.GONE);
								binding.progressbar1.setVisibility(View.GONE);
								binding.recyclerview1.setVisibility(View.VISIBLE);
							} else {
								binding.linear7.setVisibility(View.VISIBLE);
								binding.progressbar1.setVisibility(View.GONE);
								binding.recyclerview1.setVisibility(View.GONE);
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
}