package com.facebook.wearable.common.comms.hera.shared.engine;

import android.content.Context;
import com.facebook.wearable.common.comms.hera.shared.engine.config.HeraCallEngineConfig;
import com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint;
import com.meta.hera.engine.device.Device;
import com.meta.hera.engine.device.PhonePeripheralState;
import com.meta.wearable.comms.calling.hera.engine.base.Any;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraApi;
import com.meta.wearable.comms.calling.hera.engine.consensus.DataListener;
import com.meta.wearable.comms.calling.hera.engine.consensus.EngineEnhancerPrimary;
import com.meta.wearable.comms.calling.hera.engine.device.FeatureDeviceProxy;
import kotlin.Deprecated;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0M7;
import p000X.C0RU;
import p000X.C20050pB;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC55742Rni;
import p000X.InterfaceC56071RvL;
import p000X.InterfaceC56183RxX;

@Deprecated(message = "use new delegation pattern [WarpEngineXXX] instead")
/* loaded from: classes10.dex */
public abstract class HeraNativeHostCallEngine extends HeraNativeCallEngine implements IHeraHostCallEngine {
    public static final Companion Companion = new Companion();
    public static boolean haveNativeLibrariesLoaded;
    public Context activityContext;
    public final InterfaceC56183RxX alwaysOnRelay;
    public final ILifecycleObserver.LifecycleListener appLifecycleListener;
    public final CallCoordinationBroadcaster broadcaster;
    public final C0K4 cameraApi$delegate;
    public final HeraCallEngineConfig config;
    public final IRemoteRtcEndpoint connection;
    public final FeatureDeviceProxy deviceProxy;
    public EngineEnhancerPrimary primary;
    public final DataListener primaryListener;
    public final InterfaceC55742Rni remoteManagementEndpoint;
    public final IRemoteRtcEndpoint remoteRtcEndpoint;
    public final InterfaceC56071RvL remoteRtcEndpointListener;

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeHostCallEngine", m489f = "HeraNativeHostCallEngine.kt", i = {0}, m490l = {92}, m491m = "constructModules$suspendImpl", n = {"$this"}, s = {"L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeHostCallEngine$constructModules$1 */
    public final class C03071 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03071(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            HeraNativeHostCallEngine.constructModules$suspendImpl((HeraNativeHostCallEngine) null, (InterfaceC09350Kg) this);
            throw C0RU.createAndThrow();
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeHostCallEngine", m489f = "HeraNativeHostCallEngine.kt", i = {0}, m490l = {66}, m491m = "init$suspendImpl", n = {"$this"}, s = {"L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeHostCallEngine$init$1 */
    public final class C03081 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03081(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            HeraNativeHostCallEngine.init$suspendImpl((HeraNativeHostCallEngine) null, (InterfaceC09350Kg) this);
            throw C0RU.createAndThrow();
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeHostCallEngine", m489f = "HeraNativeHostCallEngine.kt", i = {}, m490l = {79}, m491m = "loadNativeLibraries$suspendImpl", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeHostCallEngine$loadNativeLibraries$1 */
    public final class C03091 extends C0M7 {
        public int label;
        public /* synthetic */ Object result;

        public C03091(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeraNativeHostCallEngine.loadNativeLibraries$suspendImpl((HeraNativeHostCallEngine) null, (InterfaceC09350Kg) this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeHostCallEngine", m489f = "HeraNativeHostCallEngine.kt", i = {0}, m490l = {97}, m491m = "registerModules$suspendImpl", n = {"$this"}, s = {"L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeHostCallEngine$registerModules$1 */
    public final class C03101 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03101(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            HeraNativeHostCallEngine.registerModules$suspendImpl((HeraNativeHostCallEngine) null, (InterfaceC09350Kg) this);
            throw C0RU.createAndThrow();
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeHostCallEngine", m489f = "HeraNativeHostCallEngine.kt", i = {0}, m490l = {102}, m491m = "setupModules$suspendImpl", n = {"$this"}, s = {"L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeHostCallEngine$setupModules$1 */
    public final class C03111 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03111(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            HeraNativeHostCallEngine.setupModules$suspendImpl((HeraNativeHostCallEngine) null, (InterfaceC09350Kg) this);
            throw C0RU.createAndThrow();
        }
    }

    public HeraNativeHostCallEngine(HeraCallEngineConfig heraCallEngineConfig) {
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object constructModules$suspendImpl(HeraNativeHostCallEngine heraNativeHostCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
        C03071 c03071;
        if (interfaceC09350Kg instanceof C03071) {
            c03071 = (C03071) interfaceC09350Kg;
            int i = c03071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03071.label = i - Integer.MIN_VALUE;
            } else {
                c03071 = heraNativeHostCallEngine.new C03071(interfaceC09350Kg);
            }
        }
        Object obj = c03071.result;
        int i2 = c03071.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            c03071.L$0 = heraNativeHostCallEngine;
            c03071.label = 1;
            HeraNativeCallEngine.constructModules$suspendImpl(heraNativeHostCallEngine, c03071);
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        EngineEnhancerPrimary.CppProxy.create();
        throw AnonymousClass001.A0R("setPrimary");
    }

    public static /* synthetic */ void getDeviceProxy$annotations() {
    }

    public static /* synthetic */ void getPrimaryListener$annotations() {
    }

    public static /* synthetic */ void getRemoteRtcEndpointListener$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object init$suspendImpl(HeraNativeHostCallEngine heraNativeHostCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
        C03081 c03081;
        if (interfaceC09350Kg instanceof C03081) {
            c03081 = (C03081) interfaceC09350Kg;
            int i = c03081.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03081.label = i - Integer.MIN_VALUE;
            } else {
                c03081 = heraNativeHostCallEngine.new C03081(interfaceC09350Kg);
            }
        }
        Object obj = c03081.result;
        int i2 = c03081.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            c03081.L$0 = heraNativeHostCallEngine;
            c03081.label = 1;
            HeraNativeCallEngine.init$suspendImpl(heraNativeHostCallEngine, c03081);
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        throw AnonymousClass001.A0R("getConnection");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object loadNativeLibraries$suspendImpl(HeraNativeHostCallEngine heraNativeHostCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
        C03091 c03091;
        if (interfaceC09350Kg instanceof C03091) {
            c03091 = (C03091) interfaceC09350Kg;
            int i = c03091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03091.label = i - Integer.MIN_VALUE;
            } else {
                c03091 = heraNativeHostCallEngine.new C03091(interfaceC09350Kg);
            }
        }
        Object obj = c03091.result;
        int i2 = c03091.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            c03091.label = 1;
            HeraNativeCallEngine.loadNativeLibraries$suspendImpl(heraNativeHostCallEngine, c03091);
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        if (!haveNativeLibrariesLoaded) {
            C20050pB.loadLibrary("callengineconsensus");
            haveNativeLibrariesLoaded = true;
        }
        return C0Es.A00;
    }

    private final void registerHostDevice() {
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object registerModules$suspendImpl(HeraNativeHostCallEngine heraNativeHostCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
        C03101 c03101;
        if (interfaceC09350Kg instanceof C03101) {
            c03101 = (C03101) interfaceC09350Kg;
            int i = c03101.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03101.label = i - Integer.MIN_VALUE;
            } else {
                c03101 = heraNativeHostCallEngine.new C03101(interfaceC09350Kg);
            }
        }
        Object obj = c03101.result;
        int i2 = c03101.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            c03101.L$0 = heraNativeHostCallEngine;
            c03101.label = 1;
            HeraNativeCallEngine.registerModules$suspendImpl(heraNativeHostCallEngine, c03101);
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        throw AnonymousClass001.A0R("getEngine");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object setupModules$suspendImpl(HeraNativeHostCallEngine heraNativeHostCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
        C03111 c03111;
        if (interfaceC09350Kg instanceof C03111) {
            c03111 = (C03111) interfaceC09350Kg;
            int i = c03111.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03111.label = i - Integer.MIN_VALUE;
            } else {
                c03111 = heraNativeHostCallEngine.new C03111(interfaceC09350Kg);
            }
        }
        Object obj = c03111.result;
        int i2 = c03111.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            c03111.L$0 = heraNativeHostCallEngine;
            c03111.label = 1;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        throw AnonymousClass001.A0R("getFeatureDevice");
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeCallEngine
    public Object constructModules(InterfaceC09350Kg interfaceC09350Kg) {
        throw C0RU.createAndThrow();
    }

    public abstract void dispatch(Any any);

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine
    public abstract Context getActivityContext();

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine
    public abstract ILifecycleObserver.LifecycleListener getAppLifecycleListener();

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine
    public abstract FeatureCameraApi getCameraApi();

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine
    public abstract IRemoteRtcEndpoint getConnection();

    public abstract Device getDeviceInfo();

    public abstract FeatureDeviceProxy getDeviceProxy();

    public abstract PhonePeripheralState getPhonePeripheralState();

    public abstract EngineEnhancerPrimary getPrimary();

    public abstract DataListener getPrimaryListener();

    public abstract InterfaceC56071RvL getRemoteRtcEndpointListener();

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeCallEngine, p000X.InterfaceC55849Rr0
    public Object init(InterfaceC09350Kg interfaceC09350Kg) {
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeCallEngine
    public Object loadNativeLibraries(InterfaceC09350Kg interfaceC09350Kg) {
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeCallEngine
    public Object registerModules(InterfaceC09350Kg interfaceC09350Kg) {
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine
    public abstract void setActivityContext(Context context);

    public abstract void setPrimary(EngineEnhancerPrimary engineEnhancerPrimary);

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeCallEngine
    public Object setupModules(InterfaceC09350Kg interfaceC09350Kg) {
        throw C0RU.createAndThrow();
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }
}
