package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.detection;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterWeakPtr;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.detection.DetectionFilterModel;
import com.facebook.jni.HybridData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C47117Mcd;
import p000X.L85;

/* loaded from: classes9.dex */
public final class DefectDetectionFilter extends DetectionFilterModel {
    public final String filterName;
    public final HybridData mHybridData;
    public int numOfBlackFrames;
    public int numOfFrames;
    public float totalPercentBlack;
    public static final C47117Mcd Companion = new C47117Mcd();
    public static final Parcelable.Creator CREATOR = L85.A00(84);

    static {
        C20050pB.loadLibrary("mediapipeline-iglufilter-detection");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DefectDetectionFilter(String str) {
        C24750yX.A0G(str, 1);
        boolean z = false;
        super(null, 0 == true ? 1 : 0, z, 0 == true ? 1 : 0, z, 31, 0 == true ? 1 : 0);
        this.filterName = str;
        this.mHybridData = initHybrid();
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public static final native HybridData initHybrid();

    public final native boolean allSamplesSameColor(FilterWeakPtr filterWeakPtr);

    public DefectDetectionFilter deepCopy() {
        return new DefectDetectionFilter("defect_detection");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final native int frameCounter(FilterWeakPtr filterWeakPtr);

    public final float getAveragePercentBlack() {
        int i = this.numOfFrames;
        if (i == 0) {
            return 0.0f;
        }
        return this.totalPercentBlack / i;
    }

    public final float getBlackFrameRate() {
        int i = this.numOfFrames;
        if (i == 0) {
            return 0.0f;
        }
        return this.numOfBlackFrames / i;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public String getFilterName() {
        return this.filterName;
    }

    public final native int numBlack(FilterWeakPtr filterWeakPtr);

    public final native int numFramesSameColor(FilterWeakPtr filterWeakPtr);

    public final native int numSamples(FilterWeakPtr filterWeakPtr);

    public final float percentBlack(FilterWeakPtr filterWeakPtr) {
        C24750yX.A0G(filterWeakPtr, 0);
        int iNumSamples = numSamples(filterWeakPtr);
        if (iNumSamples == 0) {
            iNumSamples = 1;
        }
        return (numBlack(filterWeakPtr) * 100.0f) / iNumSamples;
    }

    public final native int rgba(FilterWeakPtr filterWeakPtr);

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.detection.DetectionFilterModel
    public void updateFrameCount(FilterWeakPtr filterWeakPtr) {
        C24750yX.A0G(filterWeakPtr, 0);
        this.numOfFrames++;
        float fPercentBlack = percentBlack(filterWeakPtr);
        this.totalPercentBlack += fPercentBlack;
        if (fPercentBlack > 99.5f) {
            this.numOfBlackFrames++;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.filterName);
    }

    public /* synthetic */ DefectDetectionFilter(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "defect_detection" : str);
    }

    /* renamed from: deepCopy, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ FilterModel m544deepCopy() {
        return new DefectDetectionFilter("defect_detection");
    }

    public DefectDetectionFilter() {
        this("defect_detection");
    }
}
