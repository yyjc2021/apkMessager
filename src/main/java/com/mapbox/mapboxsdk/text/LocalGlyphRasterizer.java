package com.mapbox.mapboxsdk.text;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import p000X.AbstractC36435HSq;

/* loaded from: classes8.dex */
public class LocalGlyphRasterizer {
    public final Bitmap bitmap;
    public final Canvas canvas;
    public final Paint paint;

    public LocalGlyphRasterizer() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(35, 35, Bitmap.Config.ARGB_8888);
        this.bitmap = bitmapCreateBitmap;
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.paint = paintA0U;
        paintA0U.setAntiAlias(true);
        paintA0U.setTextSize(24.0f);
        Canvas canvas = new Canvas();
        this.canvas = canvas;
        canvas.setBitmap(bitmapCreateBitmap);
    }

    public Bitmap drawGlyphBitmap(String str, boolean z, char c) {
        this.paint.setTypeface(Typeface.create(str, z ? 1 : 0));
        this.canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        this.canvas.drawText(String.valueOf(c), 0.0f, 20.0f, this.paint);
        return this.bitmap;
    }
}
