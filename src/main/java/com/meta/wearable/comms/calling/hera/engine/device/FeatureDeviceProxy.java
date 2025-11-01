package com.meta.wearable.comms.calling.hera.engine.device;

import com.meta.hera.engine.device.Device;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93744aC;
import p000X.C0DX;

/* loaded from: classes10.dex */
public abstract class FeatureDeviceProxy {

    public final class CppProxy extends FeatureDeviceProxy {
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

        private native Device native_getDevice(long j);

        public void _djinni_private_destroy() {
            if (AbstractC50863Ofy.A1V(this.destroyed)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() {
            int iA03 = C0DX.A03(-1982333559);
            _djinni_private_destroy();
            C0DX.A09(-1663570997, iA03);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.device.FeatureDeviceProxy
        public Device getDevice() {
            return native_getDevice(this.nativeRef);
        }
    }

    public abstract Device getDevice();
}
