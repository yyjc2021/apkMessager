package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p000X.C0RU;
import p000X.C17950lL;
import p000X.C4EU;
import p000X.C92474Uh;

/* loaded from: classes3.dex */
public abstract class DalvikPurgeableDecoder implements C4EU {
    public static final C92474Uh Companion = new C92474Uh();
    public static final byte[] EOI;

    static {
        C17950lL.loadLibrary("imagepipeline");
        EOI = new byte[]{-1, -39};
    }

    public DalvikPurgeableDecoder() {
        throw C0RU.createAndThrow();
    }

    public static final native void nativePinBitmap(Bitmap bitmap);
}
