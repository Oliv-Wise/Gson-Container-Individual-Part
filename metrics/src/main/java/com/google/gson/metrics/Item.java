package com.google.gson.metrics;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import java.util.List;

class Item {
  @JsonProperty List<String> categories;
  @JsonProperty String title;
  @JsonProperty long published;
  @JsonProperty long updated;
  @JsonProperty("alternate")
  @SerializedName("alternate")
  List<Link> alternates;
  @JsonProperty Content content;
  @JsonProperty String author;
  @JsonProperty List<ReaderUser> likingUsers;

  @Override
  public String toString() {
    return title
        + "\nauthor: "
        + author
        + "\npublished: "
        + published
        + "\nupdated: "
        + updated
        + "\n"
        + content
        + "\nliking users: "
        + likingUsers
        + "\nalternates: "
        + alternates
        + "\ncategories: "
        + categories;
  }
}