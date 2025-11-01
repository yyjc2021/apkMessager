package com.facebook.rsys.starrating.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC176828Oq;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class StarRatingModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(76);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        AbstractC176828Oq.A00();
    }

    public StarRatingModel(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native StarRatingModel createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(int i, boolean z, int i2, String str, int i3, int i4, Long l, boolean z2);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof StarRatingModel)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native String getBlackboxTraceId();

    public native int getCallEndDelayAfterRatingSeconds();

    public native boolean getHasUserInteracted();

    public native Long getRatingStyle();

    public native int getShouldShowStarRating();

    public native int getStarRating();

    public native boolean getStarRatingRecorded();

    public native int getThresholdForSurvey();

    public native int hashCode();

    public native String toString();

    public StarRatingModel(int i, boolean z, int i2, String str, int i3, int i4, Long l, boolean z2) {
        C1RM.A00(Integer.valueOf(i));
        AbstractC165627oS.A1Q(Boolean.valueOf(z), i2);
        AbstractC165627oS.A1Q(Integer.valueOf(i3), i4);
        AbstractC165607oQ.A1W(z2);
        this.mNativeHolder = initNativeHolder(i, z, i2, str, i3, i4, l, z2);
    }
}
