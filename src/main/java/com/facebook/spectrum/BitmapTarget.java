package com.facebook.spectrum;

import android.graphics.Bitmap;
import p000X.AbstractC50863Ofy;

/* loaded from: classes10.dex */
public class BitmapTarget {
    public Bitmap mBitmap;

    public boolean createBitmapArgb(int i, int i2) {
        if (this.mBitmap != null) {
            throw AbstractC50863Ofy.A0g();
        }
        this.mBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        return true;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }
}
