package com.facebook.wearable.common.comms.hera.shared.engine;

import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.wearable.common.comms.hera.shared.context.HeraContext;
import com.facebook.wearable.common.comms.hera.shared.engine.config.HeraCallEngineConfig;
import com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudio;
import com.meta.wearable.comms.calling.hera.engine.base.Any;
import com.meta.wearable.comms.calling.hera.engine.base.Engine;
import com.meta.wearable.comms.calling.hera.engine.base.EngineEnhancerRecorder;
import com.meta.wearable.comms.calling.hera.engine.base.EngineFactory;
import com.meta.wearable.comms.calling.hera.engine.base.EngineState;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCamera;
import com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatar;
import com.meta.wearable.comms.calling.hera.engine.core.FeatureCore;
import com.meta.wearable.comms.calling.hera.engine.device.FeatureDevice;
import com.meta.wearable.comms.calling.hera.engine.video.FeatureVideo;
import com.meta.wearable.comms.calling.hera.engine.videoescalation.FeatureVideoEscalation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC42501to;
import p000X.AbstractC42831uN;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0M7;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0WF;
import p000X.C18Q;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C4D0;
import p000X.C8RU;
import p000X.HZ8;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12090Wz;
import p000X.InterfaceC44808L6n;

/* loaded from: classes10.dex */
public class HeraNativeCallEngine implements IHeraCallEngine {
    public static final Companion Companion = new Companion();
    public static boolean haveNativeLibrariesLoaded;
    public final HeraCallEngineConfig config;
    public Engine engine;
    public FeatureAudio featureAudio;
    public FeatureCamera featureCamera;
    public FeatureCodecAvatar featureCodecAvatar;
    public FeatureCore featureCore;
    public FeatureDevice featureDevice;
    public FeatureVideo featureVideo;
    public FeatureVideoEscalation featureVideoEscalation;
    public EngineEnhancerRecorder recorder;
    public final C4D0 scope;
    public final C0K4 stateFlow$delegate;
    public final InterfaceC44808L6n waitable;

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeCallEngine", m489f = "HeraNativeCallEngine.kt", i = {0, 1, 2, 3}, m490l = {84, 88, Kaleidoscope.DANGEROUS_THREAT_SCORE, 92}, m491m = "init$suspendImpl", n = {"$this", "$this", "$this", "$this"}, s = {"L$0", "L$0", "L$0", "L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeCallEngine$init$1 */
    public final class C03051 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03051(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeraNativeCallEngine.init$suspendImpl(HeraNativeCallEngine.this, this);
        }
    }

    public HeraNativeCallEngine(HeraCallEngineConfig heraCallEngineConfig, C4D0 c4d0, InterfaceC44808L6n interfaceC44808L6n) {
        C18Q.A0W(heraCallEngineConfig, c4d0, interfaceC44808L6n);
        this.config = heraCallEngineConfig;
        this.scope = c4d0;
        this.waitable = interfaceC44808L6n;
        this.stateFlow$delegate = AnonymousClass016.A00(C0RG.A0C, new HeraNativeCallEngine$stateFlow$2(this));
    }

    public static /* synthetic */ Object constructModules$suspendImpl(HeraNativeCallEngine heraNativeCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
        heraNativeCallEngine.setFeatureCore(FeatureCore.CppProxy.create(heraNativeCallEngine.getEngine()));
        heraNativeCallEngine.setFeatureAudio(FeatureAudio.CppProxy.create(heraNativeCallEngine.getEngine()));
        heraNativeCallEngine.setFeatureCamera(FeatureCamera.CppProxy.create(heraNativeCallEngine.getEngine()));
        heraNativeCallEngine.setFeatureVideo(FeatureVideo.CppProxy.create(heraNativeCallEngine.getEngine()));
        heraNativeCallEngine.setFeatureDevice(FeatureDevice.CppProxy.create(heraNativeCallEngine.getEngine()));
        heraNativeCallEngine.setFeatureVideoEscalation(FeatureVideoEscalation.CppProxy.create(heraNativeCallEngine.getEngine()));
        heraNativeCallEngine.setFeatureCodecAvatar(FeatureCodecAvatar.CppProxy.create(heraNativeCallEngine.getEngine()));
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object init$suspendImpl(HeraNativeCallEngine heraNativeCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
        C03051 c03051;
        HeraCallEngineConfig heraCallEngineConfig;
        if (interfaceC09350Kg instanceof C03051) {
            c03051 = (C03051) interfaceC09350Kg;
            int i = c03051.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03051.label = i - Integer.MIN_VALUE;
            } else {
                c03051 = heraNativeCallEngine.new C03051(interfaceC09350Kg);
            }
        }
        Object obj = c03051.result;
        int i2 = c03051.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (heraNativeCallEngine.engine == null) {
                c03051.L$0 = heraNativeCallEngine;
                c03051.label = 1;
                loadNativeLibraries$suspendImpl(heraNativeCallEngine, c03051);
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                heraNativeCallEngine = (HeraNativeCallEngine) c03051.L$0;
                C0AX.A01(obj);
                c03051.L$0 = heraNativeCallEngine;
                c03051.label = 3;
                c03051.L$0 = heraNativeCallEngine;
                c03051.label = 4;
                registerModules$suspendImpl(heraNativeCallEngine, c03051);
                heraCallEngineConfig = heraNativeCallEngine.config;
                if (heraCallEngineConfig.enableRecorder) {
                }
                heraNativeCallEngine.getEngine().init();
                HZ8 hz8 = (HZ8) heraNativeCallEngine.waitable;
                hz8.A00.set(true);
                hz8.A01.D60(true);
                return C0Es.A00;
            }
            if (i2 == 3) {
                heraNativeCallEngine = (HeraNativeCallEngine) c03051.L$0;
                C0AX.A01(obj);
                c03051.L$0 = heraNativeCallEngine;
                c03051.label = 4;
                registerModules$suspendImpl(heraNativeCallEngine, c03051);
                heraCallEngineConfig = heraNativeCallEngine.config;
                if (heraCallEngineConfig.enableRecorder) {
                }
                heraNativeCallEngine.getEngine().init();
                HZ8 hz82 = (HZ8) heraNativeCallEngine.waitable;
                hz82.A00.set(true);
                hz82.A01.D60(true);
                return C0Es.A00;
            }
            if (i2 != 4) {
                throw AnonymousClass001.A0N();
            }
            heraNativeCallEngine = (HeraNativeCallEngine) c03051.L$0;
            C0AX.A01(obj);
            heraCallEngineConfig = heraNativeCallEngine.config;
            if (heraCallEngineConfig.enableRecorder) {
                heraNativeCallEngine.recorder = EngineEnhancerRecorder.CppProxy.create(heraCallEngineConfig.tag, (short) 200);
                Engine engine = heraNativeCallEngine.getEngine();
                EngineEnhancerRecorder engineEnhancerRecorder = heraNativeCallEngine.recorder;
                if (engineEnhancerRecorder == null) {
                    C24750yX.A0O("recorder");
                    throw C0RU.createAndThrow();
                }
                engine.attachEnhancer(engineEnhancerRecorder.getEnhancer());
            }
            heraNativeCallEngine.getEngine().init();
            HZ8 hz822 = (HZ8) heraNativeCallEngine.waitable;
            hz822.A00.set(true);
            hz822.A01.D60(true);
            return C0Es.A00;
        }
        heraNativeCallEngine = (HeraNativeCallEngine) c03051.L$0;
        C0AX.A01(obj);
        heraNativeCallEngine.setEngine(EngineFactory.CppProxy.create());
        c03051.L$0 = heraNativeCallEngine;
        c03051.label = 2;
        constructModules$suspendImpl(heraNativeCallEngine, c03051);
        c03051.L$0 = heraNativeCallEngine;
        c03051.label = 3;
        c03051.L$0 = heraNativeCallEngine;
        c03051.label = 4;
        registerModules$suspendImpl(heraNativeCallEngine, c03051);
        heraCallEngineConfig = heraNativeCallEngine.config;
        if (heraCallEngineConfig.enableRecorder) {
        }
        heraNativeCallEngine.getEngine().init();
        HZ8 hz8222 = (HZ8) heraNativeCallEngine.waitable;
        hz8222.A00.set(true);
        hz8222.A01.D60(true);
        return C0Es.A00;
    }

    public static /* synthetic */ Object loadNativeLibraries$suspendImpl(HeraNativeCallEngine heraNativeCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
        if (!haveNativeLibrariesLoaded) {
            C20050pB.loadLibrary("callenginebase");
            C20050pB.loadLibrary("callenginecore");
            C20050pB.loadLibrary("callengineaudio");
            C20050pB.loadLibrary("callenginecamera");
            C20050pB.loadLibrary("callenginedevice");
            C20050pB.loadLibrary("callenginevideo");
            C20050pB.loadLibrary("callenginevideoescalation");
            C20050pB.loadLibrary("callenginecodecavatar");
            haveNativeLibrariesLoaded = true;
        }
        return C0Es.A00;
    }

    public static /* synthetic */ Object registerModules$suspendImpl(HeraNativeCallEngine heraNativeCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
        heraNativeCallEngine.getEngine().registerModule(heraNativeCallEngine.getFeatureCore().getModule());
        heraNativeCallEngine.getEngine().registerModule(heraNativeCallEngine.getFeatureAudio().getModule());
        heraNativeCallEngine.getEngine().registerModule(heraNativeCallEngine.getFeatureCamera().getModule());
        heraNativeCallEngine.getEngine().registerModule(heraNativeCallEngine.getFeatureVideo().getModule());
        heraNativeCallEngine.getEngine().registerModule(heraNativeCallEngine.getFeatureDevice().getModule());
        heraNativeCallEngine.getEngine().registerModule(heraNativeCallEngine.getFeatureVideoEscalation().getModule());
        heraNativeCallEngine.getEngine().registerModule(heraNativeCallEngine.getFeatureCodecAvatar().getModule());
        return C0Es.A00;
    }

    public Object constructModules(InterfaceC09350Kg interfaceC09350Kg) {
        return constructModules$suspendImpl(this, interfaceC09350Kg);
    }

    @Override // p000X.InterfaceC55782RpU
    public void dispatchBlocking(Any any) {
        C24750yX.A0G(any, 0);
        synchronized (getEngine()) {
            getEngine().dispatchBlocking(any);
        }
    }

    public final Engine getEngine() {
        Engine engine = this.engine;
        if (engine != null) {
            return engine;
        }
        C24750yX.A0O("engine");
        throw C0RU.createAndThrow();
    }

    public final FeatureAudio getFeatureAudio() {
        FeatureAudio featureAudio = this.featureAudio;
        if (featureAudio != null) {
            return featureAudio;
        }
        C24750yX.A0O("featureAudio");
        throw C0RU.createAndThrow();
    }

    public final FeatureCamera getFeatureCamera() {
        FeatureCamera featureCamera = this.featureCamera;
        if (featureCamera != null) {
            return featureCamera;
        }
        C24750yX.A0O("featureCamera");
        throw C0RU.createAndThrow();
    }

    public final FeatureCodecAvatar getFeatureCodecAvatar() {
        FeatureCodecAvatar featureCodecAvatar = this.featureCodecAvatar;
        if (featureCodecAvatar != null) {
            return featureCodecAvatar;
        }
        C24750yX.A0O("featureCodecAvatar");
        throw C0RU.createAndThrow();
    }

    public final FeatureCore getFeatureCore() {
        FeatureCore featureCore = this.featureCore;
        if (featureCore != null) {
            return featureCore;
        }
        C24750yX.A0O("featureCore");
        throw C0RU.createAndThrow();
    }

    public final FeatureDevice getFeatureDevice() {
        FeatureDevice featureDevice = this.featureDevice;
        if (featureDevice != null) {
            return featureDevice;
        }
        C24750yX.A0O("featureDevice");
        throw C0RU.createAndThrow();
    }

    public final FeatureVideo getFeatureVideo() {
        FeatureVideo featureVideo = this.featureVideo;
        if (featureVideo != null) {
            return featureVideo;
        }
        C24750yX.A0O("featureVideo");
        throw C0RU.createAndThrow();
    }

    public final FeatureVideoEscalation getFeatureVideoEscalation() {
        FeatureVideoEscalation featureVideoEscalation = this.featureVideoEscalation;
        if (featureVideoEscalation != null) {
            return featureVideoEscalation;
        }
        C24750yX.A0O("featureVideoEscalation");
        throw C0RU.createAndThrow();
    }

    public Function2 getImmediateStateFlowChangeCallback() {
        return null;
    }

    @Override // p000X.InterfaceC55927Rsd
    public EngineState getState() {
        EngineState stateBlocking = getEngine().getStateBlocking();
        C24750yX.A0C(stateBlocking);
        return stateBlocking;
    }

    @Override // p000X.InterfaceC55927Rsd
    public C0WF getStateFlow() {
        return (C0WF) this.stateFlow$delegate.getValue();
    }

    @Override // p000X.InterfaceC55927Rsd
    public C0WF getStateFlowOpt() {
        return getStateFlow();
    }

    @Override // p000X.InterfaceC55927Rsd
    public InterfaceC12090Wz getStateFlowOptNonConflated() {
        return getStateFlow();
    }

    @Override // p000X.InterfaceC55849Rr0
    public Object init(InterfaceC09350Kg interfaceC09350Kg) {
        return init$suspendImpl(this, interfaceC09350Kg);
    }

    public Object loadNativeLibraries(InterfaceC09350Kg interfaceC09350Kg) {
        return loadNativeLibraries$suspendImpl(this, interfaceC09350Kg);
    }

    public Object registerModules(InterfaceC09350Kg interfaceC09350Kg) {
        return registerModules$suspendImpl(this, interfaceC09350Kg);
    }

    @Override // p000X.InterfaceC55849Rr0
    public Object reset(InterfaceC09350Kg interfaceC09350Kg) {
        return C0Es.A00;
    }

    public final void setEngine(Engine engine) {
        C24750yX.A0G(engine, 0);
        this.engine = engine;
    }

    public final void setFeatureAudio(FeatureAudio featureAudio) {
        C24750yX.A0G(featureAudio, 0);
        this.featureAudio = featureAudio;
    }

    public final void setFeatureCamera(FeatureCamera featureCamera) {
        C24750yX.A0G(featureCamera, 0);
        this.featureCamera = featureCamera;
    }

    public final void setFeatureCodecAvatar(FeatureCodecAvatar featureCodecAvatar) {
        C24750yX.A0G(featureCodecAvatar, 0);
        this.featureCodecAvatar = featureCodecAvatar;
    }

    public final void setFeatureCore(FeatureCore featureCore) {
        C24750yX.A0G(featureCore, 0);
        this.featureCore = featureCore;
    }

    public final void setFeatureDevice(FeatureDevice featureDevice) {
        C24750yX.A0G(featureDevice, 0);
        this.featureDevice = featureDevice;
    }

    public final void setFeatureVideo(FeatureVideo featureVideo) {
        C24750yX.A0G(featureVideo, 0);
        this.featureVideo = featureVideo;
    }

    public final void setFeatureVideoEscalation(FeatureVideoEscalation featureVideoEscalation) {
        C24750yX.A0G(featureVideoEscalation, 0);
        this.featureVideoEscalation = featureVideoEscalation;
    }

    public void setImmediateStateFlowChangeCallback(Function2 function2) {
    }

    public Object setupModules(InterfaceC09350Kg interfaceC09350Kg) {
        return C0Es.A00;
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HeraNativeCallEngine(HeraCallEngineConfig heraCallEngineConfig, C4D0 c4d0, InterfaceC44808L6n interfaceC44808L6n, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            HeraContext heraContext = heraCallEngineConfig.heraContext;
            String strA0t = AbstractC50863Ofy.A0t(C4D0.class);
            if (strA0t != null) {
                c4d0 = (C4D0) heraContext.getObject(strA0t);
                if (c4d0 == null) {
                    AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                    c4d0 = AbstractC42831uN.A02(C8RU.A01);
                }
            } else {
                throw AnonymousClass001.A0O();
            }
        }
        this(heraCallEngineConfig, c4d0, (i & 4) != 0 ? new HZ8() : interfaceC44808L6n);
    }
}
