package com.meta.wearable.comms.calling.hera.engine.device;

import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93744aC;
import p000X.C0DX;

/* loaded from: classes10.dex */
public abstract class FeatureDeviceApi {

    public final class CppProxy extends FeatureDeviceApi {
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

        private native void native_nap(long j, String str);

        private native void native_wakeUp(long j, String str);

        public void _djinni_private_destroy() {
            if (AbstractC50863Ofy.A1V(this.destroyed)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() {
            int iA03 = C0DX.A03(1533812);
            _djinni_private_destroy();
            C0DX.A09(321356628, iA03);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.device.FeatureDeviceApi
        public void nap(String str) {
            native_nap(this.nativeRef, str);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.device.FeatureDeviceApi
        public void wakeUp(String str) {
            native_wakeUp(this.nativeRef, str);
        }
    }

    public abstract void nap(String str);

    public abstract void wakeUp(String str);
}
