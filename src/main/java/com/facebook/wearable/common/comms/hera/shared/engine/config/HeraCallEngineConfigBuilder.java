package com.facebook.wearable.common.comms.hera.shared.engine.config;

import com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger;
import com.facebook.wearable.common.comms.hera.shared.context.HeraContext;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint;
import com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioProxy;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraInfraProxy;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraProviderProxy;
import com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatarProxy;
import com.meta.wearable.comms.calling.hera.engine.core.FeatureCoreProxy;
import com.meta.wearable.comms.calling.hera.engine.video.FeatureVideoProxy;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C4D0;
import p000X.EnumC51229Onp;
import p000X.InterfaceC55742Rni;
import p000X.InterfaceC56183RxX;
import p000X.InterfaceC56184RxY;

/* loaded from: classes10.dex */
public class HeraCallEngineConfigBuilder {
    public boolean enableRecorder;
    public String tag = "UNNAMED";
    public boolean includeProfilePicture = true;
    public final HeraContext heraContext = new HeraContext();
    public EnumC51229Onp deviceType = EnumC51229Onp.DEVICE_TYPE_UNSPECIFIED;

    public final HeraCallEngineConfig build() {
        return new HeraCallEngineConfig(this.tag, this.heraContext, this.includeProfilePicture, this.deviceType, this.enableRecorder);
    }

    public final HeraContext getHeraContext() {
        return this.heraContext;
    }

    public final HeraCallEngineConfigBuilder setAlwaysOnRelayFactory(Function0 function0) {
        HeraContext heraContextA0X = AbstractC50863Ofy.A0X(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(InterfaceC56183RxX.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0X.provide(strA0t, function0);
        return this;
    }

    public final HeraCallEngineConfigBuilder setCallEngineConnectionsFactory(Function0 function0) {
        HeraContext heraContextA0X = AbstractC50863Ofy.A0X(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(InterfaceC56184RxY.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0X.provide(strA0t, function0);
        return this;
    }

    public final HeraCallEngineConfigBuilder setCoroutineScopeFactory(Function0 function0) {
        HeraContext heraContextA0X = AbstractC50863Ofy.A0X(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(C4D0.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0X.provide(strA0t, function0);
        return this;
    }

    public final HeraCallEngineConfigBuilder setDeviceType(EnumC51229Onp enumC51229Onp) {
        C24750yX.A0G(enumC51229Onp, 0);
        this.deviceType = enumC51229Onp;
        return this;
    }

    public final HeraCallEngineConfigBuilder setEnableRecorder(boolean z) {
        this.enableRecorder = z;
        return this;
    }

    public final HeraCallEngineConfigBuilder setEventLoggerFactory(Function0 function0) {
        HeraContext heraContextA0X = AbstractC50863Ofy.A0X(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(IHeraHostEventLogger.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0X.provide(strA0t, function0);
        return this;
    }

    public final HeraCallEngineConfigBuilder setFeatureAudioProxyFactory(Function0 function0) {
        HeraContext heraContextA0X = AbstractC50863Ofy.A0X(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(FeatureAudioProxy.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0X.provide(strA0t, function0);
        return this;
    }

    public final HeraCallEngineConfigBuilder setFeatureCameraInfraProxyFactory(Function0 function0) {
        HeraContext heraContextA0X = AbstractC50863Ofy.A0X(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(FeatureCameraInfraProxy.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0X.provide(strA0t, function0);
        return this;
    }

    public final HeraCallEngineConfigBuilder setFeatureCameraProviderProxyFactory(Function0 function0) {
        HeraContext heraContextA0X = AbstractC50863Ofy.A0X(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(FeatureCameraProviderProxy.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0X.provide(strA0t, function0);
        return this;
    }

    public final HeraCallEngineConfigBuilder setFeatureCodecAvatarProxyFactory(Function0 function0) {
        HeraContext heraContextA0X = AbstractC50863Ofy.A0X(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(FeatureCodecAvatarProxy.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0X.provide(strA0t, function0);
        return this;
    }

    public final HeraCallEngineConfigBuilder setFeatureCoreProxyFactory(Function0 function0) {
        HeraContext heraContextA0X = AbstractC50863Ofy.A0X(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(FeatureCoreProxy.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0X.provide(strA0t, function0);
        return this;
    }

    public final HeraCallEngineConfigBuilder setFeatureVideoProxyFactory(Function0 function0) {
        HeraContext heraContextA0X = AbstractC50863Ofy.A0X(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(FeatureVideoProxy.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0X.provide(strA0t, function0);
        return this;
    }

    public final HeraCallEngineConfigBuilder setIncludeProfilePicture(boolean z) {
        this.includeProfilePicture = z;
        return this;
    }

    public final HeraCallEngineConfigBuilder setRemoteManagementEndpointFactory(Function0 function0) {
        HeraContext heraContextA0X = AbstractC50863Ofy.A0X(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(InterfaceC55742Rni.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0X.provide(strA0t, function0);
        return this;
    }

    public final HeraCallEngineConfigBuilder setRemoteRtcEndpointFactory(Function0 function0) {
        HeraContext heraContextA0X = AbstractC50863Ofy.A0X(this, function0);
        String strA0t = AbstractC50863Ofy.A0t(IRemoteRtcEndpoint.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        heraContextA0X.provide(strA0t, function0);
        return this;
    }

    public final HeraCallEngineConfigBuilder setTag(String str) {
        C24750yX.A0G(str, 0);
        this.tag = str;
        return this;
    }
}
