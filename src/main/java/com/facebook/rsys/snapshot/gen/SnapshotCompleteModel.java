package com.facebook.rsys.snapshot.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T80;

/* loaded from: classes11.dex */
public class SnapshotCompleteModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(90);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        T80.A00();
    }

    public SnapshotCompleteModel(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native SnapshotCompleteModel createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(String str, String str2, ArrayList arrayList, ArrayList arrayList2);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SnapshotCompleteModel)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native ArrayList getCapturedParticipants();

    public native ArrayList getRequestedCaptureParticipants();

    public native String getSnapshotId();

    public native String getSnapshotURI();

    public native int hashCode();

    public native String toString();

    public SnapshotCompleteModel(String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        C1RM.A00(str);
        C1RM.A00(arrayList);
        this.mNativeHolder = initNativeHolder(str, str2, arrayList, arrayList2);
    }
}
