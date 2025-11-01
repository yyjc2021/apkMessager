package com.facebook.rsys.cowatchad.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC58282T7t;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public abstract class CowatchAdMediaPlayerApi {
    public static InterfaceC881448s CONVERTER = S1J.A00(33);

    public final class CProxy extends CowatchAdMediaPlayerApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            AbstractC58282T7t.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native CowatchAdMediaPlayerApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        @Override // com.facebook.rsys.cowatchad.gen.CowatchAdMediaPlayerApi
        public native void didMediaChange(String str, long j);

        @Override // com.facebook.rsys.cowatchad.gen.CowatchAdMediaPlayerApi
        public native void didUpdatePlaybackTime(String str, long j);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof CowatchAdMediaPlayerApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();
    }

    public abstract void didMediaChange(String str, long j);

    public abstract void didUpdatePlaybackTime(String str, long j);
}
