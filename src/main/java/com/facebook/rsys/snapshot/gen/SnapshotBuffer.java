package com.facebook.rsys.snapshot.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC165627oS;
import p000X.AbstractC56225RyY;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T80;

/* loaded from: classes11.dex */
public class SnapshotBuffer {
    public static InterfaceC881448s CONVERTER = S1J.A00(89);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        T80.A00();
    }

    public SnapshotBuffer(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native SnapshotBuffer createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(String str, RSVideoFrame rSVideoFrame, int i, int i2, int i3, int i4);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SnapshotBuffer)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native int getHeight();

    public native String getUserId();

    public native RSVideoFrame getVideoFrame();

    public native int getWidth();

    public native int getX();

    public native int getY();

    public native int hashCode();

    public native String toString();

    public SnapshotBuffer(String str, RSVideoFrame rSVideoFrame, int i, int i2, int i3, int i4) {
        AbstractC165627oS.A1Q(str, i);
        AbstractC165627oS.A1Q(Integer.valueOf(i2), i3);
        AbstractC56225RyY.A15(i4);
        this.mNativeHolder = initNativeHolder(str, rSVideoFrame, i, i2, i3, i4);
    }
}
