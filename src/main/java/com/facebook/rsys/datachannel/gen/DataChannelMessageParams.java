package com.facebook.rsys.datachannel.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.C8N5;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class DataChannelMessageParams {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(37);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        C8N5.A00();
    }

    public DataChannelMessageParams(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native DataChannelMessageParams createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(ArrayList arrayList, int i, ArrayList arrayList2);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DataChannelMessageParams)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native ArrayList getRecipientNodeIds();

    public native ArrayList getRecipients();

    public native int getServiceRecipients();

    public native int hashCode();

    public native String toString();

    public DataChannelMessageParams(ArrayList arrayList, int i, ArrayList arrayList2) {
        C1RM.A00(Integer.valueOf(i));
        this.mNativeHolder = initNativeHolder(arrayList, i, arrayList2);
    }
}
