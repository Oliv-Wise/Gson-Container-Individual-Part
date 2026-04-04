package com.google.gson.metrics;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Date;

@SuppressWarnings("MemberName")
class Tweet {
  @JsonProperty String coordinates;
  @JsonProperty boolean favorited;
  @JsonProperty Date created_at;
  @JsonProperty boolean truncated;
  @JsonProperty Tweet retweeted_status;
  @JsonProperty String id_str;
  @JsonProperty String in_reply_to_id_str;
  @JsonProperty String contributors;
  @JsonProperty String text;
  @JsonProperty long id;
  @JsonProperty String retweet_count;
  @JsonProperty String in_reply_to_status_id_str;
  @JsonProperty Object geo;
  @JsonProperty boolean retweeted;
  @JsonProperty String in_reply_to_user_id;
  @JsonProperty String in_reply_to_screen_name;
  @JsonProperty Object place;
  @JsonProperty User user;
  @JsonProperty String source;
  @JsonProperty String in_reply_to_user_id_str;
}