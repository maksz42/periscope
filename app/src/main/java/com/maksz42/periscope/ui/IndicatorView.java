package com.maksz42.periscope.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

import androidx.annotation.NonNull;

import com.maksz42.periscope.Periscope;

class IndicatorView extends View {
  private static final int FOCUS_FRAME_COLOR = 0xFFF07203;
  private static final int OFFLINE_FRAME_COLOR = Color.RED;
  private static final int FRAME_WIDTH_DP = 4;
  private static final float FRAME_INSET_PX;
  private static final float FRAME_WIDTH_PX;
  private static final Paint FRAME_PAINT = new Paint(0);

  static {
    float density = Periscope.getInstance().getResources().getDisplayMetrics().density;
    FRAME_PAINT.setStyle(Paint.Style.STROKE);
    FRAME_PAINT.setStrokeWidth(density * FRAME_WIDTH_DP);
    FRAME_WIDTH_PX = FRAME_WIDTH_DP * density;
    FRAME_INSET_PX = FRAME_WIDTH_PX * 0.5f;
  }

  private boolean focus;
  private boolean offline;


  IndicatorView(Context context) {
    super(context);
  }

  void indicateFocus(boolean focus) {
    if (this.focus != focus) {
      this.focus = focus;
      invalidate();
    }
  }

  void indicateOffline(boolean offline) {
    if (this.offline != offline) {
      this.offline = offline;
      invalidate();
    }
  }

  boolean getOffline() {
    return offline;
  }

  @Override
  protected void onDraw(@NonNull Canvas canvas) {
    if (focus) {
      FRAME_PAINT.setColor(FOCUS_FRAME_COLOR);
      canvas.drawRect(FRAME_INSET_PX, FRAME_INSET_PX, getWidth() - FRAME_INSET_PX, getHeight() - FRAME_INSET_PX, FRAME_PAINT);
    }

    if (offline) {
      FRAME_PAINT.setColor(OFFLINE_FRAME_COLOR);
      float inset = (focus ? FRAME_INSET_PX + FRAME_WIDTH_PX : FRAME_INSET_PX);
      canvas.drawRect(inset, inset, getWidth() - inset, getHeight() - inset, FRAME_PAINT);
    }
  }
}
