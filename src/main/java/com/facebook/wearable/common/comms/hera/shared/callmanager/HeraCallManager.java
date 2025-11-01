package com.facebook.wearable.common.comms.hera.shared.callmanager;

import android.util.Log;
import android.util.LruCache;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.HeraCallEngineStateKt;
import com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.intf.CallStartInfo;
import com.facebook.wearable.common.comms.hera.shared.intf.Camera;
import com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.Call;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallCoreState;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallIntent;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.Participant;
import com.meta.hera.engine.device.Device;
import com.meta.hera.engine.device.DevicePeripheralState;
import com.meta.hera.engine.device.DeviceState;
import com.meta.warp.core.api.engine.camera.CallCameraState;
import com.meta.warp.core.api.engine.camera.CameraHardware;
import com.meta.warp.core.api.engine.camera.CameraState;
import com.meta.warp.core.api.engine.video.VideoCallParticipantState;
import com.meta.warp.core.api.engine.video.VideoCallState;
import com.meta.warp.core.api.engine.video.VideoState;
import com.meta.wearable.comms.calling.hera.engine.base.Any;
import com.meta.wearable.comms.calling.hera.engine.base.EngineState;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC07350Aj;
import p000X.AbstractC07440Ax;
import p000X.AbstractC102924rJ;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC18280lx;
import p000X.AbstractC36434HSp;
import p000X.AbstractC42681u7;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51201Oma;
import p000X.AbstractC51247OoR;
import p000X.AbstractC53341QCx;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass189;
import p000X.C03R;
import p000X.C07320Ag;
import p000X.C0AR;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0B1;
import p000X.C0B4;
import p000X.C0Es;
import p000X.C0M7;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0WF;
import p000X.C0Yb;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C20440pp;
import p000X.C24750yX;
import p000X.C42911uX;
import p000X.C48M;
import p000X.C4D0;
import p000X.C51208Omi;
import p000X.EnumC51294Oph;
import p000X.HZG;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12090Wz;
import p000X.InterfaceC17470kT;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.InterfaceC880948m;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class HeraCallManager implements IHeraCallManager {
    public EngineState cachedState;
    public final Set callStateEventListeners;
    public final C48M callStateEventListenersMutex;
    public String cameraDebugStats;
    public final Set cameraStateEventListeners;
    public final C0WF currentCallFlow;
    public final Set deviceStateEventListeners;
    public final IHeraHostCallEngine engine;
    public IHeraHostEventLogger eventLogger;
    public InterfaceC880948m job;
    public final Set peerVideoStreamEventListeners;
    public String pendingActiveCameraId;
    public String pendingActiveDeviceId;
    public String pendingCameraId;
    public String pendingDeviceId;
    public final C4D0 scope;

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$addCallStateEventListener$1", m489f = "HeraCallManager.kt", i = {0, 1}, m490l = {506, 91}, m491m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$addCallStateEventListener$1 */
    public final class C02901 extends C0NU implements Function2 {
        public final /* synthetic */ IHeraCallEngineStateListener.ICallStateListener $listener;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02901(IHeraCallEngineStateListener.ICallStateListener iCallStateListener, InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
            this.$listener = iCallStateListener;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            return HeraCallManager.this.new C02901(this.$listener, interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C4D0 c4d0, InterfaceC09350Kg interfaceC09350Kg) {
            return ((C02901) create(c4d0, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) throws Throwable {
            HeraCallManager heraCallManager;
            C48M c48m;
            IHeraCallEngineStateListener.ICallStateListener iCallStateListener;
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            try {
                if (i == 0) {
                    AbstractC50863Ofy.A1N(obj);
                    heraCallManager = HeraCallManager.this;
                    c48m = heraCallManager.callStateEventListenersMutex;
                    iCallStateListener = this.$listener;
                    this.L$0 = c48m;
                    this.L$1 = heraCallManager;
                    this.L$2 = iCallStateListener;
                    this.label = 1;
                    if (c48m.Bej(this) == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        c48m = (C48M) this.L$0;
                        try {
                            C0AX.A01(obj);
                            C0Es c0Es = C0Es.A00;
                            c48m.DGa(null);
                            return c0Es;
                        } catch (Throwable th) {
                            th = th;
                            c48m.DGa(null);
                            throw th;
                        }
                    }
                    iCallStateListener = (IHeraCallEngineStateListener.ICallStateListener) this.L$2;
                    heraCallManager = (HeraCallManager) this.L$1;
                    c48m = (C48M) this.L$0;
                    AbstractC50863Ofy.A1N(obj);
                }
                heraCallManager.callStateEventListeners.add(iCallStateListener);
                CallCoreState callCoreStateA00 = AbstractC51201Oma.A00(heraCallManager.engine.getState());
                InterfaceC56206RyA interfaceC56206RyA = callCoreStateA00 != null ? callCoreStateA00.calls_ : null;
                if (interfaceC56206RyA != null && AbstractC165607oQ.A1b(interfaceC56206RyA)) {
                    Call call = (Call) AbstractC12100Xa.A0U(interfaceC56206RyA);
                    String str = call.id_;
                    C24750yX.A0C(str);
                    CallIntent callIntent = call.intent_;
                    if (callIntent == null) {
                        callIntent = CallIntent.DEFAULT_INSTANCE;
                    }
                    CallStartInfo callStartInfo = new CallStartInfo(callIntent.startWithVideo_);
                    this.L$0 = c48m;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 2;
                    if (iCallStateListener.onCallStart(str, callStartInfo, this) == c0ay) {
                        return c0ay;
                    }
                }
                C0Es c0Es2 = C0Es.A00;
                c48m.DGa(null);
                return c0Es2;
            } catch (Throwable th2) {
                th = th2;
                c48m.DGa(null);
                throw th;
            }
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handleCallStateChange$1", m489f = "HeraCallManager.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 3, 3}, m490l = {506, 230, 518, 243}, m491m = "invokeSuspend", n = {"prevCall", "call", "$this$withLock_u24default$iv", "prevCall", "call", "$this$withLock_u24default$iv", "call", "$this$withLock_u24default$iv", "call", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handleCallStateChange$1 */
    public final class C02911 extends C0NU implements Function2 {
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;

        public C02911(InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            C02911 c02911 = HeraCallManager.this.new C02911(interfaceC09350Kg);
            c02911.L$0 = obj;
            return c02911;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C03R c03r, InterfaceC09350Kg interfaceC09350Kg) {
            return ((C02911) create(c03r, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:110:0x00b3 A[Catch: all -> 0x00cf, TryCatch #3 {all -> 0x00cf, blocks: (B:108:0x00ad, B:110:0x00b3), top: B:153:0x00ad }] */
        /* JADX WARN: Removed duplicated region for block: B:120:0x00db A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:127:0x0106 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:131:0x0113 A[Catch: all -> 0x013b, TryCatch #1 {all -> 0x013b, blocks: (B:129:0x010d, B:131:0x0113, B:133:0x0122, B:134:0x0124), top: B:151:0x010d }] */
        /* JADX WARN: Removed duplicated region for block: B:144:0x014b  */
        /* JADX WARN: Type inference failed for: r7v0 */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v11 */
        /* JADX WARN: Type inference failed for: r7v2, types: [X.48M] */
        /* JADX WARN: Type inference failed for: r7v5, types: [X.48M, java.lang.Object] */
        @Override // p000X.AbstractC09620Lt
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Call call;
            Call call2;
            HeraCallManager heraCallManager;
            C48M c48m;
            Iterator it;
            HeraCallManager heraCallManager2;
            Object objBej;
            C48M c48m2;
            Iterator it2;
            HeraCallManager heraCallManager3;
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            ?? r7 = 2;
            try {
                try {
                    if (i == 0) {
                        C0AX.A01(obj);
                        C03R c03r = (C03R) this.L$0;
                        call = (Call) c03r.first;
                        call2 = (Call) c03r.second;
                        if ((call != null && call2 == null) || (call != null && call2 != null && !C24750yX.areEqual(call.id_, call2.id_))) {
                            HeraCallManager.this.callStateEventListeners.size();
                            heraCallManager = HeraCallManager.this;
                            heraCallManager.pendingActiveCameraId = null;
                            heraCallManager.pendingActiveDeviceId = null;
                            heraCallManager.pendingDeviceId = null;
                            heraCallManager.pendingCameraId = null;
                            c48m = heraCallManager.callStateEventListenersMutex;
                            this.L$0 = call;
                            this.L$1 = call2;
                            this.L$2 = c48m;
                            this.L$3 = heraCallManager;
                            this.label = 1;
                            if (c48m.Bej(this) == c0ay) {
                                return c0ay;
                            }
                        }
                        if (call == null) {
                            HeraCallManager.this.callStateEventListeners.size();
                            heraCallManager2 = HeraCallManager.this;
                            C48M c48m3 = heraCallManager2.callStateEventListenersMutex;
                            this.L$0 = call2;
                            this.L$1 = c48m3;
                            this.L$2 = heraCallManager2;
                            this.L$3 = null;
                            this.label = 3;
                            objBej = c48m3.Bej(this);
                            c48m2 = c48m3;
                            if (objBej == c0ay) {
                            }
                            it2 = heraCallManager2.callStateEventListeners.iterator();
                            r7 = c48m2;
                            while (it2.hasNext()) {
                            }
                            r7.DGa(null);
                            heraCallManager3 = HeraCallManager.this;
                            if (heraCallManager3.pendingActiveCameraId != null) {
                            }
                            return C0Es.A00;
                        }
                        HeraCallManager.this.callStateEventListeners.size();
                        heraCallManager2 = HeraCallManager.this;
                        C48M c48m32 = heraCallManager2.callStateEventListenersMutex;
                        this.L$0 = call2;
                        this.L$1 = c48m32;
                        this.L$2 = heraCallManager2;
                        this.L$3 = null;
                        this.label = 3;
                        objBej = c48m32.Bej(this);
                        c48m2 = c48m32;
                        if (objBej == c0ay) {
                        }
                        it2 = heraCallManager2.callStateEventListeners.iterator();
                        r7 = c48m2;
                        while (it2.hasNext()) {
                        }
                        r7.DGa(null);
                        heraCallManager3 = HeraCallManager.this;
                        if (heraCallManager3.pendingActiveCameraId != null) {
                        }
                        return C0Es.A00;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            it = (Iterator) this.L$3;
                            c48m = (C48M) this.L$2;
                            call2 = (Call) this.L$1;
                            call = (Call) this.L$0;
                            C0AX.A01(obj);
                            while (it.hasNext()) {
                                try {
                                    IHeraCallEngineStateListener.ICallStateListener iCallStateListener = (IHeraCallEngineStateListener.ICallStateListener) it.next();
                                    String str = call.id_;
                                    C24750yX.A0C(str);
                                    this.L$0 = call;
                                    this.L$1 = call2;
                                    this.L$2 = c48m;
                                    this.L$3 = it;
                                    this.label = 2;
                                    if (iCallStateListener.onCallEnd(str, this) == c0ay) {
                                        return c0ay;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    c48m.DGa(null);
                                    throw th;
                                }
                            }
                            c48m.DGa(null);
                            if ((call == null && call2 != null) || (call != null && call2 != null && !C24750yX.areEqual(call.id_, call2.id_))) {
                                HeraCallManager.this.callStateEventListeners.size();
                                heraCallManager2 = HeraCallManager.this;
                                C48M c48m322 = heraCallManager2.callStateEventListenersMutex;
                                this.L$0 = call2;
                                this.L$1 = c48m322;
                                this.L$2 = heraCallManager2;
                                this.L$3 = null;
                                this.label = 3;
                                objBej = c48m322.Bej(this);
                                c48m2 = c48m322;
                                if (objBej == c0ay) {
                                    return c0ay;
                                }
                                it2 = heraCallManager2.callStateEventListeners.iterator();
                                r7 = c48m2;
                                while (it2.hasNext()) {
                                }
                                r7.DGa(null);
                                heraCallManager3 = HeraCallManager.this;
                                if (heraCallManager3.pendingActiveCameraId != null) {
                                }
                            }
                            return C0Es.A00;
                        }
                        if (i == 3) {
                            heraCallManager2 = (HeraCallManager) this.L$2;
                            C48M c48m4 = (C48M) this.L$1;
                            call2 = (Call) this.L$0;
                            C0AX.A01(obj);
                            c48m2 = c48m4;
                            it2 = heraCallManager2.callStateEventListeners.iterator();
                            r7 = c48m2;
                            while (it2.hasNext()) {
                            }
                            r7.DGa(null);
                            heraCallManager3 = HeraCallManager.this;
                            if (heraCallManager3.pendingActiveCameraId != null) {
                                FeatureCameraApi cameraApi = heraCallManager3.engine.getCameraApi();
                                String str2 = call2.id_;
                                HeraCallManager heraCallManager4 = HeraCallManager.this;
                                cameraApi.updateActiveCamera(str2, heraCallManager4.pendingActiveDeviceId, heraCallManager4.pendingActiveCameraId);
                                HeraCallManager heraCallManager5 = HeraCallManager.this;
                                heraCallManager5.pendingActiveCameraId = null;
                                heraCallManager5.pendingActiveDeviceId = null;
                            }
                            return C0Es.A00;
                        }
                        if (i != 4) {
                            throw AnonymousClass001.A0N();
                        }
                        it2 = (Iterator) this.L$2;
                        C48M c48m5 = (C48M) this.L$1;
                        call2 = (Call) this.L$0;
                        C0AX.A01(obj);
                        r7 = c48m5;
                        while (it2.hasNext()) {
                            try {
                                IHeraCallEngineStateListener.ICallStateListener iCallStateListener2 = (IHeraCallEngineStateListener.ICallStateListener) it2.next();
                                String str3 = call2.id_;
                                C24750yX.A0C(str3);
                                CallIntent callIntent = call2.intent_;
                                if (callIntent == null) {
                                    callIntent = CallIntent.DEFAULT_INSTANCE;
                                }
                                CallStartInfo callStartInfo = new CallStartInfo(callIntent.startWithVideo_);
                                this.L$0 = call2;
                                this.L$1 = r7;
                                this.L$2 = it2;
                                this.label = 4;
                                if (iCallStateListener2.onCallStart(str3, callStartInfo, this) == c0ay) {
                                    return c0ay;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r7.DGa(null);
                                throw th;
                            }
                        }
                        r7.DGa(null);
                        heraCallManager3 = HeraCallManager.this;
                        if (heraCallManager3.pendingActiveCameraId != null && heraCallManager3.pendingActiveDeviceId != null) {
                            FeatureCameraApi cameraApi2 = heraCallManager3.engine.getCameraApi();
                            String str22 = call2.id_;
                            HeraCallManager heraCallManager42 = HeraCallManager.this;
                            cameraApi2.updateActiveCamera(str22, heraCallManager42.pendingActiveDeviceId, heraCallManager42.pendingActiveCameraId);
                            HeraCallManager heraCallManager52 = HeraCallManager.this;
                            heraCallManager52.pendingActiveCameraId = null;
                            heraCallManager52.pendingActiveDeviceId = null;
                        }
                        return C0Es.A00;
                    }
                    heraCallManager = (HeraCallManager) this.L$3;
                    c48m = (C48M) this.L$2;
                    call2 = (Call) this.L$1;
                    call = (Call) this.L$0;
                    C0AX.A01(obj);
                    it = heraCallManager.callStateEventListeners.iterator();
                    while (it.hasNext()) {
                    }
                    c48m.DGa(null);
                    if (call == null) {
                    }
                    HeraCallManager.this.callStateEventListeners.size();
                    heraCallManager2 = HeraCallManager.this;
                    C48M c48m3222 = heraCallManager2.callStateEventListenersMutex;
                    this.L$0 = call2;
                    this.L$1 = c48m3222;
                    this.L$2 = heraCallManager2;
                    this.L$3 = null;
                    this.label = 3;
                    objBej = c48m3222.Bej(this);
                    c48m2 = c48m3222;
                    if (objBej == c0ay) {
                    }
                    it2 = heraCallManager2.callStateEventListeners.iterator();
                    r7 = c48m2;
                    while (it2.hasNext()) {
                    }
                    r7.DGa(null);
                    heraCallManager3 = HeraCallManager.this;
                    if (heraCallManager3.pendingActiveCameraId != null) {
                    }
                    return C0Es.A00;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handleCameraStateChanges$1", m489f = "HeraCallManager.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handleCameraStateChanges$1 */
    public final class C02921 extends C0NU implements Function3 {
        public /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;

        public C02921(InterfaceC09350Kg interfaceC09350Kg) {
            super(3, interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(EngineState engineState, EngineState engineState2, InterfaceC09350Kg interfaceC09350Kg) {
            C02921 c02921 = HeraCallManager.this.new C02921(interfaceC09350Kg);
            c02921.L$0 = engineState;
            c02921.L$1 = engineState2;
            return c02921.invokeSuspend(C0Es.A00);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:248:0x0128  */
        /* JADX WARN: Removed duplicated region for block: B:269:0x0169  */
        /* JADX WARN: Removed duplicated region for block: B:277:0x0181  */
        /* JADX WARN: Removed duplicated region for block: B:286:0x01ad  */
        /* JADX WARN: Removed duplicated region for block: B:288:0x01b7  */
        /* JADX WARN: Removed duplicated region for block: B:297:0x01eb A[LOOP:5: B:295:0x01e5->B:297:0x01eb, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:298:0x01f5  */
        /* JADX WARN: Removed duplicated region for block: B:299:0x01f7  */
        /* JADX WARN: Removed duplicated region for block: B:301:0x01fb  */
        /* JADX WARN: Removed duplicated region for block: B:303:0x0205  */
        /* JADX WARN: Removed duplicated region for block: B:312:0x0231 A[LOOP:6: B:310:0x022b->B:312:0x0231, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:313:0x023b  */
        /* JADX WARN: Type inference failed for: r5v6, types: [X.0kr] */
        /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v8, types: [java.util.AbstractCollection, java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r6v6, types: [com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener$ICameraStateListener] */
        @Override // p000X.AbstractC09620Lt
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CallCameraState callCameraState;
            CallCameraState callCameraState2;
            String str;
            String str2;
            String str3;
            String str4;
            Iterator it;
            Iterator it2;
            CameraState cameraStateA00;
            InterfaceC56206RyA interfaceC56206RyA;
            Object next;
            CameraState cameraStateA002;
            InterfaceC56206RyA interfaceC56206RyA2;
            Object next2;
            ?? arrayList;
            CameraState cameraStateA003;
            InterfaceC56206RyA interfaceC56206RyA3;
            CameraState cameraStateA004;
            InterfaceC56206RyA interfaceC56206RyA4;
            CameraState cameraStateA005;
            InterfaceC56206RyA interfaceC56206RyA5;
            if (this.label != 0) {
                throw AnonymousClass001.A0N();
            }
            AbstractC50863Ofy.A1N(obj);
            EngineState engineState = (EngineState) this.L$0;
            EngineState engineState2 = (EngineState) this.L$1;
            int size = 0;
            int size2 = (engineState == null || (cameraStateA005 = AbstractC51247OoR.A00(engineState)) == null || (interfaceC56206RyA5 = cameraStateA005.availableCameras_) == null) ? 0 : interfaceC56206RyA5.size();
            if (engineState2 != null && (cameraStateA004 = AbstractC51247OoR.A00(engineState2)) != null && (interfaceC56206RyA4 = cameraStateA004.availableCameras_) != null) {
                size = interfaceC56206RyA4.size();
            }
            if (size2 != size) {
                for (?? r6 : HeraCallManager.this.cameraStateEventListeners) {
                    if (engineState2 == null || (cameraStateA003 = AbstractC51247OoR.A00(engineState2)) == null || (interfaceC56206RyA3 = cameraStateA003.availableCameras_) == null) {
                        arrayList = C17700kr.A00;
                    } else {
                        List<CameraHardware> listA0j = AbstractC12100Xa.A0j(interfaceC56206RyA3);
                        arrayList = new ArrayList(AnonymousClass177.A1Q(listA0j, 10));
                        for (CameraHardware cameraHardware : listA0j) {
                            arrayList.add(new Camera(cameraHardware.deviceId_, cameraHardware.cameraId_));
                        }
                    }
                    r6.onAvailableCameraChanged(arrayList);
                }
            }
            String currentCallId = HeraCallManager.this.engine.getCurrentCallId();
            if (currentCallId != null) {
                if (engineState == null || (cameraStateA002 = AbstractC51247OoR.A00(engineState)) == null || (interfaceC56206RyA2 = cameraStateA002.cameraStates_) == null) {
                    callCameraState = null;
                } else {
                    Iterator it3 = interfaceC56206RyA2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it3.next();
                        if (C24750yX.areEqual(((CallCameraState) next2).callId_, currentCallId)) {
                            break;
                        }
                    }
                    callCameraState = (CallCameraState) next2;
                }
                if (engineState2 == null || (cameraStateA00 = AbstractC51247OoR.A00(engineState2)) == null || (interfaceC56206RyA = cameraStateA00.cameraStates_) == null) {
                    callCameraState2 = null;
                } else {
                    Iterator it4 = interfaceC56206RyA.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it4.next();
                        if (C24750yX.areEqual(((CallCameraState) next).callId_, currentCallId)) {
                            break;
                        }
                    }
                    callCameraState2 = (CallCameraState) next;
                }
                if (!C24750yX.areEqual(callCameraState, callCameraState2)) {
                    HeraCallManager heraCallManager = HeraCallManager.this;
                    String str5 = callCameraState2 != null ? callCameraState2.activeDeviceId_ : null;
                    String str6 = callCameraState2 != null ? callCameraState2.activeCameraId_ : null;
                    if (callCameraState2 != null) {
                        str = callCameraState2.deviceIdDesired_;
                        str2 = callCameraState2.cameraIdDesired_;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    heraCallManager.cameraDebugStats = AbstractC18280lx.A0m(AbstractC10760Rg.A18("\n                Active Camera: ", str5, " - ", str6, "\n                Desired Camera: ", str, " - ", str2, AbstractC36434HSp.A00(59)));
                    if (C24750yX.areEqual(callCameraState != null ? callCameraState.activeCameraId_ : null, callCameraState2 != null ? callCameraState2.activeCameraId_ : null)) {
                        if (!C24750yX.areEqual(callCameraState != null ? callCameraState.activeDeviceId_ : null, callCameraState2 != null ? callCameraState2.activeDeviceId_ : null)) {
                        }
                        if (callCameraState2 != null) {
                        }
                        if (!C24750yX.areEqual(callCameraState == null ? Boolean.valueOf(HeraCallEngineStateKt.isSwitchCameraInProgress(callCameraState)) : null, callCameraState2 == null ? Boolean.valueOf(HeraCallEngineStateKt.isSwitchCameraInProgress(callCameraState2)) : null)) {
                            HeraCallManager heraCallManager2 = HeraCallManager.this;
                            Camera camera = heraCallManager2.getCamera(callCameraState2.activeDeviceId_, callCameraState2.activeCameraId_);
                            Camera camera2 = heraCallManager2.getCamera(callCameraState2.deviceIdDesired_, callCameraState2.cameraIdDesired_);
                            it2 = heraCallManager2.cameraStateEventListeners.iterator();
                            while (it2.hasNext()) {
                            }
                        }
                        if (!C24750yX.areEqual(callCameraState == null ? Boolean.valueOf(HeraCallEngineStateKt.isSwitchCameraInProgress(callCameraState)) : null, callCameraState2 != null ? Boolean.valueOf(HeraCallEngineStateKt.isSwitchCameraInProgress(callCameraState2)) : null)) {
                            HeraCallManager heraCallManager3 = HeraCallManager.this;
                            Camera camera3 = heraCallManager3.getCamera(callCameraState2.activeDeviceId_, callCameraState2.activeCameraId_);
                            it = heraCallManager3.cameraStateEventListeners.iterator();
                            while (it.hasNext()) {
                            }
                        }
                    } else {
                        HeraCallManager heraCallManager4 = HeraCallManager.this;
                        if (callCameraState2 != null) {
                            str3 = callCameraState2.activeDeviceId_;
                            str4 = callCameraState2.activeCameraId_;
                        } else {
                            str3 = null;
                            str4 = null;
                        }
                        Camera camera4 = heraCallManager4.getCamera(str3, str4);
                        Iterator it5 = heraCallManager4.cameraStateEventListeners.iterator();
                        while (it5.hasNext()) {
                            ((IHeraCallEngineStateListener.ICameraStateListener) it5.next()).onActiveCameraChanged(camera4);
                        }
                        if (callCameraState2 != null) {
                            if (C24750yX.areEqual(callCameraState != null ? callCameraState.deviceIdDesired_ : null, callCameraState2.deviceIdDesired_)) {
                                if (!C24750yX.areEqual(callCameraState != null ? callCameraState.cameraIdDesired_ : null, callCameraState2.cameraIdDesired_)) {
                                }
                            } else if (HeraCallEngineStateKt.isSwitchCameraInProgress(callCameraState2)) {
                                HeraCallManager heraCallManager5 = HeraCallManager.this;
                                Camera camera5 = heraCallManager5.getCamera(callCameraState2.deviceIdDesired_, callCameraState2.cameraIdDesired_);
                                Iterator it6 = heraCallManager5.cameraStateEventListeners.iterator();
                                while (it6.hasNext()) {
                                    ((IHeraCallEngineStateListener.ICameraStateListener) it6.next()).onDesiredCameraChanged(camera5);
                                }
                            }
                        }
                        if (!C24750yX.areEqual(callCameraState == null ? Boolean.valueOf(HeraCallEngineStateKt.isSwitchCameraInProgress(callCameraState)) : null, callCameraState2 == null ? Boolean.valueOf(HeraCallEngineStateKt.isSwitchCameraInProgress(callCameraState2)) : null) && callCameraState2 != null && HeraCallEngineStateKt.isSwitchCameraInProgress(callCameraState2)) {
                            HeraCallManager heraCallManager22 = HeraCallManager.this;
                            Camera camera6 = heraCallManager22.getCamera(callCameraState2.activeDeviceId_, callCameraState2.activeCameraId_);
                            Camera camera22 = heraCallManager22.getCamera(callCameraState2.deviceIdDesired_, callCameraState2.cameraIdDesired_);
                            it2 = heraCallManager22.cameraStateEventListeners.iterator();
                            while (it2.hasNext()) {
                                ((IHeraCallEngineStateListener.ICameraStateListener) it2.next()).onCameraSwitchInProgress(camera6, camera22);
                            }
                        }
                        if (!C24750yX.areEqual(callCameraState == null ? Boolean.valueOf(HeraCallEngineStateKt.isSwitchCameraInProgress(callCameraState)) : null, callCameraState2 != null ? Boolean.valueOf(HeraCallEngineStateKt.isSwitchCameraInProgress(callCameraState2)) : null) && callCameraState2 != null && !HeraCallEngineStateKt.isSwitchCameraInProgress(callCameraState2)) {
                            HeraCallManager heraCallManager32 = HeraCallManager.this;
                            Camera camera32 = heraCallManager32.getCamera(callCameraState2.activeDeviceId_, callCameraState2.activeCameraId_);
                            it = heraCallManager32.cameraStateEventListeners.iterator();
                            while (it.hasNext()) {
                                ((IHeraCallEngineStateListener.ICameraStateListener) it.next()).onCameraSwitchComplete(camera32);
                            }
                        }
                    }
                }
            }
            return engineState2;
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handleDeviceStateChanges$2", m489f = "HeraCallManager.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handleDeviceStateChanges$2 */
    public final class C02932 extends C0NU implements Function3 {
        public /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;

        public C02932(InterfaceC09350Kg interfaceC09350Kg) {
            super(3, interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(List list, List list2, InterfaceC09350Kg interfaceC09350Kg) {
            C02932 c02932 = HeraCallManager.this.new C02932(interfaceC09350Kg);
            c02932.L$0 = list;
            c02932.L$1 = list2;
            return c02932.invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw AnonymousClass001.A0N();
            }
            AbstractC50863Ofy.A1N(obj);
            List list = (List) this.L$0;
            List list2 = (List) this.L$1;
            if (list2 != null) {
                HeraCallManager heraCallManager = HeraCallManager.this;
                Iterator it = heraCallManager.deviceStateEventListeners.iterator();
                while (it.hasNext()) {
                    ((IHeraCallEngineStateListener.IDeviceStateListener) it.next()).onDeviceStateChanged(list2);
                }
                heraCallManager.logDeviceStateChanged(list, list2);
            }
            return list2;
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handlePeerVideoStateChanges$2", m489f = "HeraCallManager.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handlePeerVideoStateChanges$2 */
    public final class C02942 extends C0NU implements Function3 {
        public /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;

        public C02942(InterfaceC09350Kg interfaceC09350Kg) {
            super(3, interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(List list, List list2, InterfaceC09350Kg interfaceC09350Kg) {
            C02942 c02942 = HeraCallManager.this.new C02942(interfaceC09350Kg);
            c02942.L$0 = list;
            c02942.L$1 = list2;
            return c02942.invokeSuspend(C0Es.A00);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v0, types: [X.0kr] */
        /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Iterable] */
        /* JADX WARN: Type inference failed for: r6v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r8v0, types: [X.0kr] */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Iterable] */
        /* JADX WARN: Type inference failed for: r8v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            ?? A1S;
            ?? A1S2;
            if (this.label != 0) {
                throw AnonymousClass001.A0N();
            }
            AbstractC50863Ofy.A1N(obj);
            List list = (List) this.L$0;
            List list2 = (List) this.L$1;
            if (list != null) {
                A1S = AnonymousClass177.A1S(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    A1S.add(((Participant) it.next()).id_);
                }
            } else {
                A1S = C17700kr.A00;
            }
            if (list2 != null) {
                A1S2 = AnonymousClass177.A1S(list2);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    A1S2.add(((Participant) it2.next()).id_);
                }
            } else {
                A1S2 = C17700kr.A00;
            }
            List listA0q = AbstractC12100Xa.A0q(A1S2, A1S);
            ArrayList<Participant> arrayListA0t = AnonymousClass001.A0t();
            for (Object obj2 : listA0q) {
                if (list2 != null) {
                    Iterator it3 = list2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object next = it3.next();
                            if (C24750yX.areEqual(((Participant) next).id_, obj2)) {
                                if (next != null) {
                                    arrayListA0t.add(next);
                                }
                            }
                        }
                    }
                }
            }
            HeraCallManager heraCallManager = HeraCallManager.this;
            for (Participant participant : arrayListA0t) {
                Iterator it4 = heraCallManager.peerVideoStreamEventListeners.iterator();
                while (it4.hasNext()) {
                    ((IHeraCallEngineStateListener.IPeerVideoStreamListener) it4.next()).onPeerVideoStarted(participant);
                }
            }
            List listA0q2 = AbstractC12100Xa.A0q(A1S, A1S2);
            ArrayList<Participant> arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj3 : listA0q2) {
                if (list != null) {
                    Iterator it5 = list.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            Object next2 = it5.next();
                            if (C24750yX.areEqual(((Participant) next2).id_, obj3)) {
                                if (next2 != null) {
                                    arrayListA0t2.add(next2);
                                }
                            }
                        }
                    }
                }
            }
            HeraCallManager heraCallManager2 = HeraCallManager.this;
            for (Participant participant2 : arrayListA0t2) {
                Iterator it6 = heraCallManager2.peerVideoStreamEventListeners.iterator();
                while (it6.hasNext()) {
                    ((IHeraCallEngineStateListener.IPeerVideoStreamListener) it6.next()).onPeerVideoStopped(participant2);
                }
            }
            return list2;
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$isWearableCameraActive$1", m489f = "HeraCallManager.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$isWearableCameraActive$1 */
    public final class C02961 extends C0NU implements Function2 {
        public int label;

        public C02961(InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            return HeraCallManager.this.new C02961(interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C4D0 c4d0, InterfaceC09350Kg interfaceC09350Kg) {
            return HeraCallManager.this.new C02961(interfaceC09350Kg).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            String str;
            if (this.label != 0) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            CallCameraState currentCallCameraState = HeraCallManager.this.getCurrentCallCameraState();
            boolean z = false;
            if (currentCallCameraState != null && (str = currentCallCameraState.activeDeviceId_) != null && !str.equals(ConstantsKt.DEVICE_ID_HOST) && currentCallCameraState.activeCameraId_ != null) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager", m489f = "HeraCallManager.kt", i = {0, 0}, m490l = {506}, m491m = "release", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$release$1 */
    public final class C02971 extends C0M7 {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C02971(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeraCallManager.this.release(this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$removeCallStateEventListener$1", m489f = "HeraCallManager.kt", i = {0}, m490l = {506}, m491m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$removeCallStateEventListener$1 */
    public final class C02981 extends C0NU implements Function2 {
        public final /* synthetic */ IHeraCallEngineStateListener.ICallStateListener $listener;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02981(IHeraCallEngineStateListener.ICallStateListener iCallStateListener, InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
            this.$listener = iCallStateListener;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            return HeraCallManager.this.new C02981(this.$listener, interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C4D0 c4d0, InterfaceC09350Kg interfaceC09350Kg) {
            return ((C02981) create(c4d0, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            HeraCallManager heraCallManager;
            C48M c48m;
            Object obj2;
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                heraCallManager = HeraCallManager.this;
                c48m = heraCallManager.callStateEventListenersMutex;
                obj2 = this.$listener;
                this.L$0 = c48m;
                this.L$1 = heraCallManager;
                this.L$2 = obj2;
                this.label = 1;
                if (c48m.Bej(this) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                obj2 = this.L$2;
                heraCallManager = (HeraCallManager) this.L$1;
                c48m = (C48M) this.L$0;
                C0AX.A01(obj);
            }
            try {
                heraCallManager.callStateEventListeners.remove(obj2);
                return C0Es.A00;
            } finally {
                c48m.DGa(null);
            }
        }
    }

    public HeraCallManager(IHeraHostCallEngine iHeraHostCallEngine, C4D0 c4d0) {
        C18P.A1I(iHeraHostCallEngine, c4d0);
        this.engine = iHeraHostCallEngine;
        this.scope = c4d0;
        this.callStateEventListeners = AbstractC165607oQ.A1B();
        this.callStateEventListenersMutex = new C42911uX();
        this.cameraStateEventListeners = AbstractC165607oQ.A1B();
        this.peerVideoStreamEventListeners = AbstractC165607oQ.A1B();
        this.deviceStateEventListeners = AbstractC165607oQ.A1B();
        this.cameraDebugStats = "";
        final InterfaceC12090Wz stateFlowOptNonConflated = iHeraHostCallEngine.getStateFlowOptNonConflated();
        this.currentCallFlow = AbstractC07350Aj.A02(null, c4d0, new InterfaceC17500kW() { // from class: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$special$$inlined$map$1

            /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$special$$inlined$map$1$2 */
            public final class C02892 implements InterfaceC17470kT {
                public final /* synthetic */ InterfaceC17470kT $this_unsafeFlow;
                public final /* synthetic */ HeraCallManager this$0;

                @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$special$$inlined$map$1$2", m489f = "HeraCallManager.kt", i = {}, m490l = {UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP}, m491m = "emit", n = {}, s = {})
                /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$special$$inlined$map$1$2$1, reason: invalid class name */
                public final class AnonymousClass1 extends C0M7 {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC09350Kg interfaceC09350Kg) {
                        super(interfaceC09350Kg);
                    }

                    @Override // p000X.AbstractC09620Lt
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C02892.this.emit(null, this);
                    }
                }

                public C02892(InterfaceC17470kT interfaceC17470kT, HeraCallManager heraCallManager) {
                    this.$this_unsafeFlow = interfaceC17470kT;
                    this.this$0 = heraCallManager;
                }

                /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
                @Override // p000X.InterfaceC17470kT
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
                    AnonymousClass1 anonymousClass1;
                    Object next;
                    AbstractC51181Om7 abstractC51181Om7;
                    if (interfaceC09350Kg instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) interfaceC09350Kg;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(interfaceC09350Kg);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    C0AY c0ay = C0AY.A02;
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        AbstractC50863Ofy.A1N(obj2);
                        InterfaceC17470kT interfaceC17470kT = this.$this_unsafeFlow;
                        EngineState engineState = (EngineState) obj;
                        String currentCallId = this.this$0.engine.getCurrentCallId();
                        Object next2 = null;
                        if (currentCallId != null && engineState != null) {
                            CallCoreState callCoreState = CallCoreState.DEFAULT_INSTANCE;
                            C24750yX.A0G(callCoreState, 2);
                            InterfaceC56206RyA interfaceC56206RyA = engineState.moduleStates_;
                            C24750yX.A0C(interfaceC56206RyA);
                            Iterator<E> it = interfaceC56206RyA.iterator();
                            do {
                                next = null;
                                if (!it.hasNext()) {
                                    break;
                                }
                                next = it.next();
                            } while (!C24750yX.areEqual(((Any) next).type_, "CallCoreState"));
                            Any any = (Any) next;
                            if (any != null) {
                                C51208Omi c51208OmiA00 = AbstractC53341QCx.A01.A00(any.toByteArray());
                                LruCache lruCache = AbstractC53341QCx.A00;
                                Object obj3 = lruCache.get(c51208OmiA00);
                                if (obj3 == null) {
                                    abstractC51181Om7 = (AbstractC51181Om7) ((InterfaceC55763Ro7) callCoreState.dynamicMethod(PdU.GET_PARSER, null, null)).CgW(any.value_);
                                    lruCache.put(c51208OmiA00, abstractC51181Om7);
                                    C24750yX.A0F(abstractC51181Om7);
                                    if (abstractC51181Om7 != null) {
                                        InterfaceC56206RyA interfaceC56206RyA2 = ((CallCoreState) abstractC51181Om7).calls_;
                                        C24750yX.A0C(interfaceC56206RyA2);
                                        Iterator<E> it2 = interfaceC56206RyA2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                next2 = null;
                                                break;
                                            }
                                            next2 = it2.next();
                                            if (C24750yX.areEqual(((Call) next2).id_, currentCallId)) {
                                                break;
                                            }
                                        }
                                    }
                                } else if (obj3 instanceof CallCoreState) {
                                    abstractC51181Om7 = (AbstractC51181Om7) obj3;
                                    if (abstractC51181Om7 != null) {
                                    }
                                } else {
                                    Log.e("ProtobufAny.unpack", "Unpacking LRU cache hashing collision! Cached value is ignored.");
                                    abstractC51181Om7 = (AbstractC51181Om7) ((InterfaceC55763Ro7) callCoreState.dynamicMethod(PdU.GET_PARSER, null, null)).CgW(any.value_);
                                    lruCache.put(c51208OmiA00, abstractC51181Om7);
                                    C24750yX.A0F(abstractC51181Om7);
                                    if (abstractC51181Om7 != null) {
                                    }
                                }
                            }
                            throw AnonymousClass001.A0O();
                        }
                        anonymousClass1.label = 1;
                        if (interfaceC17470kT.emit(next2, anonymousClass1) == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (i2 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    }
                    return C0Es.A00;
                }
            }

            @Override // p000X.InterfaceC17500kW
            public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
                Object objCollect = stateFlowOptNonConflated.collect(new C02892(interfaceC17470kT, this), interfaceC09350Kg);
                return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
            }
        }, C07320Ag.A00);
    }

    public final Camera getCamera(String str, String str2) {
        if (str == null && str2 == null) {
            return null;
        }
        return new Camera(str, str2);
    }

    public final InterfaceC12090Wz getEngineStateFlow() {
        IHeraHostCallEngine iHeraHostCallEngine = this.engine;
        if (iHeraHostCallEngine == null) {
            C24750yX.A0K(iHeraHostCallEngine, "null cannot be cast to non-null type com.facebook.wearable.common.comms.hera.shared.engine.IHeraCallEngine");
            throw C0RU.createAndThrow();
        }
        return AbstractC07350Aj.A01(this.scope, C0B4.A00(C0RG.A00, iHeraHostCallEngine.getStateFlow(), 100), C07320Ag.A00, 1);
    }

    private final void handleCallStateChange() {
        C0WF c0wf = this.currentCallFlow;
        C24750yX.A0G(c0wf, 0);
        C0B1.A03(this.scope, new AnonymousClass189((Function2) new C02911(null), C0B4.A00(C0RG.A00, new C0Yb(new C03R(null, null), new HZG(null), c0wf), Integer.MAX_VALUE), 4));
    }

    private final void handleCameraStateChanges() {
        C0B1.A03(this.scope, new C0Yb(null, new C02921(null), getEngineStateFlow()));
    }

    private final void handleDeviceStateChanges() {
        final InterfaceC12090Wz engineStateFlow = getEngineStateFlow();
        C0B1.A03(this.scope, new C0Yb(C17700kr.A00, new C02932(null), AbstractC07440Ax.A01(new InterfaceC17500kW() { // from class: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handleDeviceStateChanges$$inlined$mapNotNull$1

            /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handleDeviceStateChanges$$inlined$mapNotNull$1$2 */
            public final class C02872 implements InterfaceC17470kT {
                public final /* synthetic */ InterfaceC17470kT $this_unsafeFlow;

                @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handleDeviceStateChanges$$inlined$mapNotNull$1$2", m489f = "HeraCallManager.kt", i = {}, m490l = {55}, m491m = "emit", n = {}, s = {})
                /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handleDeviceStateChanges$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                public final class AnonymousClass1 extends C0M7 {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC09350Kg interfaceC09350Kg) {
                        super(interfaceC09350Kg);
                    }

                    @Override // p000X.AbstractC09620Lt
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C02872.this.emit(null, this);
                    }
                }

                public C02872(InterfaceC17470kT interfaceC17470kT) {
                    this.$this_unsafeFlow = interfaceC17470kT;
                }

                /* JADX WARN: Removed duplicated region for block: B:41:0x00c6  */
                @Override // p000X.InterfaceC17470kT
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
                    AnonymousClass1 anonymousClass1;
                    AbstractC51181Om7 abstractC51181Om7;
                    Object next;
                    InterfaceC56206RyA interfaceC56206RyA;
                    if (interfaceC09350Kg instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) interfaceC09350Kg;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(interfaceC09350Kg);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    C0AY c0ay = C0AY.A02;
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        AbstractC50863Ofy.A1N(obj2);
                        InterfaceC17470kT interfaceC17470kT = this.$this_unsafeFlow;
                        EngineState engineState = (EngineState) obj;
                        C24750yX.A0G(engineState, 0);
                        DeviceState deviceState = DeviceState.DEFAULT_INSTANCE;
                        C24750yX.A0G(deviceState, 2);
                        InterfaceC56206RyA interfaceC56206RyA2 = engineState.moduleStates_;
                        C24750yX.A0C(interfaceC56206RyA2);
                        Iterator<E> it = interfaceC56206RyA2.iterator();
                        while (true) {
                            abstractC51181Om7 = null;
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (C24750yX.areEqual(((Any) next).type_, "DeviceState")) {
                                break;
                            }
                        }
                        Any any = (Any) next;
                        if (any != null) {
                            C51208Omi c51208OmiA00 = AbstractC53341QCx.A01.A00(any.toByteArray());
                            LruCache lruCache = AbstractC53341QCx.A00;
                            Object obj3 = lruCache.get(c51208OmiA00);
                            if (obj3 == null) {
                                abstractC51181Om7 = (AbstractC51181Om7) ((InterfaceC55763Ro7) deviceState.dynamicMethod(PdU.GET_PARSER, null, null)).CgW(any.value_);
                                lruCache.put(c51208OmiA00, abstractC51181Om7);
                                C24750yX.A0F(abstractC51181Om7);
                            } else if (obj3 instanceof DeviceState) {
                                abstractC51181Om7 = (AbstractC51181Om7) obj3;
                            } else {
                                Log.e("ProtobufAny.unpack", "Unpacking LRU cache hashing collision! Cached value is ignored.");
                                abstractC51181Om7 = (AbstractC51181Om7) ((InterfaceC55763Ro7) deviceState.dynamicMethod(PdU.GET_PARSER, null, null)).CgW(any.value_);
                                lruCache.put(c51208OmiA00, abstractC51181Om7);
                                C24750yX.A0F(abstractC51181Om7);
                            }
                        }
                        DeviceState deviceState2 = (DeviceState) abstractC51181Om7;
                        if (deviceState2 != null && (interfaceC56206RyA = deviceState2.devices_) != null) {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (Object obj4 : interfaceC56206RyA) {
                                if (!C24750yX.areEqual(((Device) obj4).id_, ConstantsKt.DEVICE_ID_HOST)) {
                                    arrayListA0t.add(obj4);
                                }
                            }
                            anonymousClass1.label = 1;
                            if (interfaceC17470kT.emit(arrayListA0t, anonymousClass1) == c0ay) {
                                return c0ay;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    }
                    return C0Es.A00;
                }
            }

            @Override // p000X.InterfaceC17500kW
            public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
                Object objCollect = engineStateFlow.collect(new C02872(interfaceC17470kT), interfaceC09350Kg);
                return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
            }
        })));
    }

    private final void handlePeerVideoStateChanges() {
        final InterfaceC12090Wz engineStateFlow = getEngineStateFlow();
        C0B1.A03(this.scope, new C0Yb(C17700kr.A00, new C02942(null), AbstractC07440Ax.A01(new InterfaceC17500kW() { // from class: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handlePeerVideoStateChanges$$inlined$map$1

            /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handlePeerVideoStateChanges$$inlined$map$1$2 */
            public final class C02882 implements InterfaceC17470kT {
                public final /* synthetic */ InterfaceC17470kT $this_unsafeFlow;
                public final /* synthetic */ HeraCallManager this$0;

                @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handlePeerVideoStateChanges$$inlined$map$1$2", m489f = "HeraCallManager.kt", i = {}, m490l = {UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP}, m491m = "emit", n = {}, s = {})
                /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$handlePeerVideoStateChanges$$inlined$map$1$2$1, reason: invalid class name */
                public final class AnonymousClass1 extends C0M7 {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC09350Kg interfaceC09350Kg) {
                        super(interfaceC09350Kg);
                    }

                    @Override // p000X.AbstractC09620Lt
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C02882.this.emit(null, this);
                    }
                }

                public C02882(InterfaceC17470kT interfaceC17470kT, HeraCallManager heraCallManager) {
                    this.$this_unsafeFlow = interfaceC17470kT;
                    this.this$0 = heraCallManager;
                }

                /* JADX WARN: Removed duplicated region for block: B:57:0x010c  */
                /* JADX WARN: Removed duplicated region for block: B:71:0x0138  */
                /* JADX WARN: Removed duplicated region for block: B:84:0x016d  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x0178  */
                @Override // p000X.InterfaceC17470kT
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
                    AnonymousClass1 anonymousClass1;
                    AbstractC51181Om7 abstractC51181Om7;
                    Object next;
                    ArrayList arrayListA1R;
                    CallCoreState callCoreStateA00;
                    InterfaceC56206RyA interfaceC56206RyA;
                    InterfaceC56206RyA interfaceC56206RyA2;
                    Object next2;
                    InterfaceC56206RyA interfaceC56206RyA3;
                    Object next3;
                    InterfaceC56206RyA interfaceC56206RyA4;
                    if (interfaceC09350Kg instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) interfaceC09350Kg;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(interfaceC09350Kg);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    C0AY c0ay = C0AY.A02;
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        AbstractC50863Ofy.A1N(obj2);
                        InterfaceC17470kT interfaceC17470kT = this.$this_unsafeFlow;
                        EngineState engineState = (EngineState) obj;
                        String currentCallId = this.this$0.engine.getCurrentCallId();
                        ArrayList arrayListA0t = null;
                        if (currentCallId != null) {
                            C24750yX.A0G(engineState, 0);
                            VideoState videoState = VideoState.DEFAULT_INSTANCE;
                            C24750yX.A0G(videoState, 2);
                            InterfaceC56206RyA interfaceC56206RyA5 = engineState.moduleStates_;
                            C24750yX.A0C(interfaceC56206RyA5);
                            Iterator<E> it = interfaceC56206RyA5.iterator();
                            while (true) {
                                abstractC51181Om7 = null;
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (C24750yX.areEqual(((Any) next).type_, "VideoState")) {
                                    break;
                                }
                            }
                            Any any = (Any) next;
                            if (any != null) {
                                C51208Omi c51208OmiA00 = AbstractC53341QCx.A01.A00(any.toByteArray());
                                LruCache lruCache = AbstractC53341QCx.A00;
                                Object obj3 = lruCache.get(c51208OmiA00);
                                if (obj3 == null) {
                                    abstractC51181Om7 = (AbstractC51181Om7) ((InterfaceC55763Ro7) videoState.dynamicMethod(PdU.GET_PARSER, null, null)).CgW(any.value_);
                                    lruCache.put(c51208OmiA00, abstractC51181Om7);
                                    C24750yX.A0F(abstractC51181Om7);
                                } else if (obj3 instanceof VideoState) {
                                    abstractC51181Om7 = (AbstractC51181Om7) obj3;
                                } else {
                                    Log.e("ProtobufAny.unpack", "Unpacking LRU cache hashing collision! Cached value is ignored.");
                                    abstractC51181Om7 = (AbstractC51181Om7) ((InterfaceC55763Ro7) videoState.dynamicMethod(PdU.GET_PARSER, null, null)).CgW(any.value_);
                                    lruCache.put(c51208OmiA00, abstractC51181Om7);
                                    C24750yX.A0F(abstractC51181Om7);
                                }
                            }
                            VideoState videoState2 = (VideoState) abstractC51181Om7;
                            if (videoState2 == null || (interfaceC56206RyA3 = videoState2.callStates_) == null) {
                                arrayListA1R = null;
                                callCoreStateA00 = AbstractC51201Oma.A00(engineState);
                                if (callCoreStateA00 != null || (interfaceC56206RyA2 = callCoreStateA00.calls_) == null) {
                                    interfaceC56206RyA = null;
                                    if (arrayListA1R != null) {
                                        arrayListA0t = AnonymousClass001.A0t();
                                        for (Object obj4 : arrayListA1R) {
                                            if (interfaceC56206RyA != null) {
                                                Iterator<E> it2 = interfaceC56206RyA.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        Object next4 = it2.next();
                                                        if (C24750yX.areEqual(((Participant) next4).id_, obj4)) {
                                                            if (next4 != null) {
                                                                arrayListA0t.add(next4);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    Iterator<E> it3 = interfaceC56206RyA2.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            next2 = null;
                                            break;
                                        }
                                        next2 = it3.next();
                                        if (C24750yX.areEqual(((Call) next2).id_, currentCallId)) {
                                            break;
                                        }
                                    }
                                    Call call = (Call) next2;
                                    if (call != null) {
                                        interfaceC56206RyA = call.participants_;
                                    }
                                    if (arrayListA1R != null) {
                                    }
                                }
                            } else {
                                Iterator<E> it4 = interfaceC56206RyA3.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        next3 = null;
                                        break;
                                    }
                                    next3 = it4.next();
                                    if (C24750yX.areEqual(((VideoCallState) next3).callId_, currentCallId)) {
                                        break;
                                    }
                                }
                                VideoCallState videoCallState = (VideoCallState) next3;
                                if (videoCallState != null && (interfaceC56206RyA4 = videoCallState.participantStates_) != null) {
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    for (Object obj5 : interfaceC56206RyA4) {
                                        EnumC51294Oph enumC51294OphForNumber = EnumC51294Oph.forNumber(((VideoCallParticipantState) obj5).videoState_);
                                        if (enumC51294OphForNumber == null) {
                                            enumC51294OphForNumber = EnumC51294Oph.UNRECOGNIZED;
                                        }
                                        if (HeraCallEngineStateKt.isOn(enumC51294OphForNumber)) {
                                            arrayListA0t2.add(obj5);
                                        }
                                    }
                                    arrayListA1R = AnonymousClass177.A1R(arrayListA0t2);
                                    Iterator it5 = arrayListA0t2.iterator();
                                    while (it5.hasNext()) {
                                        arrayListA1R.add(((VideoCallParticipantState) it5.next()).participantId_);
                                    }
                                }
                                callCoreStateA00 = AbstractC51201Oma.A00(engineState);
                                if (callCoreStateA00 != null) {
                                    interfaceC56206RyA = null;
                                    if (arrayListA1R != null) {
                                    }
                                }
                            }
                        }
                        anonymousClass1.label = 1;
                        if (interfaceC17470kT.emit(arrayListA0t, anonymousClass1) == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (i2 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    }
                    return C0Es.A00;
                }
            }

            @Override // p000X.InterfaceC17500kW
            public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
                Object objCollect = engineStateFlow.collect(new C02882(interfaceC17470kT, this), interfaceC09350Kg);
                return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
            }
        })));
    }

    public final void logDeviceStateChanged(List list, List list2) {
        String str;
        Device device;
        IHeraHostEventLogger iHeraHostEventLogger;
        Object next;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Device device2 = (Device) it.next();
            if (device2 != null && (str = device2.id_) != null && !str.equals(ConstantsKt.DEVICE_ID_HOST)) {
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it2.next();
                            if (C24750yX.areEqual(((Device) next).id_, device2.id_)) {
                                break;
                            }
                        }
                    }
                    device = (Device) next;
                } else {
                    device = null;
                }
                String currentCallId = this.engine.getCurrentCallId();
                if (currentCallId != null && (iHeraHostEventLogger = this.eventLogger) != null) {
                    String str2 = device2.id_;
                    C24750yX.A0C(str2);
                    iHeraHostEventLogger.handleDeviceStateMessage(currentCallId, str2, device != null ? device.peripheralStateCase_ == 6 ? (DevicePeripheralState) device.peripheralState_ : DevicePeripheralState.DEFAULT_INSTANCE : null, device2.peripheralStateCase_ == 6 ? (DevicePeripheralState) device2.peripheralState_ : DevicePeripheralState.DEFAULT_INSTANCE);
                }
            }
        }
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void addCallStateEventListener(IHeraCallEngineStateListener.ICallStateListener iCallStateListener) {
        C24750yX.A0G(iCallStateListener, 0);
        AbstractC42681u7.A02(null, null, new C02901(iCallStateListener, null), this.scope, 3);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void addCameraStateEventListener(IHeraCallEngineStateListener.ICameraStateListener iCameraStateListener) {
        C24750yX.A0G(iCameraStateListener, 0);
        this.cameraStateEventListeners.add(iCameraStateListener);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void addDeviceStateEventListener(IHeraCallEngineStateListener.IDeviceStateListener iDeviceStateListener) {
        C24750yX.A0G(iDeviceStateListener, 0);
        this.deviceStateEventListeners.add(iDeviceStateListener);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void addPeerVideoStreamEventListener(IHeraCallEngineStateListener.IPeerVideoStreamListener iPeerVideoStreamListener) {
        C24750yX.A0G(iPeerVideoStreamListener, 0);
        this.peerVideoStreamEventListeners.add(iPeerVideoStreamListener);
    }

    public final CallCameraState getCurrentCallCameraState() {
        String currentCallId;
        CameraState cameraStateA00;
        InterfaceC56206RyA interfaceC56206RyA;
        EngineState engineState = this.cachedState;
        Object obj = null;
        if (engineState == null || (currentCallId = this.engine.getCurrentCallId()) == null || (cameraStateA00 = AbstractC51247OoR.A00(engineState)) == null || (interfaceC56206RyA = cameraStateA00.cameraStates_) == null) {
            return null;
        }
        Iterator<E> it = interfaceC56206RyA.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (C24750yX.areEqual(((CallCameraState) next).callId_, currentCallId)) {
                obj = next;
                break;
            }
        }
        return (CallCameraState) obj;
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public C03R getCurrentDesiredCamera() {
        CallCameraState currentCallCameraState = getCurrentCallCameraState();
        String str = currentCallCameraState != null ? currentCallCameraState.deviceIdDesired_ : null;
        CallCameraState currentCallCameraState2 = getCurrentCallCameraState();
        return C18N.A17(str, currentCallCameraState2 != null ? currentCallCameraState2.cameraIdDesired_ : null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public String getDebugStats() {
        return this.cameraDebugStats;
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public Object init(InterfaceC09350Kg interfaceC09350Kg) {
        this.job = AbstractC42681u7.A02(null, null, new C02952(null), this.scope, 3);
        handleCallStateChange();
        handleCameraStateChanges();
        handlePeerVideoStateChanges();
        handleDeviceStateChanges();
        return C0Es.A00;
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public Object isCameraEnabled(String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg) {
        CallCameraState currentCallCameraState = getCurrentCallCameraState();
        boolean z = false;
        if (currentCallCameraState != null && C24750yX.areEqual(currentCallCameraState.activeCameraId_, str2) && C24750yX.areEqual(currentCallCameraState.activeDeviceId_, str3)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0049  */
    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object isSelfVideoEnabled(InterfaceC09350Kg interfaceC09350Kg) {
        boolean zIsOn;
        EngineState engineState;
        CameraState cameraStateA00;
        InterfaceC56206RyA interfaceC56206RyA;
        Object next;
        String currentCallId = this.engine.getCurrentCallId();
        if (currentCallId == null || (engineState = this.cachedState) == null || (cameraStateA00 = AbstractC51247OoR.A00(engineState)) == null || (interfaceC56206RyA = cameraStateA00.cameraStates_) == null) {
            zIsOn = false;
        } else {
            Iterator<E> it = interfaceC56206RyA.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (C24750yX.areEqual(((CallCameraState) next).callId_, currentCallId)) {
                    break;
                }
            }
            CallCameraState callCameraState = (CallCameraState) next;
            if (callCameraState != null) {
                EnumC51294Oph enumC51294OphForNumber = EnumC51294Oph.forNumber(callCameraState.defaultVideoStreamState_);
                if (enumC51294OphForNumber == null) {
                    enumC51294OphForNumber = EnumC51294Oph.UNRECOGNIZED;
                }
                zIsOn = HeraCallEngineStateKt.isOn(enumC51294OphForNumber);
            }
        }
        return Boolean.valueOf(zIsOn);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public Object isTogglingCameraSupported(InterfaceC09350Kg interfaceC09350Kg) {
        return Boolean.valueOf(AnonymousClass001.A1S(getCurrentCallCameraState()));
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public boolean isWearableCameraActive() {
        return AnonymousClass001.A1U(AbstractC102924rJ.A00(C0AR.A00, new C02961(null)));
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public boolean isWearableCameraEnabled() {
        CallCameraState currentCallCameraState = getCurrentCallCameraState();
        if (currentCallCameraState == null) {
            return false;
        }
        return HeraCallEngineStateKt.isWearableCameraEnabled(currentCallCameraState);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x002a  */
    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object release(InterfaceC09350Kg interfaceC09350Kg) {
        C02971 c02971;
        C48M c48m;
        HeraCallManager heraCallManager;
        if (interfaceC09350Kg instanceof C02971) {
            c02971 = (C02971) interfaceC09350Kg;
            int i = c02971.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02971.label = i - Integer.MIN_VALUE;
            } else {
                c02971 = new C02971(interfaceC09350Kg);
            }
        }
        Object obj = c02971.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c02971.label;
        if (i2 == 0) {
            AbstractC50863Ofy.A1N(obj);
            InterfaceC880948m interfaceC880948m = this.job;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            this.job = null;
            this.eventLogger = null;
            this.cachedState = null;
            c48m = this.callStateEventListenersMutex;
            c02971.L$0 = this;
            c02971.L$1 = c48m;
            c02971.label = 1;
            if (c48m.Bej(c02971) == c0ay) {
                return c0ay;
            }
            heraCallManager = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c48m = (C48M) c02971.L$1;
            heraCallManager = (HeraCallManager) c02971.L$0;
            C0AX.A01(obj);
        }
        try {
            heraCallManager.callStateEventListeners.clear();
            C0Es c0Es = C0Es.A00;
            c48m.DGa(null);
            heraCallManager.cameraStateEventListeners.clear();
            return c0Es;
        } catch (Throwable th) {
            c48m.DGa(null);
            throw th;
        }
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void removeCallStateEventListener(IHeraCallEngineStateListener.ICallStateListener iCallStateListener) {
        C24750yX.A0G(iCallStateListener, 0);
        AbstractC42681u7.A02(null, null, new C02981(iCallStateListener, null), this.scope, 3);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void removeCameraStateEventListener(IHeraCallEngineStateListener.ICameraStateListener iCameraStateListener) {
        C24750yX.A0G(iCameraStateListener, 0);
        this.cameraStateEventListeners.remove(iCameraStateListener);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void removeDeviceStateEventListener(IHeraCallEngineStateListener.IDeviceStateListener iDeviceStateListener) {
        C24750yX.A0G(iDeviceStateListener, 0);
        this.deviceStateEventListeners.remove(iDeviceStateListener);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void removePeerVideoStreamEventListener(IHeraCallEngineStateListener.IPeerVideoStreamListener iPeerVideoStreamListener) {
        C24750yX.A0G(iPeerVideoStreamListener, 0);
        this.peerVideoStreamEventListeners.remove(iPeerVideoStreamListener);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void setCallStateLogger(IHeraHostEventLogger iHeraHostEventLogger) {
        this.eventLogger = iHeraHostEventLogger;
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void setPendingCamera(String str, String str2) {
        this.pendingDeviceId = str;
        this.pendingCameraId = str2;
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void toggleCamera() {
        String currentCallId = this.engine.getCurrentCallId();
        if (currentCallId != null) {
            this.engine.getCameraApi().toggleCamera(currentCallId, ConstantsKt.DEVICE_ID_HOST, false);
        }
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void updateActiveCamera(String str, String str2) {
        String currentCallId = this.engine.getCurrentCallId();
        if (currentCallId != null) {
            this.engine.getCameraApi().updateActiveCamera(currentCallId, str, str2);
        } else if (str != null) {
            this.pendingActiveCameraId = str2;
            this.pendingActiveDeviceId = str;
        }
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager
    public void updateActiveCameraOnSwitchComplete(boolean z) {
        String str;
        String str2 = this.pendingDeviceId;
        if (str2 == null || (str = this.pendingCameraId) == null) {
            return;
        }
        if (z) {
            updateActiveCamera(str2, str);
        } else {
            String currentCallId = this.engine.getCurrentCallId();
            if (currentCallId != null) {
                this.engine.getCameraApi().cancelCameraActivation(currentCallId);
            }
        }
        this.pendingDeviceId = null;
        this.pendingCameraId = null;
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$init$2", m489f = "HeraCallManager.kt", i = {}, m490l = {141}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$init$2 */
    public final class C02952 extends C0NU implements Function2 {
        public int label;

        public C02952(InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            return HeraCallManager.this.new C02952(interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C4D0 c4d0, InterfaceC09350Kg interfaceC09350Kg) {
            return HeraCallManager.this.new C02952(interfaceC09350Kg).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                AbstractC50863Ofy.A1N(obj);
                InterfaceC12090Wz engineStateFlow = HeraCallManager.this.getEngineStateFlow();
                AnonymousClass1 anonymousClass1 = new InterfaceC17470kT() { // from class: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager.init.2.1
                    public AnonymousClass1() {
                    }

                    @Override // p000X.InterfaceC17470kT
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
                        heraCallManager.cachedState = (EngineState) obj2;
                        return C0Es.A00;
                    }

                    public final Object emit(EngineState engineState, InterfaceC09350Kg interfaceC09350Kg) {
                        heraCallManager.cachedState = engineState;
                        return C0Es.A00;
                    }
                };
                this.label = 1;
                if (engineStateFlow.collect(anonymousClass1, this) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            throw new C20440pp();
        }

        /* renamed from: com.facebook.wearable.common.comms.hera.shared.callmanager.HeraCallManager$init$2$1 */
        public final class AnonymousClass1 implements InterfaceC17470kT {
            public AnonymousClass1() {
            }

            @Override // p000X.InterfaceC17470kT
            public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
                heraCallManager.cachedState = (EngineState) obj2;
                return C0Es.A00;
            }

            public final Object emit(EngineState engineState, InterfaceC09350Kg interfaceC09350Kg) {
                heraCallManager.cachedState = engineState;
                return C0Es.A00;
            }
        }
    }
}
