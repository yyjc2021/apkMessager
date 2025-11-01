package com.facebook.wearable.common.comms.hera.shared.host.config;

import com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraVideoBridge;
import com.facebook.wearable.common.comms.hera.shared.context.HeraContext;
import com.facebook.wearable.common.comms.hera.shared.engine.config.HeraCallEngineConfigBuilder;
import com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver;
import com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioProxy;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraInfraProxy;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraProviderProxy;
import com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatarProxy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C4D0;
import p000X.InterfaceC55742Rni;
import p000X.InterfaceC55920RsO;
import p000X.InterfaceC55922RsQ;

/* loaded from: classes10.dex */
public final class HeraHostConfigBuilder {
    public Function1 callEngineFactory;
    public boolean fusionCameraEnabled;
    public boolean vadForIncomingAudioEnabled;
    public final HeraContext heraContext = new HeraContext();
    public AudioIntegrationType audioIntegrationType = AudioIntegrationType.DISABLED;

    public final HeraHostConfig build() {
        return new HeraHostConfig(this.heraContext, this.fusionCameraEnabled, this.audioIntegrationType, this.callEngineFactory, this.vadForIncomingAudioEnabled);
    }

    public final HeraHostConfigBuilder setAudioEndpointFactory(Function0 function0) {
        HeraContext heraContextA0Y = AbstractC50863Ofy.A0Y(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(InterfaceC55920RsO.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0Y.provide(strA0t, function0);
        return this;
    }

    public final HeraHostConfigBuilder setAudioIntegrationType(AudioIntegrationType audioIntegrationType) {
        C24750yX.A0G(audioIntegrationType, 0);
        this.audioIntegrationType = audioIntegrationType;
        return this;
    }

    public final HeraHostConfigBuilder setCallEngineConfigBuilderFactory(Function0 function0) {
        HeraContext heraContextA0Y = AbstractC50863Ofy.A0Y(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(HeraCallEngineConfigBuilder.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0Y.provide(strA0t, function0);
        return this;
    }

    public final HeraHostConfigBuilder setCallEngineFactory(Function1 function1) {
        C24750yX.A0G(function1, 0);
        this.callEngineFactory = function1;
        return this;
    }

    public final HeraHostConfigBuilder setCameraOutputRotation(int i) {
        HeraContext heraContext = this.heraContext;
        CameraOutputRotation cameraOutputRotation = new CameraOutputRotation(i);
        String strA0t = AbstractC50863Ofy.A0t(CameraOutputRotation.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContext.provide(strA0t, cameraOutputRotation);
        return this;
    }

    public final HeraHostConfigBuilder setCoroutineScopeFactory(Function0 function0) {
        HeraContext heraContextA0Y = AbstractC50863Ofy.A0Y(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(C4D0.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0Y.provide(strA0t, function0);
        return this;
    }

    public final HeraHostConfigBuilder setEventLogger(Function0 function0) {
        HeraContext heraContextA0Y = AbstractC50863Ofy.A0Y(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(IHeraHostEventLogger.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0Y.provide(strA0t, function0);
        return this;
    }

    public final HeraHostConfigBuilder setFeatureAudioProxyFactory(Function0 function0) {
        HeraContext heraContextA0Y = AbstractC50863Ofy.A0Y(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(FeatureAudioProxy.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0Y.provide(strA0t, function0);
        return this;
    }

    public final HeraHostConfigBuilder setFeatureCameraInfraProxyFactory(Function0 function0) {
        HeraContext heraContextA0Y = AbstractC50863Ofy.A0Y(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(FeatureCameraInfraProxy.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0Y.provide(strA0t, function0);
        return this;
    }

    public final HeraHostConfigBuilder setFeatureCameraProviderProxyFactory(Function0 function0) {
        HeraContext heraContextA0Y = AbstractC50863Ofy.A0Y(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(FeatureCameraProviderProxy.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0Y.provide(strA0t, function0);
        return this;
    }

    public final HeraHostConfigBuilder setFeatureCodecAvatarProxyFactory(Function0 function0) {
        HeraContext heraContextA0Y = AbstractC50863Ofy.A0Y(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(FeatureCodecAvatarProxy.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0Y.provide(strA0t, function0);
        return this;
    }

    public final HeraHostConfigBuilder setFusionCameraEnabled(boolean z) {
        this.fusionCameraEnabled = z;
        return this;
    }

    public final HeraHostConfigBuilder setLifecycleObserverFactory(Function0 function0) {
        HeraContext heraContextA0Y = AbstractC50863Ofy.A0Y(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(ILifecycleObserver.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0Y.provide(strA0t, function0);
        return this;
    }

    public final HeraHostConfigBuilder setRemoteManagementEndpointFactory(Function0 function0) {
        HeraContext heraContextA0Y = AbstractC50863Ofy.A0Y(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(InterfaceC55742Rni.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0Y.provide(strA0t, function0);
        return this;
    }

    public final HeraHostConfigBuilder setVadForIncomingAudioEnabled(boolean z) {
        this.vadForIncomingAudioEnabled = z;
        return this;
    }

    public final HeraHostConfigBuilder setVideoBridgeFactory(Function0 function0) {
        HeraContext heraContextA0Y = AbstractC50863Ofy.A0Y(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(IHeraVideoBridge.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0Y.provide(strA0t, function0);
        return this;
    }

    public final HeraHostConfigBuilder setVideoEndpointFactory(Function0 function0) {
        HeraContext heraContextA0Y = AbstractC50863Ofy.A0Y(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(InterfaceC55922RsQ.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0Y.provide(strA0t, function0);
        return this;
    }
}
