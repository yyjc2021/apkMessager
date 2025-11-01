package com.facebook.wearable.common.comms.hera.shared.host;

import android.view.Surface;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger;
import com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager;
import com.facebook.wearable.common.comms.hera.shared.context.HeraContext;
import com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine;
import com.facebook.wearable.common.comms.hera.shared.engine.config.HeraCallEngineConfig;
import com.facebook.wearable.common.comms.hera.shared.engine.config.HeraCallEngineConfigBuilder;
import com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager;
import com.facebook.wearable.common.comms.hera.shared.host.config.HeraHostConfig;
import com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver;
import com.facebook.wearable.common.comms.hera.shared.p135native.NativeMediaFactory;
import com.facebook.wearable.common.util.queue.JobQueue;
import com.meta.warp.core.api.engine.camera.CameraActions$UnregisterCameraHardware;
import com.meta.warp.core.api.engine.camera.CameraHardware;
import com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioProxy;
import com.meta.wearable.comms.calling.hera.engine.base.Any;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraProviderProxy;
import com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatarProxy;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC069208n;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC42501to;
import p000X.AbstractC42681u7;
import p000X.AbstractC42831uN;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50865Og0;
import p000X.AbstractC51198OmT;
import p000X.AbstractC53362QDu;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BTR;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0M7;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42451tj;
import p000X.C43081up;
import p000X.C4D0;
import p000X.C8RU;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC55741Rnh;
import p000X.InterfaceC55742Rni;
import p000X.InterfaceC880948m;
import p000X.PVV;

