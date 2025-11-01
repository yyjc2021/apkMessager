package com.meta.wearable.comms.calling.hera.engine.camera;

import com.meta.wearable.comms.calling.hera.engine.base.Engine;
import com.meta.wearable.comms.calling.hera.engine.base.ModuleInterface;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93744aC;
import p000X.C0DX;

/* loaded from: classes10.dex */
public abstract class FeatureCamera {

    public final class CppProxy extends FeatureCamera {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public final AtomicBoolean destroyed = AbstractC93744aC.A10();
        public final long nativeRef;

        public CppProxy(long j) {
            if (j == 0) {
                throw AbstractC50863Ofy.A0p();
            }
            this.nativeRef = j;
        }

        public static native FeatureCamera create(Engine engine);

        public static native FeatureCameraApi createStandardApi(Engine engine);

        private native void nativeDestroy(long j);

        private native ModuleInterface native_getModule(long j);

        private native void native_setInfraProxy(long j, FeatureCameraInfraProxy featureCameraInfraProxy);

        private native void native_setIsActiveHostCameraHandler(long j, boolean z);

        private native void native_setIsPrimary(long j, boolean z);

        private native void native_setProviderProxy(long j, FeatureCameraProviderProxy featureCameraProviderProxy);

        private native FeatureCamera native_setTelemetryProxy(long j, FeatureCameraTelemetryProxy featureCameraTelemetryProxy);

        public void _djinni_private_destroy() {
            if (AbstractC50863Ofy.A1V(this.destroyed)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() {
            int iA03 = C0DX.A03(-862831512);
            _djinni_private_destroy();
            C0DX.A09(-1833914822, iA03);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.camera.FeatureCamera
        public ModuleInterface getModule() {
            return native_getModule(this.nativeRef);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.camera.FeatureCamera
        public void setInfraProxy(FeatureCameraInfraProxy featureCameraInfraProxy) {
            native_setInfraProxy(this.nativeRef, featureCameraInfraProxy);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.camera.FeatureCamera
        public void setIsActiveHostCameraHandler(boolean z) {
            native_setIsActiveHostCameraHandler(this.nativeRef, z);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.camera.FeatureCamera
        public void setIsPrimary(boolean z) {
            native_setIsPrimary(this.nativeRef, z);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.camera.FeatureCamera
        public void setProviderProxy(FeatureCameraProviderProxy featureCameraProviderProxy) {
            native_setProviderProxy(this.nativeRef, featureCameraProviderProxy);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.camera.FeatureCamera
        public FeatureCamera setTelemetryProxy(FeatureCameraTelemetryProxy featureCameraTelemetryProxy) {
            return native_setTelemetryProxy(this.nativeRef, featureCameraTelemetryProxy);
        }
    }

    public static FeatureCamera create(Engine engine) {
        return CppProxy.create(engine);
    }

    public static FeatureCameraApi createStandardApi(Engine engine) {
        return CppProxy.createStandardApi(engine);
    }

    public abstract ModuleInterface getModule();

    public abstract void setInfraProxy(FeatureCameraInfraProxy featureCameraInfraProxy);

    public abstract void setIsActiveHostCameraHandler(boolean z);

    public abstract void setIsPrimary(boolean z);

    public abstract void setProviderProxy(FeatureCameraProviderProxy featureCameraProviderProxy);

    public abstract FeatureCamera setTelemetryProxy(FeatureCameraTelemetryProxy featureCameraTelemetryProxy);
}
