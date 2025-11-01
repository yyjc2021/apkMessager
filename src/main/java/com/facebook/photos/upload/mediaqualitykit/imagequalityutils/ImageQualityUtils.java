package com.facebook.photos.upload.mediaqualitykit.imagequalityutils;

import android.graphics.Bitmap;
import com.facebook.jni.HybridClassBase;
import p000X.C20050pB;
import p000X.C53200Q6r;

/* loaded from: classes10.dex */
public final class ImageQualityUtils extends HybridClassBase {
    public static final C53200Q6r Companion = new C53200Q6r();
    public static int GREEN_CHANNEL = 1;
    public static int BLUE_CHANNEL = 2;

    static {
        C20050pB.loadLibrary("image_quality_utils");
    }

    public ImageQualityUtils() {
        initHybrid();
    }

    private final native void initHybrid();

    public final native double calculateChromaMSSSIM(Bitmap bitmap, Bitmap bitmap2);

    public final native float calculateColorChannelSSIM(int i, Bitmap bitmap, Bitmap bitmap2);

    public final native float calculateESSIM(Bitmap bitmap, Bitmap bitmap2);

    public final native double calculateGrayscaleMSSSIM(Bitmap bitmap, Bitmap bitmap2);

    public final native float calculateSSIM(Bitmap bitmap, Bitmap bitmap2);

    public final native int getBitmapStride(Bitmap bitmap);
}
