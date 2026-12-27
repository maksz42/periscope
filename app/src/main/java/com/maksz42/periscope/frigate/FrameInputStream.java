package com.maksz42.periscope.frigate;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class FrameInputStream extends FilterInputStream {
  public final boolean offline;
  private final Client.CloseableConnection conn;

  FrameInputStream(InputStream in, boolean offline, Client.CloseableConnection conn) {
    super(in);
    this.offline = offline;
    this.conn = conn;
  }

  @Override
  public void close() throws IOException {
    try {
      super.close();
    } finally {
      conn.close();
    }
  }
}
