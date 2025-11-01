package com.meta.wearable.comms.calling.hera.engine.audio;

import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93744aC;
import p000X.C0DX;

/* loaded from: classes10.dex */
public abstract class FeatureAudioProxy {

    public final class CppProxy extends FeatureAudioProxy {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public final AtomicBoolean destroyed = AbstractC93744aC.A10();
        public final long nativeRef;

        public CppProxy(long j) {
            if (j == 0) {
                throw AbstractC50863Ofy.A0p();
            }
            this.nativeRef = j;
        }

        private native void nativeDestroy(long j);

        private native void native_setMicOn2(long j, String str, boolean z);

        public void _djinni_private_destroy() {
            if (AbstractC50863Ofy.A1V(this.destroyed)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() {
            int iA03 = C0DX.A03(1245291104);
            _djinni_private_destroy();
            C0DX.A09(-2069084151, iA03);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioProxy
        public void setMicOn2(String str, boolean z) {
            native_setMicOn2(this.nativeRef, str, z);
        }
    }

    public abstract void setMicOn2(String str, boolean z);
}
