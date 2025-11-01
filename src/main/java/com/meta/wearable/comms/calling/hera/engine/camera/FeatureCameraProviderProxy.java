package com.meta.wearable.comms.calling.hera.engine.camera;

import com.meta.warp.core.api.engine.camera.CameraHardware;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93744aC;
import p000X.C0DX;

/* loaded from: classes10.dex */
public abstract class FeatureCameraProviderProxy {

    public final class CppProxy extends FeatureCameraProviderProxy {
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

        private native void native_switchCamera2(long j, String str, CameraHardware cameraHardware, CameraHardware cameraHardware2);

        public void _djinni_private_destroy() {
            if (AbstractC50863Ofy.A1V(this.destroyed)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() {
            int iA03 = C0DX.A03(-1021384585);
            _djinni_private_destroy();
            C0DX.A09(420074815, iA03);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraProviderProxy
        public void switchCamera2(String str, CameraHardware cameraHardware, CameraHardware cameraHardware2) {
            native_switchCamera2(this.nativeRef, str, cameraHardware, cameraHardware2);
        }
    }

    public abstract void switchCamera2(String str, CameraHardware cameraHardware, CameraHardware cameraHardware2);
}
