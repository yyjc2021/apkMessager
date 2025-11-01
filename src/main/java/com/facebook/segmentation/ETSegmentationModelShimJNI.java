package com.facebook.segmentation;

import android.graphics.Bitmap;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.JFG;

/* loaded from: classes8.dex */
public final class ETSegmentationModelShimJNI {
    public static final JFG Companion = new JFG();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("etsegmentationmodelshim");
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native void initETAndLoadModels(String str, int i);

    private final native HybridData initHybrid();

    private final native float[] runPersonSegmentationModel(int[] iArr, float[] fArr, int i, int i2, int i3);

    public final void initAndLoadModels(String str, int i) {
        C24750yX.A0G(str, 0);
        initETAndLoadModels(str, i);
    }

    public final native void loadPersonSegmentationModel(String str, int i);

    public final native Object runModel(float[] fArr, boolean z, boolean z2);

    public final float[] runPersonSegmentationModel(Bitmap bitmap, float[] fArr, int i, int i2, int i3) {
        C24750yX.A0G(bitmap, 0);
        int[] iArr = new int[i * i2];
        bitmap.getPixels(iArr, 0, i, 0, 0, i, i2);
        return runPersonSegmentationModel(iArr, fArr, i, i2, i3);
    }
}
