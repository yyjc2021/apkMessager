package com.meta.wearable.comms.calling.hera.engine.camera;

import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93744aC;
import p000X.C0DX;

/* loaded from: classes10.dex */
public abstract class FeatureCameraTelemetryProxy {

    public final class CppProxy extends FeatureCameraTelemetryProxy {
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

        private native void native_onEvent(long j, String str, FeatureCameraTelemetryEvent featureCameraTelemetryEvent, String str2, String str3);

        public void _djinni_private_destroy() {
            if (AbstractC50863Ofy.A1V(this.destroyed)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() {
            int iA03 = C0DX.A03(-566272242);
            _djinni_private_destroy();
            C0DX.A09(-231958088, iA03);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraTelemetryProxy
        public void onEvent(String str, FeatureCameraTelemetryEvent featureCameraTelemetryEvent, String str2, String str3) {
            native_onEvent(this.nativeRef, str, featureCameraTelemetryEvent, str2, str3);
        }
    }

    public abstract void onEvent(String str, FeatureCameraTelemetryEvent featureCameraTelemetryEvent, String str2, String str3);
}
