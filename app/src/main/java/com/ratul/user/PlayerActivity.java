package com.ratul.user;

import android.Manifest;
import android.animation.*;
import android.animation.ObjectAnimator;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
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
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.*;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ListView;
import androidx.annotation.*;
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
import androidx.recyclerview.widget.*;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.bumptech.glide.Glide;
import com.downloader.*;
import com.google.firebase.FirebaseApp;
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
import androidx.media3.ui.PlayerView;
import androidx.media3.common.*;
import androidx.media3.common.audio.*;
import androidx.media3.common.text.*;
import androidx.media3.container.*;
import androidx.media3.database.*;
import androidx.media3.common.text.*;
import androidx.media3.datasource.*;
import androidx.media3.decoder.*;
import androidx.media3.extractor.*;
import androidx.media3.exoplayer.*;
import androidx.media3.exoplayer.source.*;
import androidx.media3.exoplayer.dash.*;
import androidx.media3.ui.*;
import androidx.media3.common.util.*;
import androidx.media3.exoplayer.hls.*;
//DownloadManager
import android.app.DownloadManager;
//Gson
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonElement;

public class PlayerActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	
	private PlayerBinding binding;
	private ExoPlayer player;
	private TrackSelectionParameters trackSelectionParameters;
	private String subtitleURL = "";
	private String videoURL = "";
	private boolean isShowingTrackSelectionDialog = false;
	private double Current_progress = 0;
	private double zoom = 0;
	private String Player_Type = "";
	private double Season_Num = 0;
	private double Episode_Num = 0;
	private boolean firstLoad = false;
	private boolean isBuffering = false;
	private boolean isPIP = false;
	private MediaItem mediaItem;
	private String OpenSub_ApiKey = "";
	private HashMap<String, Object> Header = new HashMap<>();
	private String tmdbID = "";
	private String movieName = "";
	private String movieYear = "";
	private String fileData = "";
	private HashMap<String, Object> Body = new HashMap<>();
	private HashMap<String, Object> linkResponse = new HashMap<>();
	private HashMap<String, Object> moviesMap = new HashMap<>();
	private boolean resume_Check = false;
	private double resume_Position = 0;
	private double resumePosition = 0;
	private boolean resume_Play = false;
	private double selectedSeason = 0;
	private double selectedEpisode = 0;
	
	private ArrayList<HashMap<String, Object>> episodes_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> subtitle_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> filesListmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> resumeListmap = new ArrayList<>();
	
	private ObjectAnimator UI_Hide = new ObjectAnimator();
	private TimerTask Controls;
	private TimerTask Skip_Sec;
	private TimerTask Zoom;
	private SharedPreferences Player_Switch;
	private RequestNetwork Get_Subtitles;
	private RequestNetwork.RequestListener _Get_Subtitles_request_listener;
	private RequestNetwork Get_Links;
	private RequestNetwork.RequestListener _Get_Links_request_listener;
	private SharedPreferences Resume_Play;
	private SharedPreferences Activity_Switch;
	private TimerTask resume;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = PlayerBinding.inflate(getLayoutInflater());
		setContentView(binding.getRoot());
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.READ_EXTERNAL_STORAGE}, 1000);} else {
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
		Player_Switch = getSharedPreferences("Player_Switch", Activity.MODE_PRIVATE);
		Get_Subtitles = new RequestNetwork(this);
		Get_Links = new RequestNetwork(this);
		Resume_Play = getSharedPreferences("Resume_Play", Activity.MODE_PRIVATE);
		Activity_Switch = getSharedPreferences("Activity_Switch", Activity.MODE_PRIVATE);
		
		binding.linearEpisodes.setOnClickListener(_v -> {
			if (binding.linearEpisodes.getVisibility() == View.VISIBLE) binding.linearEpisodes.setVisibility(View.INVISIBLE);
		});
		
		binding.linearSubtitleMain.setOnClickListener(_v -> {
			if (binding.linearSubtitleMain.getVisibility() == View.VISIBLE) binding.linearSubtitleMain.setVisibility(View.GONE);
		});
		
		binding.imageviewBack.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			binding.imageviewBack.startAnimation(fade_in);
			if (player.getCurrentPosition() > 300000) {
				if (Player_Type.equals("Movies")) {
					moviesMap = new Gson().fromJson(Activity_Switch.getString("Movies_Map", ""), new TypeToken<HashMap<String, Object>>(){}.getType());
					moviesMap.put("Duration", player.getDuration());
					moviesMap.put("CurrentPosition", player.getCurrentPosition());
					if (resume_Check) { 
						// Remove the movie from resume played, then add it back
						
						for (int i = 0; i < resumeListmap.size(); i++) {
							if (moviesMap.get("Title").toString().equals(resumeListmap.get(i).get("Title").toString())) {
								resumeListmap.remove(i);
								break;
							}
						}
						
						resumeListmap.add(moviesMap);
						
						// Save the updated list to SharedPreferences
						Resume_Play.edit().putString("Resume", new Gson().toJson(resumeListmap)).commit();
						
					} else {
						// Add the movie to resume played
						resumeListmap.add(moviesMap);
						
						// Save the updated list to SharedPreferences
						Resume_Play.edit().putString("Resume", new Gson().toJson(resumeListmap)).commit();
					}
					finish();
				} else {
					moviesMap = new Gson().fromJson(Activity_Switch.getString("Series_Map", ""), new TypeToken<HashMap<String, Object>>(){}.getType());
					moviesMap.put("Duration", player.getDuration());
					moviesMap.put("CurrentPosition", player.getCurrentPosition());
					moviesMap.put("selectedEpisode", String.valueOf((long)(Episode_Num)));
					moviesMap.put("selectedSeason", String.valueOf((long)(Season_Num)));
					moviesMap.put("Link", videoURL);
					if (resume_Check) { 
						// Remove the movie from resume played, then add it back
						
						for (int i = 0; i < resumeListmap.size(); i++) {
							if (moviesMap.get("Title").toString().equals(resumeListmap.get(i).get("Title").toString())) {
								resumeListmap.remove(i);
								break;
							}
						}
						
						resumeListmap.add(moviesMap);
						
						// Save the updated list to SharedPreferences
						Resume_Play.edit().putString("Resume", new Gson().toJson(resumeListmap)).commit();
						
					} else {
						// Add the movie to resume played
						resumeListmap.add(moviesMap);
						
						// Save the updated list to SharedPreferences
						Resume_Play.edit().putString("Resume", new Gson().toJson(resumeListmap)).commit();
					}
					finish();
				}
			} else {
				finish();
			}
		});
		
		binding.imageviewBackwards.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			binding.imageviewBackwards.startAnimation(fade_in);
			long currentPosition = player.getCurrentPosition();
			player.seekTo(currentPosition - 10000);
			binding.textviewBackward10.setVisibility(View.VISIBLE);
			Skip_Sec = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(() -> binding.textviewBackward10.setVisibility(View.INVISIBLE));
				}
			};
			_timer.schedule(Skip_Sec, 300);
		});
		
		binding.imageviewPlayPause.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			binding.imageviewPlayPause.startAnimation(fade_in);
			if (SketchwareUtil.isConnected(getApplicationContext())) {
				if (player.isPlaying()) {
					binding.imageviewPlayPause.setImageResource(R.drawable.play);
					
					player.setPlayWhenReady(false);
				}else{
					binding.imageviewPlayPause.setImageResource(R.drawable.pause);
					player.play();
				}
			} else {
				SketchwareUtil.showMessage(getApplicationContext(), "Internet connection lost");
			}
		});
		
		binding.imageviewForward.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			binding.imageviewForward.startAnimation(fade_in);
			long currentPosition = player.getCurrentPosition();
			player.seekTo(currentPosition + 10000);
			binding.textviewForward10.setVisibility(View.VISIBLE);
			Skip_Sec = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(() -> binding.textviewForward10.setVisibility(View.INVISIBLE));
				}
			};
			_timer.schedule(Skip_Sec, 300);
		});
		
		binding.seekbarProgress.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
			@Override
			public void onProgressChanged(SeekBar _param1, int _param2, boolean _param3) {
				final int _progressValue = _param2;
				Current_progress = _progressValue;
			}
			
			@Override
			public void onStartTrackingTouch(SeekBar _param1) {
				
			}
			
			@Override
			public void onStopTrackingTouch(SeekBar _param2) {
				player.seekTo((int)Current_progress);
			}
		});
		
		binding.imageviewPip.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			binding.imageviewPip.startAnimation(fade_in);
			isPIP = true;
			if (android.os.Build.VERSION.SDK_INT >= 26) {
				//Trigger PiP mode
				try {
					Rational rational = new Rational(playerView.getWidth(), playerView.getHeight());
					
					PictureInPictureParams mParams =
					new PictureInPictureParams.Builder()
					.setAspectRatio(rational)
					.build();
					
					enterPictureInPictureMode(mParams);
				} catch (IllegalStateException e) {
					e.printStackTrace();
				}
			} else {
				SketchwareUtil.showMessage(getApplicationContext(), "Background player is not supported on your device");
			}
		});
		
		binding.imageviewResize.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			binding.imageviewResize.startAnimation(fade_in);
			zoom++;
			binding.textviewZoom.setVisibility(View.VISIBLE);
			Zoom = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(() -> {
						binding.textviewZoom.setVisibility(View.INVISIBLE);
						if (Zoom != null) {
							try { Zoom.cancel(); } catch (Exception ignored) {}
						}
					});
				}
			};
			_timer.schedule(Zoom, 1000);
			if (zoom == 1) {
				binding.playerView.setResizeMode(AspectRatioFrameLayout.RESIZE_MODE_FILL);
				binding.textviewZoom.setText("FILL");
			}
			if (zoom == 2) {
				binding.playerView.setResizeMode(AspectRatioFrameLayout.RESIZE_MODE_FIXED_HEIGHT);
				binding.textviewZoom.setText("FIXED HEIGHT");
			}
			if (zoom == 3) {
				binding.playerView.setResizeMode(AspectRatioFrameLayout.RESIZE_MODE_ZOOM);
				binding.textviewZoom.setText("ZOOM");
			}
			if (zoom == 4) {
				zoom = 1;
				binding.playerView.setResizeMode(AspectRatioFrameLayout.RESIZE_MODE_FIT);
				binding.textviewZoom.setText("FIT TO SCREEN");
			}
		});
		
		binding.imageviewEpisodes.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			binding.imageviewEpisodes.startAnimation(fade_in);
			if (binding.linearEpisodes.getVisibility() == View.VISIBLE) binding.linearEpisodes.setVisibility(View.INVISIBLE); else binding.linearEpisodes.setVisibility(View.VISIBLE);
		});
		
		binding.imageviewSubtitles.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			binding.imageviewSubtitles.startAnimation(fade_in);
			if (binding.linearSubtitleMain.getVisibility() == View.VISIBLE) binding.linearSubtitleMain.setVisibility(View.GONE); else binding.linearSubtitleMain.setVisibility(View.VISIBLE);
		});
		
		binding.imageviewTrackSelector.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			binding.imageviewTrackSelector.startAnimation(fade_in);
			isShowingTrackSelectionDialog = true;
			TrackSelectionDialog trackSelectionDialog =
			TrackSelectionDialog.createForPlayer(
			player,
			/* onDismissListener= */ dismissedDialog -> isShowingTrackSelectionDialog = false);
			trackSelectionDialog.show(getSupportFragmentManager(), /* tag= */ null);
		});
		
		binding.imageviewNext.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			binding.imageviewNext.startAnimation(fade_in);
			try {
				if (episodes_Listmap.get((int)Episode_Num).containsKey("link")) {
					try {
						Header = new HashMap<>();
						Header.put("Content-Type", "application/json");
						Header.put("Api-Key", OpenSub_ApiKey);
						Header.put("User-Agent", "Media Player 1.0.0");
						Get_Subtitles.setHeaders(Header);
						Get_Subtitles.startRequestNetwork(RequestNetworkController.GET, "https://api.opensubtitles.com/api/v1/subtitles?tmdb_id=".concat(tmdbID.concat("&languages=".concat("en".concat("&season_number=".concat(String.valueOf((long)(Season_Num)).concat("&episode_number=".concat(String.valueOf((long)(Episode_Num + 1))))))))), "", _Get_Subtitles_request_listener);
						moviesMap = new Gson().fromJson(Activity_Switch.getString("Series_Map", ""), new TypeToken<HashMap<String, Object>>(){}.getType());
						resumeListmap.clear();
						if (Resume_Play.contains("Resume")) {
							resumeListmap = new Gson().fromJson(Resume_Play.getString("Resume", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
							movieName = moviesMap.get("Title").toString();
							boolean itemFound = false;
							for (HashMap<String, Object> item : resumeListmap) {
								if (movieName != null && movieName.equals(item.get("Title").toString())) {
									String movieSeason = item.get("selectedSeason").toString();
									String movieEpisode = item.get("selectedEpisode").toString();
									if (movieSeason.equals(String.valueOf((int)Season_Num)) && movieEpisode.equals(String.valueOf((int)(Episode_Num + 1)))) {
										resume_Position = resumeListmap.indexOf(item);
										resumePosition = Double.parseDouble(item.get("CurrentPosition").toString());
										resume_Check = true;
										resume_Play = true;
										itemFound = true;
										break;
									} else {
										resume_Check = true;
										resume_Play = false;
										itemFound = true;
										break;
									}
								} else {
									resume_Check = false;
									resume_Play = false;
								}
							}
						} else {
							resume_Check = false;
							resume_Play = false;
						}
						binding.linearQuickButtons.setVisibility(View.INVISIBLE);
						videoURL = episodes_Listmap.get((int) Episode_Num).get("link").toString();
						subtitleURL = "";
						Episode_Num++;
						binding.textviewTitle.setText(Uri.parse(videoURL).getLastPathSegment());
						
						Uri assetVideoUri = Uri.parse(videoURL);
						mediaItem = new MediaItem.Builder()
						.setUri(assetVideoUri)  
						.build();
						
						binding.playerView.setPlayer(player);
						
						player.setTrackSelectionParameters(trackSelectionParameters);
						player.setMediaItem(mediaItem);
						player.prepare();
						player.play();
						binding.imageviewPlayPause.setImageResource(R.drawable.pause);
						firstLoad = true;
						isBuffering = true;
					} catch (Exception e) {
						binding.linearControls.setVisibility(View.VISIBLE);
						SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
					}
				} else {
					SketchwareUtil.showMessage(getApplicationContext(), "Last Episode Of This Season");
				}
			} catch (Exception e) {
				SketchwareUtil.showMessage(getApplicationContext(), "Last Episode Of This Season");
			}
		});
		
		binding.materialbuttonStartover.setOnClickListener(_v -> {
			player.seekTo((int)0);
			binding.linearResumeStarted.setVisibility(View.INVISIBLE);
		});
		
		binding.listviewSubtitles.setOnItemClickListener(new AdapterView.OnItemClickListener() {
			@Override
			public void onItemClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				try {
					fileData = (new Gson()).toJson(subtitle_Listmap.get((int)_position).get("files"), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
					filesListmap = new Gson().fromJson(fileData, new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
					Header = new HashMap<>();
					Header.put("Accept", "application/json");
					Header.put("Content-Type", "application/json");
					Header.put("Api-Key", "PCtfyRs7xKSc09V5TEfSmKG7eyeTzclJ");
					Header.put("User-Agent", "Media Player 1.0.0");
					Body = new HashMap<>();
					Body.put("file_id", filesListmap.get(0).get("file_id").toString());
					Get_Links.setHeaders(Header);
					Get_Links.setParams(Body, RequestNetworkController.REQUEST_BODY);
					Get_Links.startRequestNetwork(RequestNetworkController.POST, "https://api.opensubtitles.com/api/v1/download", "", _Get_Links_request_listener);
					SketchwareUtil.showMessage(getApplicationContext(), "Downloading Subtitles...");
				} catch (Exception e) {
					SketchwareUtil.showMessage(getApplicationContext(), "Try another subtitle!");
				}
			}
		});
		
		_Get_Subtitles_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				subtitle_Listmap.clear();
				Gson gson = new Gson();
				try {
					JsonObject jsonObject = JsonParser.parseString(_response).getAsJsonObject();
					JsonArray dataArray = jsonObject.getAsJsonArray("data");
					
					for (JsonElement dataElement : dataArray) {
						JsonObject dataObject = dataElement.getAsJsonObject();
						JsonObject attributesObject = dataObject.getAsJsonObject("attributes");
						
						HashMap<String, Object> attributesMap = gson.fromJson(attributesObject, HashMap.class);
						
						subtitle_Listmap.add(attributesMap);
					}
					SketchwareUtil.sortListMap(subtitle_Listmap, "ratings", false, false);
					binding.listviewSubtitles.setAdapter(new ListviewSubtitlesAdapter(subtitle_Listmap));
					((BaseAdapter)binding.listviewSubtitles.getAdapter()).notifyDataSetChanged();
					binding.imageviewSubtitles.setVisibility(View.VISIBLE);
					binding.textviewSubtitle.setVisibility(View.VISIBLE);
				} catch (Exception e) {
					binding.imageviewSubtitles.setVisibility(View.GONE);
					binding.textviewSubtitle.setVisibility(View.GONE);
					SketchwareUtil.showMessage(getApplicationContext(), _response);
				}
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_Get_Links_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				linkResponse = new Gson().fromJson(_response, new TypeToken<HashMap<String, Object>>(){}.getType());
				if (linkResponse.containsKey("link")) {
					subtitleURL = linkResponse.get("link").toString();
					// Create a Uri from the subtitle URL
					Uri newSubtitleUri = Uri.parse(subtitleURL); // Use the subtitle URL
					
					// Create new SubtitleConfiguration for SRT
					MediaItem.SubtitleConfiguration newSubtitleConfig = new MediaItem.SubtitleConfiguration.Builder(newSubtitleUri)
					.setMimeType(MimeTypes.APPLICATION_SUBRIP) // MIME type for SRT files
					.setLanguage("en") // Set the desired language (e.g., "en")
					.setSelectionFlags(C.SELECTION_FLAG_DEFAULT) // Ensure this track is selected by default
					.build();
					
					// Update the current media item with the new subtitle configurations
					MediaItem updatedMediaItem = mediaItem.buildUpon()
					.setSubtitleConfigurations(Collections.singletonList(newSubtitleConfig)) // Use the new subtitle config
					.build();
					
					// Set the updated media item back to the player without resetting the position
					player.setMediaItem(updatedMediaItem, /* resetPosition= */ false);
					
					
					TrackSelectionParameters trackSelectionParameters = player.getTrackSelectionParameters()
					.buildUpon()
					.setPreferredTextLanguage("en") // Set preferred text language
					.build();
					
					// Apply the new track selection parameters
					player.setTrackSelectionParameters(trackSelectionParameters);
					
					// Prepare the player to load the new subtitles
					player.prepare(); // Prepare to notify the player of the new subtitle configuration
					
					binding.linearSubtitleMain.setVisibility(View.INVISIBLE);
				} else {
					SketchwareUtil.showMessage(getApplicationContext(), "Try another subtitle!");
				}
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
	}
	
	private void initializeLogic() {
		_UI();
		//User Setup
		OpenSub_ApiKey = "PCtfyRs7xKSc09V5TEfSmKG7eyeTzclJ";
		Player_Type = getIntent().getStringExtra("Type");
		tmdbID = getIntent().getStringExtra("tmdbID");
		movieName = getIntent().getStringExtra("Name");
		movieYear = getIntent().getStringExtra("Year");
		videoURL = getIntent().getStringExtra("Link");
		subtitleURL = "";
		//Resume Check
		if (Player_Type.equals("Movies")) {
			moviesMap = new Gson().fromJson(Activity_Switch.getString("Movies_Map", ""), new TypeToken<HashMap<String, Object>>(){}.getType());
			resumeListmap.clear();
			if (Resume_Play.contains("Resume")) {
				resumeListmap = new Gson().fromJson(Resume_Play.getString("Resume", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
				movieName = moviesMap.get("Title").toString();
				boolean itemFound = false;
				for (HashMap<String, Object> item : resumeListmap) {
					if (movieName != null && movieName.equals(item.get("Title").toString())) {
						resume_Position = resumeListmap.indexOf(item);
						resumePosition = Double.parseDouble(item.get("CurrentPosition").toString());
						resume_Check = true;
						resume_Play = true;
						itemFound = true;
						break;
					} else {
						resume_Check = false;
						resume_Play = false;
					}
				}
			} else {
				resume_Check = false;
				resume_Play = false;
			}
		} else {
			moviesMap = new Gson().fromJson(Activity_Switch.getString("Series_Map", ""), new TypeToken<HashMap<String, Object>>(){}.getType());
			Season_Num = Double.parseDouble(getIntent().getStringExtra("Seasons"));
			Episode_Num = Double.parseDouble(getIntent().getStringExtra("Episodes"));
			resumeListmap.clear();
			if (Resume_Play.contains("Resume")) {
				resumeListmap = new Gson().fromJson(Resume_Play.getString("Resume", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
				movieName = moviesMap.get("Title").toString();
				boolean itemFound = false;
				for (HashMap<String, Object> item : resumeListmap) {
					if (movieName != null && movieName.equals(item.get("Title").toString())) {
						String movieSeason = item.get("selectedSeason").toString();
						String movieEpisode = item.get("selectedEpisode").toString();
						if (movieSeason.equals(String.valueOf((int)Season_Num)) && movieEpisode.equals(String.valueOf((int)Episode_Num))) {
							resume_Position = resumeListmap.indexOf(item);
							resumePosition = Double.parseDouble(item.get("CurrentPosition").toString());
							resume_Check = true;
							resume_Play = true;
							itemFound = true;
							break;
						} else {
							resume_Check = true;
							resume_Play = false;
							itemFound = true;
							break;
						}
					} else {
						resume_Check = false;
						resume_Play = false;
					}
				}
			} else {
				resume_Check = false;
				resume_Play = false;
			}
		}
		//Subtitles
		if (Player_Type.equals("Movies")) {
			imageview_Episodes.setVisibility(View.GONE);
			textview_Episodes.setVisibility(View.GONE);
			imageview_Next.setVisibility(View.GONE);
			textview_Next.setVisibility(View.GONE);
			linear_episodes.setVisibility(View.GONE);
			if (tmdbID.equals("n/a")) {
				Header = new HashMap<>();
				Header.put("Content-Type", "application/json");
				Header.put("Api-Key", OpenSub_ApiKey);
				Header.put("User-Agent", "Media Player 1.0.0");
				Get_Subtitles.setHeaders(Header);
				Get_Subtitles.startRequestNetwork(RequestNetworkController.GET, "https://api.opensubtitles.com/api/v1/subtitles?query=".concat(movieName.concat("&year=".concat(movieYear.concat("&languages=".concat("en"))))), "", _Get_Subtitles_request_listener);
			} else {
				Header = new HashMap<>();
				Header.put("Content-Type", "application/json");
				Header.put("Api-Key", OpenSub_ApiKey);
				Header.put("User-Agent", "Media Player 1.0.0");
				Get_Subtitles.setHeaders(Header);
				Get_Subtitles.startRequestNetwork(RequestNetworkController.GET, "https://api.opensubtitles.com/api/v1/subtitles?tmdb_id=".concat(tmdbID.concat("&languages=".concat("en"))), "", _Get_Subtitles_request_listener);
			}
		} else {
			//Episodes
			//Show All On Series
			episodes_Listmap = new Gson().fromJson(Player_Switch.getString("Episodes", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
			recyclerview_episodes.setAdapter(new Recyclerview_episodesAdapter(episodes_Listmap));
			Header = new HashMap<>();
			Header.put("Content-Type", "application/json");
			Header.put("Api-Key", OpenSub_ApiKey);
			Header.put("User-Agent", "Media Player 1.0.0");
			Get_Subtitles.setHeaders(Header);
			Get_Subtitles.startRequestNetwork(RequestNetworkController.GET, "https://api.opensubtitles.com/api/v1/subtitles?tmdb_id=".concat(tmdbID.concat("&languages=".concat("en".concat("&season_number=".concat(String.valueOf((long)(Season_Num)).concat("&episode_number=".concat(String.valueOf((long)(Episode_Num))))))))), "", _Get_Subtitles_request_listener);
		}
		//Player Setup
		try {
			trackSelectionParameters = TrackSelectionParameters.fromBundle(getIntent().getBundleExtra("track_selection_parameters"));
		} catch (Exception e) {
			trackSelectionParameters = new TrackSelectionParameters.Builder(/* context= */ this).build();
		}
		
		player = new ExoPlayer.Builder(this).build();
		playerView.setUseController(false);
		playerView.setShowBuffering(PlayerView.SHOW_BUFFERING_WHEN_PLAYING);
		setupNetworkCallback();
		try{
			videoURL = videoURL;
			subtitleURL = "";
			textview_Title.setText(Uri.parse(videoURL).getLastPathSegment());
			if (videoURL.contains(".m3u8")) {
				Uri hlsUri = Uri.parse(videoURL);
				
				DataSource.Factory dataSourceFactory = new DefaultHttpDataSource.Factory();
				
				HlsMediaSource hlsMediaSource = new HlsMediaSource.Factory(dataSourceFactory)
				.createMediaSource(MediaItem.fromUri(hlsUri));
				
				playerView.setPlayer(player);
				
				player.setTrackSelectionParameters(trackSelectionParameters);
				
				player.setMediaSource(hlsMediaSource);
				player.prepare();
				player.play();
			} else {
				
				Uri assetVideoUri = Uri.parse(videoURL);
				mediaItem = new MediaItem.Builder()
				.setUri(assetVideoUri)  
				.build();
				
				playerView.setPlayer(player);
				
				player.setTrackSelectionParameters(trackSelectionParameters);
				player.setMediaItem(mediaItem);
				player.prepare();
				player.play();
			}
			imageview_Play_Pause.setImageResource(R.drawable.pause);
			firstLoad = true;
			isBuffering = true;
			player.addListener(new Player.Listener() {
				@Override
				public void onPlaybackStateChanged(int playbackState) {
					if (playbackState == Player.STATE_IDLE) {
						//Do Nothing
					} else {
						//Do Nothing
					}
					if (playbackState == Player.STATE_BUFFERING) {
						isBuffering = true;
					} else {
						isBuffering = false;
					}
					if (playbackState == Player.STATE_READY) {
						long duration = player.getDuration();
						if (duration > 0) {
							seekbar_progress.setMax((int) player.getDuration());
							textview_Total_Duration.setText(formatTime(player.getDuration()));
						}
						seekbar_progress.setProgress((int) player.getCurrentPosition());
						long currentPosition = player.getCurrentPosition();
						textview_Current_Time.setText(formatTime(currentPosition));
						if (resume_Play) {
							resume_Play = false;
							player.seekTo((int)resumePosition);
							linear_Resume_Started.setVisibility(View.VISIBLE);
							resume = new TimerTask() {
								@Override
								public void run() {
									runOnUiThread(new Runnable() {
										@Override
										public void run() {
											linear_Resume_Started.setVisibility(View.INVISIBLE);
										}
									});
								}
							};
							_timer.schedule(resume, (int)(8000));
						}
						if (firstLoad) {
							firstLoad = false;
							linear_Quick_Buttons.setVisibility(View.VISIBLE);
							_Hide_UI();
						}
						startUpdatingSeekbar();
					} else {
						stopUpdatingSeekbar();
					}
					if (playbackState == Player.STATE_ENDED) {
						if (Player_Type.equals("Movies")) {
							if (player != null) {
								player.release();
								player = null;
							}
							finish();
						} else {
							try{
								if (episodes_Listmap.get((int)Episode_Num).containsKey("link")) {
									try{
										Header = new HashMap<>();
										Header.put("Content-Type", "application/json");
										Header.put("Api-Key", OpenSub_ApiKey);
										Header.put("User-Agent", "Media Player 1.0.0");
										Get_Subtitles.setHeaders(Header);
										Get_Subtitles.startRequestNetwork(RequestNetworkController.GET, "https://api.opensubtitles.com/api/v1/subtitles?tmdb_id=".concat(tmdbID.concat("&languages=".concat("en".concat("&season_number=".concat(String.valueOf((long)(Season_Num)).concat("&episode_number=".concat(String.valueOf((long)(Episode_Num + 1))))))))), "", _Get_Subtitles_request_listener);
										linear_Quick_Buttons.setVisibility(View.INVISIBLE);
										moviesMap = new Gson().fromJson(Activity_Switch.getString("Series_Map", ""), new TypeToken<HashMap<String, Object>>(){}.getType());
										resumeListmap.clear();
										if (Resume_Play.contains("Resume")) {
											resumeListmap = new Gson().fromJson(Resume_Play.getString("Resume", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
											movieName = moviesMap.get("Title").toString();
											boolean itemFound = false;
											for (HashMap<String, Object> item : resumeListmap) {
												if (movieName != null && movieName.equals(item.get("Title").toString())) {
													String movieSeason = item.get("selectedSeason").toString();
													String movieEpisode = item.get("selectedEpisode").toString();
													if (movieSeason.equals(String.valueOf((int)Season_Num)) && movieEpisode.equals(String.valueOf((int)(Episode_Num + 1)))) {
														resume_Position = resumeListmap.indexOf(item);
														resumePosition = Double.parseDouble(item.get("CurrentPosition").toString());
														resume_Check = true;
														resume_Play = true;
														itemFound = true;
														break;
													} else {
														resume_Check = true;
														resume_Play = false;
														itemFound = true;
														break;
													}
												} else {
													resume_Check = false;
													resume_Play = false;
												}
											}
										} else {
											resume_Check = false;
											resume_Play = false;
										}
										videoURL = episodes_Listmap.get((int)Episode_Num).get("link").toString();
										subtitleURL = "";
										Episode_Num++;
										textview_Title.setText(Uri.parse(videoURL).getLastPathSegment());
										
										Uri assetVideoUri = Uri.parse(videoURL);
										mediaItem = new MediaItem.Builder()
										.setUri(assetVideoUri)  
										.build();
										
										playerView.setPlayer(player);
										
										player.setTrackSelectionParameters(trackSelectionParameters);
										player.setMediaItem(mediaItem);
										player.prepare();
										player.play();
										imageview_Play_Pause.setImageResource(R.drawable.pause);
										firstLoad = true;
										isBuffering = true;
									}catch(Exception e){
										linear_Controls.setVisibility(View.VISIBLE);
										SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
									}
								} else {
									SketchwareUtil.showMessage(getApplicationContext(), "Last Episode Of This Season");
									if (player != null) {
										player.release();
										player = null;
									}
									finish();
								}
							}catch(Exception e){
								SketchwareUtil.showMessage(getApplicationContext(), "Last Episode Of This Season");
								if (player != null) {
									player.release();
									player = null;
								}
								finish();
							}
						}
					} else {
						//Do Nothing
					}
				}
				public void onPlayerError(ExoPlaybackException error) {
					SketchwareUtil.showMessage(getApplicationContext(), error.getMessage());
				}
			});
			
			playerView.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					if (isBuffering) {
						//Do Nothing
					} else {
						if (linear_Controls.getVisibility() == View.VISIBLE) {
							_Hide_UI();
						} else {
							linear_Controls.setVisibility(View.VISIBLE);
							Controls = new TimerTask() {
								@Override
								public void run() {
									runOnUiThread(new Runnable() {
										@Override
										public void run() {
											_Hide_UI();
										}
									});
								}
							};
							_timer.schedule(Controls, (int)(5000));
						}
						if (linear_Resume_Started.getVisibility() == View.VISIBLE) {
							linear_Resume_Started.setVisibility(View.INVISIBLE);
						}
					}
				}
			});
			linear_control_middle.setOnTouchListener(new OnSwipeTouchListener(getApplicationContext()) {
				@Override
				public void onSwipeRight() {
					if (isBuffering) {
						//Do Nothing
					} else {
						long currentPosition = player.getCurrentPosition();
						player.seekTo(currentPosition + 10000);
						textview_forward_10.setVisibility(View.VISIBLE);
						Skip_Sec = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(new Runnable() {
									@Override
									public void run() {
										textview_forward_10.setVisibility(View.INVISIBLE);
									}
								});
							}
						};
						_timer.schedule(Skip_Sec, (int)(300));
					}
				}
				
				@Override
				public void onSwipeLeft() {
					if (isBuffering) {
						//Do Nothing
					} else {
						long currentPosition = player.getCurrentPosition();
						player.seekTo(currentPosition - 10000);
						textview_backward_10.setVisibility(View.VISIBLE);
						Skip_Sec = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(new Runnable() {
									@Override
									public void run() {
										textview_backward_10.setVisibility(View.INVISIBLE);
									}
								});
							}
						};
						_timer.schedule(Skip_Sec, (int)(300));
					}
				}
			});
		}catch(Exception e){
			SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
		}
	}
	
	
	@Override
	public void onPause() {
		super.onPause();
		if (isPIP) {
			//Don't Pause
		} else {
			if (player != null) {
				
				player.setPlayWhenReady(false);
				imageview_Play_Pause.setImageResource(R.drawable.play);
			}
		}
		
	}
	
	@Override
	public void onResume() {
		super.onResume();
		if (isPIP) {
			isPIP = false;
		} else {
			if (SketchwareUtil.isConnected(getApplicationContext())) {
				if (player != null) {
					player.play();
					imageview_Play_Pause.setImageResource(R.drawable.pause);
				}
			} else {
				SketchwareUtil.showMessage(getApplicationContext(), "Internet connection lost");
			}
		}
	}
	
	@Override
	public void onDestroy() {
		super.onDestroy();
		unregisterNetworkCallback();
		if (player != null) {
			player.release();
			player = null;
		}
	}
	public void _Hide_UI() {
		UI_Hide.setTarget(binding.linearControls);
		UI_Hide.setPropertyName("alpha");
		UI_Hide.setFloatValues((float)(1), (float)(0));
		UI_Hide.setDuration(300);
		UI_Hide.start();
		Controls = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(() -> {
					binding.linearControls.setAlpha(1f);
					binding.linearControls.setVisibility(View.INVISIBLE);
					if (Controls != null) {
						try { Controls.cancel(); } catch (Exception ignored) {}
					}
				});
			}
		};
		_timer.schedule(Controls, 400);
	}
	
	
	public void _Duration_Format() {
	}
	private String formatTime(long milliseconds) {
		int seconds = (int) (milliseconds / 1000) % 60;
		int minutes = (int) ((milliseconds / (1000 * 60)) % 60);
		int hours = (int) ((milliseconds / (1000 * 60 * 60)) % 24);
		
		if (hours > 0) {
			return String.format("%02d:%02d:%02d", hours, minutes, seconds);
		} else {
			return String.format("%02d:%02d", minutes, seconds);
		}
	}
	{
	}
	
	
	public void _Swipe_Controls() {
	}
	public class OnSwipeTouchListener implements View.OnTouchListener {
		
		private final GestureDetector gestureDetector;
		
		public OnSwipeTouchListener(Context ctx) {
			gestureDetector = new GestureDetector(ctx, new GestureListener());
		}
		
		@Override
		public boolean onTouch(View v, MotionEvent event) {
			return gestureDetector.onTouchEvent(event);
		}
		
		public void onSwipeRight() {
			// To be overridden when used
		}
		
		public void onSwipeLeft() {
			// To be overridden when used
		}
		
		private final class GestureListener extends GestureDetector.SimpleOnGestureListener {
			
			private static final int SWIPE_THRESHOLD = 100;
			private static final int SWIPE_VELOCITY_THRESHOLD = 100;
			
			@Override
			public boolean onDown(MotionEvent e) {
				return true;
			}
			
			@Override
			public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
				boolean result = false;
				try {
					float diffX = e2.getX() - e1.getX();
					if (Math.abs(diffX) > SWIPE_THRESHOLD && Math.abs(velocityX) > SWIPE_VELOCITY_THRESHOLD) {
						if (diffX > 0) {
							onSwipeRight();
						} else {
							onSwipeLeft();
						}
						result = true;
					}
				} catch (Exception exception) {
					exception.printStackTrace();
				}
				return result;
			}
		}
	}
	{
	}
	
	
	public void _ImageView_Loading(final ImageView _view, final double _strokewidth, final double _centerradius, final String _url) {
		
		androidx.swiperefreshlayout.widget.CircularProgressDrawable iTicon = new androidx.swiperefreshlayout.widget.CircularProgressDrawable(getApplicationContext());
		iTicon.setStrokeWidth((int)_strokewidth);
		iTicon.setCenterRadius((int)_centerradius);
		iTicon.start();
		Glide.with(getApplicationContext())
		.load(Uri.parse(_url))
		.placeholder(iTicon)
		.into(_view);
	}
	
	
	public void _startDownload() {
	}
	private void downloadFile(String Link, String fileName, String fileSize) {
		DownloadManager downloadManager = (DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE);
		Uri uri = Uri.parse(Link);
		String customDirectory = "MoviesMV";
		DownloadManager.Request request = new DownloadManager.Request(uri)
		.setTitle("Downloading " + fileName)
		.setDescription("Total Movie Size  " + fileSize)
		.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
		.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, customDirectory + "/" + fileName)
		.setAllowedOverMetered(true)
		.setAllowedOverRoaming(false);
		SketchwareUtil.showMessage(getApplicationContext(), "Download Starting...");
		
		downloadManager.enqueue(request);
		
	}
	
	{
	}
	
	
	public void _Update_Progress() {
	}
	private Handler handler = new Handler();
	private Runnable updateSeekbar = new Runnable() {
		@Override
		public void run() {
			if (player != null && player.isPlaying()) {
				long currentPosition = player.getCurrentPosition();
				binding.seekbarProgress.setProgress((int) currentPosition);
				binding.textviewCurrentTime.setText(formatTime(currentPosition));
				
				// Update buffering progress
				int bufferedPercentage = player.getBufferedPercentage();
				int maxDuration = (int) player.getDuration();
				int secondaryProgress = (maxDuration * bufferedPercentage) / 100;
				seekbar_progress.setSecondaryProgress(secondaryProgress);
				
			}
			// Repeat the update every 1000 milliseconds (1 second)
			handler.postDelayed(this, 1000);
		}
	};
	
	// Call this method when you want to start updating the seek bar
	private void startUpdatingSeekbar() {
		handler.post(updateSeekbar);
	}
	
	// Call this method when you want to stop updating the seek bar (e.g., when the player is paused)
	private void stopUpdatingSeekbar() {
		handler.removeCallbacks(updateSeekbar);
	}
	{
	}
	
	
	public void _UI() {
		getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
		getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
		getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);
		seekbar_progress.setProgressTintList(ColorStateList.valueOf(Color.RED)); 
		
		seekbar_progress.setSecondaryProgressTintList(ColorStateList.valueOf(Color.parseColor("#29B6F6")));
		binding.linearMain.setBackgroundColor(0xFF000000);
		binding.linearResumeStarted.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF292929));
		binding.textviewTitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewCurrentTime.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewTotalDuration.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewPIP.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewSize.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewEpisodes.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewTracks.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewNext.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewBackward10.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewForward10.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewZoom.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewSubtitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.textviewResumeplay.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.materialbuttonStartover.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		binding.recyclerviewEpisodes.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL, false));
		binding.textviewForward10.setVisibility(View.INVISIBLE);
		binding.textviewBackward10.setVisibility(View.INVISIBLE);
		binding.linearResumeStarted.setVisibility(View.INVISIBLE);
		binding.linearQuickButtons.setVisibility(View.INVISIBLE);
		binding.linearEpisodes.setVisibility(View.INVISIBLE);
		binding.textviewZoom.setVisibility(View.INVISIBLE);
		binding.linearSubtitleMain.setVisibility(View.INVISIBLE);
		binding.imageviewSubtitles.setVisibility(View.GONE);
		binding.textviewSubtitle.setVisibility(View.GONE);
		isPIP = false;
	}
	
	
	public void _Net() {
	}
	private ConnectivityManager.NetworkCallback networkCallback;
	
	private void setupNetworkCallback() {
		ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
		
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) { // For Android 10 and above
			networkCallback = new ConnectivityManager.NetworkCallback() {
				@Override
				public void onLost(Network network) {
					runOnUiThread(() -> {
						SketchwareUtil.showMessage(getApplicationContext(), "Internet connection lost");
						if (player != null) {
							player.pause();
							imageview_Play_Pause.setImageResource(R.drawable.play);
						}
					});
				}
				
				@Override
				public void onAvailable(Network network) {
					runOnUiThread(() -> {
						if (player != null) {
							player.play();
							imageview_Play_Pause.setImageResource(R.drawable.pause);
						}
					});
				}
			};
			connectivityManager.registerDefaultNetworkCallback(networkCallback);
		} else { // For older versions of Android
			NetworkRequest networkRequest = new NetworkRequest.Builder()
			.addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
			.build();
			
			networkCallback = new ConnectivityManager.NetworkCallback() {
				@Override
				public void onLost(Network network) {
					runOnUiThread(() -> {
						SketchwareUtil.showMessage(getApplicationContext(), "Internet connection lost");
						if (player != null) {
							player.pause();
							imageview_Play_Pause.setImageResource(R.drawable.play);
						}
					});
				}
				
				@Override
				public void onAvailable(Network network) {
					runOnUiThread(() -> {
						if (player != null) {
							player.play();
							imageview_Play_Pause.setImageResource(R.drawable.pause);
						}
					});
				}
			};
			connectivityManager.registerNetworkCallback(networkRequest, networkCallback);
		}
	}
	
	private void unregisterNetworkCallback() {
		ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
		if (networkCallback != null) {
			connectivityManager.unregisterNetworkCallback(networkCallback);
		}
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
			View _v = _inflater.inflate(R.layout.seasons, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			SeasonsBinding binding = SeasonsBinding.bind(_view);
			
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_view.setLayoutParams(_lp);
			binding.textviewTitleName.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
			binding.textviewEpi.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
			binding.textviewVote.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
			if (_data.get((int)_position).containsKey("name")) binding.textviewTitleName.setText(_data.get((int) _position).get("name").toString()); else binding.textviewTitleName.setText("n/a");
			if (_data.get((int)_position).containsKey("episode_number")) binding.textviewEpi.setText(new DecimalFormat("00").format(Double.parseDouble(_data.get((int) _position).get("episode_number").toString()))); else binding.textviewEpi.setText("n/a");
			if (_data.get((int)_position).containsKey("vote_average")) binding.textviewVote.setText(String.valueOf((long)(Double.parseDouble(_data.get((int) _position).get("vote_average").toString()))).concat("/10 ⭐️")); else binding.textviewVote.setText("n/a");
			if (_data.get((int)_position).containsKey("still_path")) _ImageView_Loading(binding.imageviewPoster, 15, 80, "https://image.tmdb.org/t/p/original".concat(_data.get((int) _position).get("still_path").toString())); else binding.imageviewPoster.setImageResource(R.drawable.default_image);
			binding.linearBase.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					binding.linearBase.startAnimation(fade_in);
					binding.linearControls.setVisibility(View.VISIBLE);
					binding.linearQuickButtons.setVisibility(View.INVISIBLE);
					if (_data.get((int)_position).containsKey("link")) {
						Episode_Num = Double.parseDouble(_data.get((int) _position).get("episode_number").toString());
						try {
							Header = new HashMap<>();
							Header.put("Content-Type", "application/json");
							Header.put("Api-Key", OpenSub_ApiKey);
							Header.put("User-Agent", "Media Player 1.0.0");
							Get_Subtitles.setHeaders(Header);
							Get_Subtitles.startRequestNetwork(RequestNetworkController.GET, "https://api.opensubtitles.com/api/v1/subtitles?tmdb_id=".concat(tmdbID.concat("&languages=".concat("en".concat("&season_number=".concat(String.valueOf((long)(Season_Num)).concat("&episode_number=".concat(String.valueOf((long)(Episode_Num))))))))), "", _Get_Subtitles_request_listener);
							moviesMap = new Gson().fromJson(Activity_Switch.getString("Series_Map", ""), new TypeToken<HashMap<String, Object>>(){}.getType());
							resumeListmap.clear();
							if (Resume_Play.contains("Resume")) {
								resumeListmap = new Gson().fromJson(Resume_Play.getString("Resume", ""), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
								movieName = moviesMap.get("Title").toString();
								boolean itemFound = false;
								for (HashMap<String, Object> item : resumeListmap) {
									if (movieName != null && movieName.equals(item.get("Title").toString())) {
										String movieSeason = item.get("selectedSeason").toString();
										String movieEpisode = item.get("selectedEpisode").toString();
										if (movieSeason.equals(String.valueOf((int)Season_Num)) && movieEpisode.equals(String.valueOf((int)(Episode_Num + 1)))) {
											resume_Position = resumeListmap.indexOf(item);
											resumePosition = Double.parseDouble(item.get("CurrentPosition").toString());
											resume_Check = true;
											resume_Play = true;
											itemFound = true;
											break;
										} else {
											resume_Check = true;
											resume_Play = false;
											itemFound = true;
											break;
										}
									} else {
										resume_Check = false;
										resume_Play = false;
									}
								}
							} else {
								resume_Check = false;
								resume_Play = false;
							}
							binding.linearQuickButtons.setVisibility(View.INVISIBLE);
							videoURL = _data.get((int) _position).get("link").toString();
							subtitleURL = "";
							binding.textviewTitle.setText(Uri.parse(videoURL).getLastPathSegment());
							
							Uri assetVideoUri = Uri.parse(videoURL);
							mediaItem = new MediaItem.Builder()
							.setUri(assetVideoUri)  
							.build();
							
							binding.playerView.setPlayer(player);
							
							player.setTrackSelectionParameters(trackSelectionParameters);
							player.setMediaItem(mediaItem);
							player.prepare();
							player.play();
							binding.imageviewPlayPause.setImageResource(R.drawable.pause);
							firstLoad = true;
							isBuffering = true;
							binding.linearEpisodes.setVisibility(View.INVISIBLE);
						} catch (Exception e) {
							binding.linearEpisodes.setVisibility(View.INVISIBLE);
							SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
						}
					} else {
						SketchwareUtil.showMessage(getApplicationContext(), "Url not available for that episode!");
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
	
	public class ListviewSubtitlesAdapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public ListviewSubtitlesAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			SubtitlesCusBinding binding = SubtitlesCusBinding.inflate(getLayoutInflater());
			View _view = binding.getRoot();
			
			binding.linearBase.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)15, (int)2, 0xFFFFFFFF, Color.TRANSPARENT));
			if (_data.get((int)_position).containsKey("release")) binding.textviewName.setText(_data.get((int) _position).get("release").toString()); else binding.textviewName.setText("n/a");
			
			return _view;
		}
	}
}