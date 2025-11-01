package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import dalvik.annotation.optimization.NeverInline;
import p000X.C17950lL;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class NativeRoundingFilter {
    public static final NativeRoundingFilter INSTANCE = new NativeRoundingFilter();

    static {
        C17950lL.loadLibrary("native-filters");
    }

    public static final native void nativeAddRoundedCornersFilter(Bitmap bitmap, int i, int i2, int i3, int i4);

    public static final native void nativeToCircleFastFilter(Bitmap bitmap, boolean z);

    public static final native void nativeToCircleFilter(Bitmap bitmap, boolean z);

    public static final native void nativeToCircleWithBorderFilter(Bitmap bitmap, int i, int i2, boolean z);

    @NeverInline
    public static final void toCircle(Bitmap bitmap, boolean z) {
        C24750yX.A0G(bitmap, 0);
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFilter(bitmap, z);
    }

    @NeverInline
    public static final void toCircleFast(Bitmap bitmap, boolean z) {
        C24750yX.A0G(bitmap, 0);
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFastFilter(bitmap, z);
    }
}
