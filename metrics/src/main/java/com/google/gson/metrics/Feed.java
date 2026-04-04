package com.google.gson.metrics;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import java.util.List;

class Feed {
  @JsonProperty String id;
  @JsonProperty String title;
  @JsonProperty String description;
  @JsonProperty("alternate")
  @SerializedName("alternate")
  List<Link> alternates;
  @JsonProperty long updated;
  @JsonProperty List<Item> items;

  @Override
  public String toString() {
    StringBuilder result =
        new StringBuilder()
            .append(id)
            .append('\n')
            .append(title)
            .append('\n')
            .append(description)
            .append('\n')
            .append(alternates)
            .append('\n')
            .append(updated);
    int i = 1;
    for (Item item : items) {
      result.append(i++).append(": ").append(item).append("\n\n");
    }
    return result.toString();
  }
}
