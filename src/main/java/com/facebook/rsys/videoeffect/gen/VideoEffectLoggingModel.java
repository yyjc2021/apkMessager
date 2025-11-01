package com.facebook.rsys.videoeffect.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.Map;
import p000X.AbstractC165617oR;
import p000X.T81;

/* loaded from: classes11.dex */
public class VideoEffectLoggingModel {
    public final NativeHolder mNativeHolder;

    static {
        T81.A00();
    }

    public VideoEffectLoggingModel(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native VideoEffectLoggingModel createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(Map map, Map map2, Map map3, McfReference mcfReference);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VideoEffectLoggingModel)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native McfReference getCommand();

    public native Map getEffectEntryPoints();

    public native Map getEffectInitiatorIds();

    public native Map getEffectTriggers();

    public native int hashCode();

    public native String toString();

    public VideoEffectLoggingModel(Map map, Map map2, Map map3, McfReference mcfReference) {
        AbstractC165617oR.A1Y(map, map2, map3);
        this.mNativeHolder = initNativeHolder(map, map2, map3, mcfReference);
    }
}
