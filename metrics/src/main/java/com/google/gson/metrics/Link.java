package com.google.gson.metrics;

import com.fasterxml.jackson.annotation.JsonProperty;

class Link {
  @JsonProperty String href;

  @Override
  public String toString() {
    return href;
  }
}