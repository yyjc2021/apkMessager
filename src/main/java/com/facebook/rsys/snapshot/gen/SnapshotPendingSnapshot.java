package com.facebook.rsys.snapshot.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;
import p000X.T80;

/* loaded from: classes10.dex */
public class SnapshotPendingSnapshot {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(35);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        T80.A00();
    }

    public SnapshotPendingSnapshot(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native SnapshotPendingSnapshot createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(String str, ArrayList arrayList, float f, float f2);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SnapshotPendingSnapshot)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native ArrayList getSnapshotBuffers();

    public native float getSnapshotHeight();

    public native String getSnapshotId();

    public native float getSnapshotWidth();

    public native int hashCode();

    public native String toString();

    public SnapshotPendingSnapshot(String str, ArrayList arrayList, float f, float f2) {
        C1RM.A00(str);
        C1RM.A00(arrayList);
        C1RM.A00(Float.valueOf(f));
        C1RM.A00(Float.valueOf(f2));
        this.mNativeHolder = initNativeHolder(str, arrayList, f, f2);
    }
}
