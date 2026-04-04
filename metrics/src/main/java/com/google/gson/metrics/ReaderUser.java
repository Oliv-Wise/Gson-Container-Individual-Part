package com.google.gson.metrics;

import com.fasterxml.jackson.annotation.JsonProperty;

class ReaderUser {
  @JsonProperty String userId;

  @Override
  public String toString() {
    return userId;
  }
}