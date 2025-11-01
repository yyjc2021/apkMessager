package com.meta.wearable.comms.calling.hera.engine.core;

import com.meta.wearable.comms.calling.hera.engine.base.Engine;
import com.meta.wearable.comms.calling.hera.engine.base.ModuleInterface;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93744aC;
import p000X.C0DX;

/* loaded from: classes10.dex */
public abstract class FeatureCore {

    public final class CppProxy extends FeatureCore {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public final AtomicBoolean destroyed = AbstractC93744aC.A10();
        public final long nativeRef;

        public CppProxy(long j) {
            if (j == 0) {
                throw AbstractC50863Ofy.A0p();
            }
            this.nativeRef = j;
        }

        public static native FeatureCore create(Engine engine);

        public static native FeatureCoreApi createStandardApi(Engine engine);

        private native void nativeDestroy(long j);

        private native ModuleInterface native_getModule(long j);

        private native void native_setLimitedParallelism(long j, int i);

        private native FeatureCore native_setProxy(long j, FeatureCoreProxy featureCoreProxy);

        private native FeatureCore native_setTelemetryProxy(long j, FeatureCoreTelemetryProxy featureCoreTelemetryProxy);

        public void _djinni_private_destroy() {
            if (AbstractC50863Ofy.A1V(this.destroyed)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() {
            int iA03 = C0DX.A03(1243489389);
            _djinni_private_destroy();
            C0DX.A09(696265371, iA03);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.core.FeatureCore
        public ModuleInterface getModule() {
            return native_getModule(this.nativeRef);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.core.FeatureCore
        public void setLimitedParallelism(int i) {
            native_setLimitedParallelism(this.nativeRef, i);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.core.FeatureCore
        public FeatureCore setProxy(FeatureCoreProxy featureCoreProxy) {
            return native_setProxy(this.nativeRef, featureCoreProxy);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.core.FeatureCore
        public FeatureCore setTelemetryProxy(FeatureCoreTelemetryProxy featureCoreTelemetryProxy) {
            return native_setTelemetryProxy(this.nativeRef, featureCoreTelemetryProxy);
        }
    }

    public static FeatureCore create(Engine engine) {
        return CppProxy.create(engine);
    }

    public static FeatureCoreApi createStandardApi(Engine engine) {
        return CppProxy.createStandardApi(engine);
    }

    public abstract ModuleInterface getModule();

    public abstract void setLimitedParallelism(int i);

    public abstract FeatureCore setProxy(FeatureCoreProxy featureCoreProxy);

    public abstract FeatureCore setTelemetryProxy(FeatureCoreTelemetryProxy featureCoreTelemetryProxy);
}
