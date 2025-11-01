package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p000X.AnonymousClass001;
import p000X.C17950lL;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class NativeBlurFilter {
    public static final NativeBlurFilter INSTANCE = new NativeBlurFilter();

    static {
        C17950lL.loadLibrary("native-filters");
    }

    public static final void iterativeBoxBlur(Bitmap bitmap, int i, int i2) {
        C24750yX.A0G(bitmap, 0);
        if (i <= 0) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        if (i2 <= 0) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        nativeIterativeBoxBlur(bitmap, i, i2);
    }

    public static final native void nativeIterativeBoxBlur(Bitmap bitmap, int i, int i2);
}
