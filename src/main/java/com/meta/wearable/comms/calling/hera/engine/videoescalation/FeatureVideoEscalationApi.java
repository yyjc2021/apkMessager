package com.meta.wearable.comms.calling.hera.engine.videoescalation;

import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93744aC;
import p000X.C0DX;

/* loaded from: classes10.dex */
public abstract class FeatureVideoEscalationApi {

    public final class CppProxy extends FeatureVideoEscalationApi {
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

        private native void native_setUserDecision(long j, String str, byte b);

        public void _djinni_private_destroy() {
            if (AbstractC50863Ofy.A1V(this.destroyed)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() {
            int iA03 = C0DX.A03(-1242472871);
            _djinni_private_destroy();
            C0DX.A09(-1086434222, iA03);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.videoescalation.FeatureVideoEscalationApi
        public void setUserDecision(String str, byte b) {
            native_setUserDecision(this.nativeRef, str, b);
        }
    }

    public abstract void setUserDecision(String str, byte b);
}
