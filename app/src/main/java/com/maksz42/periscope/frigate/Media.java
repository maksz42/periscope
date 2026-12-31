package com.maksz42.periscope.frigate;

import java.io.IOException;

public class Media {
  public enum ImageFormat {
    WEBP,
    JPG
  }

  public final String name;
  public final String endpoint;

  public Media(String name, ImageFormat format, int quality) {
    this(name, format, quality, 0);
  }

  public Media(String name, ImageFormat format, int quality, int height) {
    this.name = name;
    StringBuilder sb = new StringBuilder()
        .append("api/")
        .append(name)
        .append("/latest.")
        .append(format.toString().toLowerCase());
    // Frigate defaults to 70
    if (quality >= 0) {
      sb.append("?quality=").append(quality);
    }
    if (height > 0) {
      sb.append(quality >= 0 ? "&height=" : "?height=").append(height);
    }
    this.endpoint = sb.toString();
  }

  public String getName() {
    return name;
  }

  public FrameInputStream getLatestFrameInputStream() throws IOException, InterruptedException {
    return Client.openStream(endpoint, false);
  }
}
