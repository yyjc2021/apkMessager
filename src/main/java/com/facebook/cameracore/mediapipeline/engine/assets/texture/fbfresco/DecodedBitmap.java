package com.facebook.cameracore.mediapipeline.engine.assets.texture.fbfresco;

import android.graphics.Bitmap;
import p000X.C2D2;

/* loaded from: classes2.dex */
public class DecodedBitmap {
    public C2D2 A00;

    public DecodedBitmap(C2D2 c2d2) {
        if (c2d2 != null) {
            this.A00 = c2d2.A08();
        }
    }

    public void close() {
        C2D2 c2d2 = this.A00;
        if (c2d2 != null) {
            c2d2.close();
            this.A00 = null;
        }
    }

    public Bitmap getBitmap() {
        C2D2 c2d2 = this.A00;
        if (c2d2 != null) {
            return (Bitmap) c2d2.A09();
        }
        return null;
    }
}
