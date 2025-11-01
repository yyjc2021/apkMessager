package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectAvailabilityModel {
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectAvailabilityModel(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native VideoEffectAvailabilityModel createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(Map map, HashSet hashSet, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2, long j, boolean z3, boolean z4, boolean z5, boolean z6);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectAvailabilityModel)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native boolean getAllPeersAreCallLayoutCapable();

    public native HashSet getAvailableEffectIds();

    public native Map getAvailableEffectIdsByUserId();

    public native ArrayList getCapablePeerIds();

    public native boolean getFilterCallLayoutEffects();

    public native boolean getFilterHologramEffects();

    public native boolean getFilterMultipeerEffects();

    public native boolean getFilterSplitScreenEffects();

    public native boolean getFilterToAvailableEffects();

    public native long getInteractiveEffectsMaxParticipants();

    public native ArrayList getMultipeerCapablePeerIds();

    public native int hashCode();

    public native String toString();

    public VideoEffectAvailabilityModel(Map map, HashSet hashSet, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2, long j, boolean z3, boolean z4, boolean z5, boolean z6) {
        AbstractC165617oR.A1Y(map, hashSet, arrayList);
        AbstractC165627oS.A1S(arrayList2, z);
        AbstractC165607oQ.A1W(z2);
        AbstractC165627oS.A1S(Long.valueOf(j), z3);
        AbstractC165627oS.A1S(Boolean.valueOf(z4), z5);
        AbstractC165607oQ.A1W(z6);
        this.mNativeHolder = initNativeHolder(map, hashSet, arrayList, arrayList2, z, z2, j, z3, z4, z5, z6);
    }
}
