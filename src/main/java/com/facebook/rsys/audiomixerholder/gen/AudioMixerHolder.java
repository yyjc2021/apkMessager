package com.facebook.rsys.audiomixerholder.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC165647oU;
import p000X.AbstractC57058Sd6;
import p000X.C20050pB;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public abstract class AudioMixerHolder {
    public static InterfaceC881448s CONVERTER = S1J.A00(5);

    public final class CProxy extends AudioMixerHolder {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            if (AbstractC57058Sd6.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (AbstractC165647oU.A1L()) {
                C20050pB.loadLibrary("rsysaudiomixerholderjniStaging");
            } else {
                C20050pB.loadLibrary("rsysaudiomixerholderjniLatest");
            }
            AbstractC57058Sd6.A00 = true;
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native AudioMixerHolder createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof AudioMixerHolder)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.audiomixerholder.gen.AudioMixerHolder
        public native boolean isGeneric();
    }

    public abstract boolean isGeneric();
}
