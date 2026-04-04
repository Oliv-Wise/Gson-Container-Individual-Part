package com.google.gson.metrics;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import java.util.Date;

@SuppressWarnings("MemberName")
class User {
  @JsonProperty String name;
  @JsonProperty String profile_sidebar_border_color;
  @JsonProperty boolean profile_background_tile;
  @JsonProperty String profile_sidebar_fill_color;
  @JsonProperty Date created_at;
  @JsonProperty String location;
  @JsonProperty String profile_image_url;
  @JsonProperty boolean follow_request_sent;
  @JsonProperty String profile_link_color;
  @JsonProperty boolean is_translator;
  @JsonProperty String id_str;
  @JsonProperty int favourites_count;
  @JsonProperty boolean contributors_enabled;
  @JsonProperty String url;
  @JsonProperty boolean default_profile;
  @JsonProperty long utc_offset;
  @JsonProperty long id;
  @JsonProperty boolean profile_use_background_image;
  @JsonProperty int listed_count;
  @JsonProperty String lang;
  @JsonProperty("protected")
  @SerializedName("protected")
  boolean isProtected;
  @JsonProperty int followers_count;
  @JsonProperty String profile_text_color;
  @JsonProperty String profile_background_color;
  @JsonProperty String time_zone;
  @JsonProperty String description;
  @JsonProperty boolean notifications;
  @JsonProperty boolean geo_enabled;
  @JsonProperty boolean verified;
  @JsonProperty String profile_background_image_url;
  @JsonProperty boolean default_profile_image;
  @JsonProperty int friends_count;
  @JsonProperty int statuses_count;
  @JsonProperty String screen_name;
  @JsonProperty boolean following;
  @JsonProperty boolean show_all_inline_media;
}