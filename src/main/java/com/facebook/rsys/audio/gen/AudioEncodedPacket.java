package com.facebook.rsys.audio.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.C8Sa;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class AudioEncodedPacket {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(5);
    public static long sMcfTypeId;
    public final NativeHolder mNativeHolder;

    static {
        C8Sa.A00();
    }

    public AudioEncodedPacket(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native AudioEncodedPacket createFromMcfType(McfReference mcfReference);

    public static native NativeHolder initNativeHolder(byte[] bArr, short s, int i, ArrayList arrayList);

    private native boolean nativeEquals(Object obj);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AudioEncodedPacket)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native ArrayList getCsrcs();

    public native byte[] getEncodedData();

    public native short getSeqNum();

    public native int getTimestamp();

    public native int hashCode();

    public native String toString();

    public AudioEncodedPacket(byte[] bArr, short s, int i, ArrayList arrayList) {
        C1RM.A00(bArr);
        AbstractC165627oS.A1Q(Short.valueOf(s), i);
        this.mNativeHolder = initNativeHolder(bArr, s, i, arrayList);
    }
}
