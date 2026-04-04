package com.google.gson.metrics;

import com.fasterxml.jackson.annotation.JsonProperty;

class Content {
  @JsonProperty String content;

  @Override
  public String toString() {
    return content;
  }
}