/* loaded from: classes10.dex */
public final class HeraHostSharedImpl implements IHeraHost {
    public final ILifecycleObserver appLifecycleObserver;
    public final FeatureAudioProxy audioProxyImpl;
    public final AudioStreamsManager audioStreamsManager;
    public IHeraCallManager callManager;
    public final FeatureCameraProviderProxy cameraProviderProxyImpl;
    public final VideoStreamsManager.VideoConfig clientVideoConfig;
    public final FeatureCodecAvatarProxy codecAvatarProxyImpl;
    public final HeraHostConfig config;
    public IHeraHostCallEngine engine;
    public final HeraCallEngineConfigBuilder engineConfigBuilder;
    public final FeatureAudioProxy externalAudioProxy;
    public final FeatureCameraProviderProxy externalCameraProviderProxy;
    public final FeatureCodecAvatarProxy externalCodecAvatarProxy;
    public final HeraContext heraContext;
    public final C0K4 mediaFactory$delegate;
    public final JobQueue queue;
    public final Set remoteClients;
    public final InterfaceC55742Rni remoteManagementEndpoint;
    public final C4D0 scope;
    public Function0 toHostCamera;
    public Function0 toWearableCamera;
    public final HeraHostSharedImpl$videoProxyImpl$1 videoProxyImpl;
    public final VideoStreamsManager videoStreamsManager;

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl", m489f = "HeraHostSharedImpl.kt", i = {0, 1}, m490l = {264, 267}, m491m = "init", n = {"this", "this"}, s = {"L$0", "L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$init$1 */
    public final class C03231 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03231(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeraHostSharedImpl.this.init(this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl", m489f = "HeraHostSharedImpl.kt", i = {0, 1, 1}, m490l = {332, 339}, m491m = "maybeTurnOffCameraOnDisconnect", n = {"this", "this", "currentCallId"}, s = {"L$0", "L$0", "L$1"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$maybeTurnOffCameraOnDisconnect$1 */
    public final class C03251 extends C0M7 {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C03251(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeraHostSharedImpl.this.maybeTurnOffCameraOnDisconnect(0, this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl", m489f = "HeraHostSharedImpl.kt", i = {0, 1, 2, 3}, m490l = {276, 277, 279, 281}, m491m = "release", n = {"this", "this", "this", "this"}, s = {"L$0", "L$0", "L$0", "L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$release$1 */
    public final class C03261 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03261(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeraHostSharedImpl.this.release(this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$runOnQueue$1", m489f = "HeraHostSharedImpl.kt", i = {}, m490l = {353}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$runOnQueue$1 */
    public final class C03271 extends C0NU implements Function2 {
        public final /* synthetic */ Function1 $job;
        public int label;

        @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$runOnQueue$1$1", m489f = "HeraHostSharedImpl.kt", i = {}, m490l = {353}, m491m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$runOnQueue$1$1, reason: invalid class name */
        public final class AnonymousClass1 extends C0NU implements Function1 {
            public final /* synthetic */ Function1 $job;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Function1 function1, InterfaceC09350Kg interfaceC09350Kg) {
                super(1, interfaceC09350Kg);
                this.$job = function1;
            }

            @Override // p000X.AbstractC09620Lt
            public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
                return new AnonymousClass1(this.$job, interfaceC09350Kg);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(InterfaceC09350Kg interfaceC09350Kg) {
                return new AnonymousClass1(this.$job, interfaceC09350Kg).invokeSuspend(C0Es.A00);
            }

            @Override // p000X.AbstractC09620Lt
            public final Object invokeSuspend(Object obj) {
                C0AY c0ay = C0AY.A02;
                int i = this.label;
                if (i == 0) {
                    C0AX.A01(obj);
                    Function1 function1 = this.$job;
                    this.label = 1;
                    if (function1.invoke(this) == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                return C0Es.A00;
            }

            public final Object invokeSuspend$$forInline(Object obj) {
                this.$job.invoke(this);
                return C0Es.A00;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03271(Function1 function1, InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
            this.$job = function1;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            return HeraHostSharedImpl.this.new C03271(this.$job, interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C4D0 c4d0, InterfaceC09350Kg interfaceC09350Kg) {
            return ((C03271) create(c4d0, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                JobQueue jobQueue = HeraHostSharedImpl.this.queue;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$job, null);
                this.label = 1;
                if (jobQueue.A00(this, anonymousClass1) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            return C0Es.A00;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            HeraHostSharedImpl.this.queue.A00(this, new AnonymousClass1(this.$job, null));
            return C0Es.A00;
        }
    }

    public HeraHostSharedImpl(HeraHostConfig heraHostConfig) {
        C43081up c43081upA02;
        C24750yX.A0G(heraHostConfig, 1);
        this.config = heraHostConfig;
        HeraContext heraContext = heraHostConfig.heraContext;
        this.heraContext = heraContext;
        String strA0t = AbstractC50863Ofy.A0t(C4D0.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C4D0 c4d0 = (C4D0) heraContext.getObject(strA0t);
        if (c4d0 != null) {
            c43081upA02 = AbstractC42831uN.A03(new C42451tj(null), c4d0);
        } else {
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            c43081upA02 = AbstractC42831uN.A02(C8RU.A01);
        }
        this.scope = c43081upA02;
        String strA00 = AbstractC069208n.A00(HeraCallEngineConfigBuilder.class);
        if (strA00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        HeraCallEngineConfigBuilder heraCallEngineConfigBuilder = (HeraCallEngineConfigBuilder) heraContext.getObject(strA00);
        if (heraCallEngineConfigBuilder == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.engineConfigBuilder = heraCallEngineConfigBuilder;
        this.remoteClients = AbstractC165607oQ.A1B();
        String strA002 = AbstractC069208n.A00(InterfaceC55742Rni.class);
        if (strA002 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC55742Rni interfaceC55742Rni = (InterfaceC55742Rni) heraContext.getObject(strA002);
        if (interfaceC55742Rni == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.remoteManagementEndpoint = interfaceC55742Rni;
        this.mediaFactory$delegate = AnonymousClass016.A00(C0RG.A0C, HeraHostSharedImpl$mediaFactory$2.INSTANCE);
        this.videoStreamsManager = new VideoStreamsManager(heraHostConfig);
        this.audioStreamsManager = new AudioStreamsManager(heraHostConfig);
        this.clientVideoConfig = new VideoStreamsManager.VideoConfig(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT, 15, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_BITRATE, 5);
        this.queue = new JobQueue();
        String strA003 = AbstractC069208n.A00(ILifecycleObserver.class);
        if (strA003 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ILifecycleObserver iLifecycleObserver = (ILifecycleObserver) heraContext.getObject(strA003);
        if (iLifecycleObserver == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.appLifecycleObserver = iLifecycleObserver;
        String strA004 = AbstractC069208n.A00(FeatureCameraProviderProxy.class);
        if (strA004 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.externalCameraProviderProxy = (FeatureCameraProviderProxy) heraContext.getObject(strA004);
        String strA005 = AbstractC069208n.A00(FeatureAudioProxy.class);
        if (strA005 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.externalAudioProxy = (FeatureAudioProxy) heraContext.getObject(strA005);
        String strA006 = AbstractC069208n.A00(FeatureCodecAvatarProxy.class);
        if (strA006 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.externalCodecAvatarProxy = (FeatureCodecAvatarProxy) heraContext.getObject(strA006);
        this.videoProxyImpl = new HeraHostSharedImpl$videoProxyImpl$1(this);
        this.cameraProviderProxyImpl = new FeatureCameraProviderProxy() { // from class: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$cameraProviderProxyImpl$1
            @Override // com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraProviderProxy
            public void switchCamera2(String str, CameraHardware cameraHardware, CameraHardware cameraHardware2) {
                C24750yX.A0G(str, 0);
                String currentCallId = this.this$0.getEngine().getCurrentCallId();
                WarpLog.Companion companion = WarpLog.Companion;
                if (currentCallId == null) {
                    companion.m478d(HeraHostSharedImplKt.TAG, "cancelling switching camera because no existing callId");
                    return;
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("switching camera from ");
                sbA0k.append(cameraHardware != null ? cameraHardware.deviceId_ : null);
                sbA0k.append('-');
                sbA0k.append(cameraHardware != null ? cameraHardware.cameraId_ : null);
                sbA0k.append(" to ");
                sbA0k.append(cameraHardware2 != null ? cameraHardware2.deviceId_ : null);
                sbA0k.append('-');
                companion.m483i(HeraHostSharedImplKt.TAG, AnonymousClass001.A0e(cameraHardware2 != null ? cameraHardware2.cameraId_ : null, sbA0k));
                HeraHostSharedImpl heraHostSharedImpl = this.this$0;
                AbstractC42681u7.A02(null, null, new C0320xb176561c(heraHostSharedImpl, null, heraHostSharedImpl, cameraHardware2, str, cameraHardware, currentCallId), heraHostSharedImpl.scope, 3);
            }
        };
        this.audioProxyImpl = new FeatureAudioProxy() { // from class: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$audioProxyImpl$1
            @Override // com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioProxy
            public void setMicOn2(String str, boolean z) {
                C24750yX.A0G(str, 0);
                FeatureAudioProxy featureAudioProxy = this.this$0.externalAudioProxy;
                if (featureAudioProxy != null) {
                    featureAudioProxy.setMicOn2(str, z);
                }
                HeraHostSharedImpl heraHostSharedImpl = this.this$0;
                Iterator it = heraHostSharedImpl.remoteClients.iterator();
                while (it.hasNext()) {
                    heraHostSharedImpl.audioStreamsManager.setAudioEnabled(C18P.A08(it), z);
                }
            }
        };
        this.codecAvatarProxyImpl = new FeatureCodecAvatarProxy() { // from class: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$codecAvatarProxyImpl$1
            @Override // com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatarProxy
            public void setCodecAvatarOn(String str, boolean z) {
                C24750yX.A0G(str, 0);
                FeatureCodecAvatarProxy featureCodecAvatarProxy = this.this$0.externalCodecAvatarProxy;
                if (featureCodecAvatarProxy != null) {
                    featureCodecAvatarProxy.setCodecAvatarOn(str, z);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NativeMediaFactory getMediaFactory() {
        return (NativeMediaFactory) this.mediaFactory$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object maybeTurnOffCameraOnDisconnect(int i, InterfaceC09350Kg interfaceC09350Kg) {
        C03251 c03251;
        HeraHostSharedImpl heraHostSharedImpl;
        String currentCallId;
        IHeraCallManager iHeraCallManager;
        IHeraCallManager iHeraCallManager2;
        if (interfaceC09350Kg instanceof C03251) {
            c03251 = (C03251) interfaceC09350Kg;
            int i2 = c03251.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03251.label = i2 - Integer.MIN_VALUE;
            } else {
                c03251 = new C03251(interfaceC09350Kg);
            }
        }
        Object objIsSelfVideoEnabled = c03251.result;
        C0AY c0ay = C0AY.A02;
        int i3 = c03251.label;
        if (i3 == 0) {
            C0AX.A01(objIsSelfVideoEnabled);
            PVV pvvNewBuilder = CameraActions$UnregisterCameraHardware.newBuilder();
            String strValueOf = String.valueOf(i);
            CameraActions$UnregisterCameraHardware cameraActions$UnregisterCameraHardware = (CameraActions$UnregisterCameraHardware) AbstractC51198OmT.A00(pvvNewBuilder);
            strValueOf.getClass();
            cameraActions$UnregisterCameraHardware.deviceId_ = strValueOf;
            Any anyA01 = AbstractC53362QDu.A02.A01(pvvNewBuilder.A01());
            c03251.L$0 = this;
            c03251.label = 1;
            dispatchToStore(anyA01, c03251);
            heraHostSharedImpl = this;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw AnonymousClass001.A0N();
                }
                currentCallId = (String) c03251.L$1;
                heraHostSharedImpl = (HeraHostSharedImpl) c03251.L$0;
                C0AX.A01(objIsSelfVideoEnabled);
                if (AnonymousClass001.A1U(objIsSelfVideoEnabled) && (iHeraCallManager2 = heraHostSharedImpl.callManager) != null && iHeraCallManager2.isWearableCameraActive()) {
                    WarpLog.Companion.m478d(HeraHostSharedImplKt.TAG, "Wearable camera is in use while device became disconnected. Turning off self video.");
                    heraHostSharedImpl.getEngine().getCameraApi().setCameraOn(currentCallId, false);
                }
                return C0Es.A00;
            }
            heraHostSharedImpl = (HeraHostSharedImpl) c03251.L$0;
            C0AX.A01(objIsSelfVideoEnabled);
        }
        currentCallId = heraHostSharedImpl.getEngine().getCurrentCallId();
        if (currentCallId != null && (iHeraCallManager = heraHostSharedImpl.callManager) != null) {
            c03251.L$0 = heraHostSharedImpl;
            c03251.L$1 = currentCallId;
            c03251.label = 2;
            objIsSelfVideoEnabled = iHeraCallManager.isSelfVideoEnabled(c03251);
            if (objIsSelfVideoEnabled == c0ay) {
                return c0ay;
            }
            if (AnonymousClass001.A1U(objIsSelfVideoEnabled)) {
                WarpLog.Companion.m478d(HeraHostSharedImplKt.TAG, "Wearable camera is in use while device became disconnected. Turning off self video.");
                heraHostSharedImpl.getEngine().getCameraApi().setCameraOn(currentCallId, false);
            }
        }
        return C0Es.A00;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRemoteAvailability(int i, boolean z, BTR btr) {
        AbstractC42681u7.A02(null, null, new HeraHostSharedImpl$onRemoteAvailability$$inlined$runOnQueue$1(this, null, this, i, z), this.scope, 3);
    }

    private final InterfaceC880948m runOnQueue(Function1 function1) {
        return AbstractC42681u7.A02(null, null, new C03271(function1, null), this.scope, 3);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHost
    public void configureCameraSourcesCallback(Function0 function0, Function0 function02) {
        this.toHostCamera = function0;
        this.toWearableCamera = function02;
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHost
    public Object dispatchToStore(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        if (obj instanceof Any) {
            getEngine().dispatchBlocking((Any) obj);
        } else {
            WarpLog.Companion.m486w(HeraHostSharedImplKt.TAG, AbstractC10760Rg.A0Z("Fail to dispatch action to engine: unknown class ", AbstractC50865Og0.A0r(obj)), (Throwable) null);
        }
        return C0Es.A00;
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHost
    public IHeraCallManager getCallManager() {
        return this.callManager;
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHost
    public String getDebugStats() {
        String debugStats;
        IHeraCallManager iHeraCallManager = this.callManager;
        if (iHeraCallManager == null || (debugStats = iHeraCallManager.getDebugStats()) == null) {
            debugStats = "Call manager not available";
        }
        return AbstractC10760Rg.A0x(debugStats, "\n\n", this.videoStreamsManager.getDebugStats(), this.audioStreamsManager.getDebugStats());
    }

    public final IHeraHostCallEngine getEngine() {
        IHeraHostCallEngine iHeraHostCallEngine = this.engine;
        if (iHeraHostCallEngine != null) {
            return iHeraHostCallEngine;
        }
        C24750yX.A0O("engine");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c9, code lost:
    
        if (r0.init(r4) == r3) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHost
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object init(InterfaceC09350Kg interfaceC09350Kg) {
        C03231 c03231;
        HeraHostSharedImpl heraHostSharedImpl;
        ILifecycleObserver.LifecycleListener appLifecycleListener;
        if (interfaceC09350Kg instanceof C03231) {
            c03231 = (C03231) interfaceC09350Kg;
            int i = c03231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03231.label = i - Integer.MIN_VALUE;
            } else {
                c03231 = new C03231(interfaceC09350Kg);
            }
        }
        Object obj = c03231.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c03231.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            HeraCallEngineConfigBuilder heraCallEngineConfigBuilder = this.engineConfigBuilder;
            heraCallEngineConfigBuilder.setFeatureVideoProxyFactory(new HeraHostSharedImpl$init$engineConfig$1(this));
            heraCallEngineConfigBuilder.setFeatureCameraProviderProxyFactory(new HeraHostSharedImpl$init$engineConfig$2(this));
            heraCallEngineConfigBuilder.setFeatureAudioProxyFactory(new HeraHostSharedImpl$init$engineConfig$3(this));
            heraCallEngineConfigBuilder.setFeatureCodecAvatarProxyFactory(new HeraHostSharedImpl$init$engineConfig$4(this));
            HeraCallEngineConfig heraCallEngineConfigBuild = heraCallEngineConfigBuilder.build();
            Function1 function1 = this.config.callEngineFactory;
            if (function1 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            setEngine((IHeraHostCallEngine) function1.invoke(heraCallEngineConfigBuild));
            this.remoteManagementEndpoint.setOnRemoteAvailability(new InterfaceC55741Rnh() { // from class: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl.init.2
                @Override // p000X.InterfaceC55741Rnh
                public final void onRemoteAvailability(int i3, boolean z, BTR btr) {
                    C24750yX.A0G(btr, 2);
                    HeraHostSharedImpl.this.onRemoteAvailability(i3, z, btr);
                }
            });
            IHeraHostCallEngine engine = getEngine();
            c03231.L$0 = this;
            c03231.label = 1;
            if (engine.init(c03231) != c0ay) {
                heraHostSharedImpl = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            heraHostSharedImpl = (HeraHostSharedImpl) c03231.L$0;
            C0AX.A01(obj);
            heraHostSharedImpl.appLifecycleObserver.attach();
            appLifecycleListener = heraHostSharedImpl.getEngine().getAppLifecycleListener();
            if (appLifecycleListener != null) {
                heraHostSharedImpl.appLifecycleObserver.addLifecycleListener(appLifecycleListener);
            }
            return C0Es.A00;
        }
        heraHostSharedImpl = (HeraHostSharedImpl) c03231.L$0;
        C0AX.A01(obj);
        HeraCallManager heraCallManager = new HeraCallManager(heraHostSharedImpl.getEngine(), heraHostSharedImpl.scope);
        heraHostSharedImpl.callManager = heraCallManager;
        HeraContext heraContext = heraHostSharedImpl.config.heraContext;
        String strA0t = AbstractC50863Ofy.A0t(IHeraHostEventLogger.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        IHeraHostEventLogger iHeraHostEventLogger = (IHeraHostEventLogger) heraContext.getObject(strA0t);
        if (iHeraHostEventLogger == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        heraCallManager.setCallStateLogger(iHeraHostEventLogger);
        IHeraCallManager iHeraCallManager = heraHostSharedImpl.callManager;
        if (iHeraCallManager != null) {
            c03231.L$0 = heraHostSharedImpl;
            c03231.label = 2;
        }
        heraHostSharedImpl.appLifecycleObserver.attach();
        appLifecycleListener = heraHostSharedImpl.getEngine().getAppLifecycleListener();
        if (appLifecycleListener != null) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
    
        if (r0.reset(r6) == r5) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHost
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object release(InterfaceC09350Kg interfaceC09350Kg) {
        C03261 c03261;
        HeraHostSharedImpl heraHostSharedImpl;
        IHeraHostCallEngine iHeraHostCallEngine;
        IHeraCallManager iHeraCallManager;
        if (interfaceC09350Kg instanceof C03261) {
            c03261 = (C03261) interfaceC09350Kg;
            int i = c03261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03261.label = i - Integer.MIN_VALUE;
            } else {
                c03261 = new C03261(interfaceC09350Kg);
            }
        }
        Object obj = c03261.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c03261.label;
        if (i2 == 0) {
            AbstractC50863Ofy.A1N(obj);
            AbstractC42831uN.A04(null, this.scope);
            VideoStreamsManager videoStreamsManager = this.videoStreamsManager;
            c03261.L$0 = this;
            c03261.label = 1;
            if (videoStreamsManager.release(c03261) != c0ay) {
                heraHostSharedImpl = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                heraHostSharedImpl = (HeraHostSharedImpl) c03261.L$0;
                C0AX.A01(obj);
                iHeraHostCallEngine = heraHostSharedImpl.engine;
                if (iHeraHostCallEngine != null) {
                    c03261.L$0 = heraHostSharedImpl;
                    c03261.label = 3;
                }
                iHeraCallManager = heraHostSharedImpl.callManager;
                if (iHeraCallManager != null) {
                }
                heraHostSharedImpl.appLifecycleObserver.removeLifecycleListener(null);
                heraHostSharedImpl.appLifecycleObserver.detach();
                return C0Es.A00;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw AnonymousClass001.A0N();
                }
                heraHostSharedImpl = (HeraHostSharedImpl) c03261.L$0;
                C0AX.A01(obj);
                heraHostSharedImpl.appLifecycleObserver.removeLifecycleListener(null);
                heraHostSharedImpl.appLifecycleObserver.detach();
                return C0Es.A00;
            }
            heraHostSharedImpl = (HeraHostSharedImpl) c03261.L$0;
            C0AX.A01(obj);
            iHeraCallManager = heraHostSharedImpl.callManager;
            if (iHeraCallManager != null) {
                c03261.L$0 = heraHostSharedImpl;
                c03261.label = 4;
                if (iHeraCallManager.release(c03261) == c0ay) {
                    return c0ay;
                }
            }
            heraHostSharedImpl.appLifecycleObserver.removeLifecycleListener(null);
            heraHostSharedImpl.appLifecycleObserver.detach();
            return C0Es.A00;
        }
        heraHostSharedImpl = (HeraHostSharedImpl) c03261.L$0;
        C0AX.A01(obj);
        AudioStreamsManager audioStreamsManager = heraHostSharedImpl.audioStreamsManager;
        c03261.L$0 = heraHostSharedImpl;
        c03261.label = 2;
        audioStreamsManager.release(c03261);
        iHeraHostCallEngine = heraHostSharedImpl.engine;
        if (iHeraHostCallEngine != null) {
        }
        iHeraCallManager = heraHostSharedImpl.callManager;
        if (iHeraCallManager != null) {
        }
        heraHostSharedImpl.appLifecycleObserver.removeLifecycleListener(null);
        heraHostSharedImpl.appLifecycleObserver.detach();
        return C0Es.A00;
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHost
    public void setCameraOutputSurface(Surface surface, int i, int i2) {
        this.videoStreamsManager.setCameraOutputSurface(surface, i, i2);
    }

    public final void setEngine(IHeraHostCallEngine iHeraHostCallEngine) {
        C24750yX.A0G(iHeraHostCallEngine, 0);
        this.engine = iHeraHostCallEngine;
    }
}
