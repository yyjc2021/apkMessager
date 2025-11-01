package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p000X.AnonymousClass001;
import p000X.C17950lL;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class Bitmaps {
    public static final Bitmaps INSTANCE = new Bitmaps();

    static {
        C17950lL.loadLibrary("imagepipeline");
    }

    public static final void copyBitmap(Bitmap bitmap, Bitmap bitmap2) {
        C24750yX.A0I(bitmap, bitmap2);
        if (bitmap2.getConfig() != bitmap.getConfig()) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        if (!bitmap.isMutable()) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        if (bitmap.getWidth() != bitmap2.getWidth()) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        if (bitmap.getHeight() != bitmap2.getHeight()) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        nativeCopyBitmap(bitmap, bitmap.getRowBytes(), bitmap2, bitmap2.getRowBytes(), bitmap.getHeight());
    }

    public static final native void nativeCopyBitmap(Bitmap bitmap, int i, Bitmap bitmap2, int i2, int i3);
}
