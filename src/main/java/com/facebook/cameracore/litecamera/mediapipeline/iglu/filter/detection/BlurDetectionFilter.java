package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.detection;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterWeakPtr;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.detection.DetectionFilterModel;
import com.facebook.jni.HybridData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC08010Dg;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C47116Mcc;
import p000X.L85;

/* loaded from: classes9.dex */
public final class BlurDetectionFilter extends DetectionFilterModel {
    public static final float BLURRINESS_SCORE_THRESHOLD = 30.0f;
    public static final int SAMPLE_RATE = 10;
    public final String filterName;
    public final HybridData mHybridData;
    public int numOfBlurryFrames;
    public int numOfFrames;
    public final boolean shouldSampleFrames;
    public float totalBlurrinessScore;
    public static final C47116Mcc Companion = new C47116Mcc();
    public static final Parcelable.Creator CREATOR = L85.A00(83);

    static {
        C20050pB.loadLibrary("mediapipeline-iglufilter-detection");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BlurDetectionFilter(String str, boolean z) {
        C24750yX.A0G(str, 1);
        boolean z2 = false;
        super(null, 0 == true ? 1 : 0, z2, 0 == true ? 1 : 0, z2, 31, 0 == true ? 1 : 0);
        this.filterName = str;
        this.shouldSampleFrames = z;
        this.mHybridData = initHybrid();
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public static final native HybridData initHybrid();

    public BlurDetectionFilter deepCopy() {
        return new BlurDetectionFilter("blur_detection", false);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final float getAverageBlurrinessScore() {
        int i = this.numOfFrames;
        if (i == 0) {
            return 0.0f;
        }
        return this.totalBlurrinessScore / i;
    }

    public final native float getBlurrinessScore(FilterWeakPtr filterWeakPtr);

    public final float getBlurryFrameRate() {
        int i = this.numOfFrames;
        if (i == 0) {
            return 0.0f;
        }
        return this.numOfBlurryFrames / i;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public String getFilterName() {
        return this.filterName;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.detection.DetectionFilterModel
    public void updateFrameCount(FilterWeakPtr filterWeakPtr) {
        C24750yX.A0G(filterWeakPtr, 0);
        if (!this.shouldSampleFrames || AbstractC08010Dg.A01.A05(100) < 10) {
            this.numOfFrames++;
            float blurrinessScore = getBlurrinessScore(filterWeakPtr);
            this.totalBlurrinessScore += blurrinessScore;
            if (blurrinessScore < 30.0f) {
                this.numOfBlurryFrames++;
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.filterName);
        parcel.writeInt(this.shouldSampleFrames ? 1 : 0);
    }

    public /* synthetic */ BlurDetectionFilter(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "blur_detection" : str, (i & 2) != 0 ? false : z);
    }

    /* renamed from: deepCopy, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ FilterModel m543deepCopy() {
        return new BlurDetectionFilter("blur_detection", false);
    }

    public BlurDetectionFilter() {
        this("blur_detection", false);
    }
}
