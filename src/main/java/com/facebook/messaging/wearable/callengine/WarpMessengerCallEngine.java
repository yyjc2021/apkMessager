package com.facebook.messaging.wearable.callengine;

import android.content.Context;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger;
import com.facebook.wearable.common.comms.hera.shared.context.HeraContext;
import com.facebook.wearable.common.comms.hera.shared.engine.HeraCallEngineStateKt;
import com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine;
import com.facebook.wearable.common.comms.hera.shared.engine.WarpEngineConsensusPrimaryWithConnectionImpl;
import com.facebook.wearable.common.comms.hera.shared.engine.config.HeraCallEngineConfig;
import com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallCoreActions$CallDelta;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallCoreState;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint;
import com.meta.hera.engine.device.Device;
import com.meta.hera.engine.device.DeviceActions$RegisterDevice;
import com.meta.hera.engine.device.DeviceActions$UpdatePeripheralState;
import com.meta.hera.engine.device.PhonePeripheralState;
import com.meta.warp.core.api.engine.camera.CameraActions$RegisterCameraHardware;
import com.meta.warp.core.api.engine.video.VideoCallState;
import com.meta.wearable.comms.calling.hera.engine.base.Any;
import com.meta.wearable.comms.calling.hera.engine.base.EngineState;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraApi;
import com.meta.wearable.comms.calling.hera.engine.device.FeatureDeviceProxy;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC069208n;
import p000X.AbstractC08530Ft;
import p000X.AbstractC22360AkL;
import p000X.AbstractC42831uN;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51190OmI;
import p000X.AbstractC51198OmT;
import p000X.AbstractC51201Oma;
import p000X.AbstractC51238Oo2;
import p000X.AbstractC53357QDp;
import p000X.AbstractC53362QDu;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.C0AQ;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NH;
import p000X.C0RU;
import p000X.C0WF;
import p000X.C17700kr;
import p000X.C18170lm;
import p000X.C18960nH;
import p000X.C22372AkY;
import p000X.C22708Aq8;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C273418w;
import p000X.C28995Dkl;
import p000X.C36565HYs;
import p000X.C40561pr;
import p000X.C40591pv;
import p000X.C40811JTm;
import p000X.C42451tj;
import p000X.C4D0;
import p000X.C51173OlY;
import p000X.C51176Olb;
import p000X.C51179Olz;
import p000X.C51211Omm;
import p000X.C51219OnR;
import p000X.C51220OnS;
import p000X.C51221OnT;
import p000X.C51223OnY;
import p000X.C51224OnZ;
import p000X.C51226One;
import p000X.C51227Onf;
import p000X.C51228Ong;
import p000X.C51231Onr;
import p000X.C51232Ons;
import p000X.C51236Onz;
import p000X.C51237Oo1;
import p000X.C51239Oo3;
import p000X.C51261Ooq;
import p000X.C51289OpW;
import p000X.C95764e4;
import p000X.EnumC51230Onq;
import p000X.EnumC51234Onw;
import p000X.EnumC51235Onx;
import p000X.EnumC51260Oop;
import p000X.EnumC51294Oph;
import p000X.EnumC51305Oq1;
import p000X.EnumC52267PjZ;
import p000X.HZ8;
import p000X.HZB;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12090Wz;
import p000X.InterfaceC55782RpU;
import p000X.InterfaceC55849Rr0;
import p000X.InterfaceC55927Rsd;
import p000X.InterfaceC56206RyA;
import p000X.QC6;
import p000X.QWF;

/* loaded from: classes10.dex */
public final class WarpMessengerCallEngine implements IHeraHostCallEngine, InterfaceC55927Rsd, InterfaceC55782RpU, InterfaceC55849Rr0 {
    public CallCoreActions$CallDelta A00;
    public EnumC51294Oph A01;
    public C51289OpW A02;
    public EnumC51260Oop A03;
    public EnumC51305Oq1 A04;
    public EnumC52267PjZ A05;
    public VideoCallState A06;
    public String A07;
    public List A08;
    public boolean A09;
    public boolean A0A;
    public Context A0B;
    public final Context A0C;
    public final FbUserSession A0D;
    public final C0NH A0E;
    public final C40811JTm A0F;
    public final RsysBridge A0G;
    public final IHeraHostEventLogger A0H;
    public final HeraContext A0I;
    public final WarpEngineConsensusPrimaryWithConnectionImpl A0J;
    public final HeraCallEngineConfig A0K;
    public final ILifecycleObserver.LifecycleListener A0L;
    public final FeatureDeviceProxy A0M;
    public final C4D0 A0N;
    public final C0WF A0O;
    public final C51221OnT A0P;
    public final C51179Olz A0Q;
    public final C36565HYs A0R;
    public final HZB A0S;
    public final C51227Onf A0T;
    public final C51226One A0U;
    public final C51220OnS A0V;
    public final C51219OnR A0W;
    public final C51228Ong A0X;

    public /* synthetic */ WarpMessengerCallEngine(Context context, FbUserSession fbUserSession, C0NH c0nh, HeraCallEngineConfig heraCallEngineConfig) {
        C51211Omm c51211OmmA01;
        HeraContext heraContext = heraCallEngineConfig.heraContext;
        String strA0t = AbstractC50863Ofy.A0t(C4D0.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0O();
        }
        C4D0 c4d0A02 = (C4D0) heraContext.getObject(strA0t);
        if (c4d0A02 == null) {
            AbstractC63382tr abstractC63382tr = QC6.A00;
            if (abstractC63382tr == null) {
                C24750yX.A0O("Background");
                throw C0RU.createAndThrow();
            }
            c4d0A02 = AbstractC42831uN.A02(C0AQ.A02(abstractC63382tr, new C42451tj(null)));
        }
        EngineState engineState = EngineState.DEFAULT_INSTANCE;
        C24750yX.A0C(engineState);
        CallCoreState callCoreState = CallCoreState.DEFAULT_INSTANCE;
        C24750yX.A0C(callCoreState);
        C51179Olz c51179Olz = new C51179Olz(AbstractC51201Oma.A01(callCoreState, engineState), c4d0A02, new HZ8());
        HZB hzb = new HZB(c51179Olz);
        C51220OnS c51220OnS = new C51220OnS(c51179Olz);
        WarpEngineConsensusPrimaryWithConnectionImpl warpEngineConsensusPrimaryWithConnectionImpl = new WarpEngineConsensusPrimaryWithConnectionImpl(heraCallEngineConfig);
        C51219OnR c51219OnR = new C51219OnR(c51179Olz);
        C51221OnT c51221OnT = new C51221OnT(c51179Olz);
        C51228Ong c51228Ong = new C51228Ong(c51179Olz);
        C51227Onf c51227Onf = new C51227Onf(c51179Olz);
        C36565HYs c36565HYs = new C36565HYs(c51179Olz);
        C51226One c51226One = new C51226One(c51179Olz);
        AbstractC22360AkL.A1O(c0nh, fbUserSession);
        this.A0C = context;
        this.A0K = heraCallEngineConfig;
        this.A0E = c0nh;
        this.A0D = fbUserSession;
        this.A0N = c4d0A02;
        this.A0Q = c51179Olz;
        this.A0S = hzb;
        this.A0V = c51220OnS;
        this.A0J = warpEngineConsensusPrimaryWithConnectionImpl;
        this.A0W = c51219OnR;
        this.A0P = c51221OnT;
        this.A0X = c51228Ong;
        this.A0T = c51227Onf;
        this.A0R = c36565HYs;
        this.A0U = c51226One;
        HeraContext heraContext2 = heraCallEngineConfig.heraContext;
        this.A0I = heraContext2;
        String strA00 = AbstractC069208n.A00(RsysBridge.class);
        if (strA00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        RsysBridge rsysBridge = (RsysBridge) heraContext2.getObject(strA00);
        if (rsysBridge == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0G = rsysBridge;
        String strA002 = AbstractC069208n.A00(IHeraHostEventLogger.class);
        if (strA002 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        IHeraHostEventLogger iHeraHostEventLogger = (IHeraHostEventLogger) heraContext2.getObject(strA002);
        if (iHeraHostEventLogger == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0H = iHeraHostEventLogger;
        this.A0M = new C51224OnZ(this);
        this.A04 = EnumC51305Oq1.AUDIO_STREAM_STATE_UNSPECIFIED;
        this.A01 = EnumC51294Oph.VIDEO_STREAM_STATE_UNSPECIFIED;
        VideoCallState videoCallState = VideoCallState.DEFAULT_INSTANCE;
        C24750yX.A0C(videoCallState);
        this.A06 = videoCallState;
        CallCoreActions$CallDelta callCoreActions$CallDelta = CallCoreActions$CallDelta.DEFAULT_INSTANCE;
        C24750yX.A0C(callCoreActions$CallDelta);
        this.A00 = callCoreActions$CallDelta;
        this.A05 = EnumC52267PjZ.CODEC_AVATAR_STREAM_STATE_UNSPECIFIED;
        this.A0L = new C51223OnY(this);
        this.A08 = C17700kr.A00;
        this.A0O = HeraCallEngineStateKt.getCurrentCallCameraStateFlow(this.A0Q.A02, c4d0A02);
        C51176Olb c51176OlbA01 = ((C95764e4) C271818c.A00(68241).get()).A01();
        this.A0F = (c51176OlbA01 == null || (c51211OmmA01 = c51176OlbA01.A01()) == null) ? null : c51211OmmA01.A00;
    }

    public static final Device A00(WarpMessengerCallEngine warpMessengerCallEngine) {
        C51231Onr c51231OnrNewBuilder = Device.newBuilder();
        ((Device) AbstractC51198OmT.A00(c51231OnrNewBuilder)).id_ = String.valueOf(QWF.A01.A00.nodeId);
        String str = Build.MODEL;
        Device device = (Device) AbstractC51198OmT.A00(c51231OnrNewBuilder);
        str.getClass();
        device.bitField0_ |= 1;
        device.name_ = str;
        ((Device) AbstractC51198OmT.A00(c51231OnrNewBuilder)).role_ = EnumC51230Onq.DEVICE_ROLE_HOST.getNumber();
        ((Device) AbstractC51198OmT.A00(c51231OnrNewBuilder)).type_ = warpMessengerCallEngine.A0K.deviceType.getNumber();
        C51232Ons c51232OnsNewBuilder = PhonePeripheralState.newBuilder();
        EnumC51260Oop enumC51260Oop = warpMessengerCallEngine.A03;
        if (enumC51260Oop != null) {
            PhonePeripheralState phonePeripheralState = (PhonePeripheralState) AbstractC51198OmT.A00(c51232OnsNewBuilder);
            phonePeripheralState.phoneApplicationLifecycleState_ = enumC51260Oop.getNumber();
            phonePeripheralState.bitField0_ |= 1;
        }
        RsysBridge rsysBridge = warpMessengerCallEngine.A0G;
        warpMessengerCallEngine.A0A = rsysBridge.A06();
        EnumC51235Onx enumC51235Onx = rsysBridge.A06() ? EnumC51235Onx.PHONE_CAMERA_PERMISSION_STATE_GRANTED : EnumC51235Onx.PHONE_CAMERA_PERMISSION_STATE_DENIED;
        PhonePeripheralState phonePeripheralState2 = (PhonePeripheralState) AbstractC51198OmT.A00(c51232OnsNewBuilder);
        phonePeripheralState2.phoneCameraPermissionState_ = enumC51235Onx.getNumber();
        phonePeripheralState2.bitField0_ |= 2;
        warpMessengerCallEngine.A09 = AnonymousClass001.A1O(AbstractC08530Ft.A00(rsysBridge.A01, "android.permission.RECORD_AUDIO"));
        EnumC51234Onw enumC51234Onw = AbstractC08530Ft.A00(rsysBridge.A01, "android.permission.RECORD_AUDIO") == 0 ? EnumC51234Onw.PHONE_AUDIO_PERMISSION_STATE_GRANTED : EnumC51234Onw.PHONE_AUDIO_PERMISSION_STATE_DENIED;
        PhonePeripheralState phonePeripheralState3 = (PhonePeripheralState) AbstractC51198OmT.A00(c51232OnsNewBuilder);
        phonePeripheralState3.phoneAudioPermissionState_ = enumC51234Onw.getNumber();
        phonePeripheralState3.bitField0_ |= 4;
        AbstractC51181Om7 abstractC51181Om7A01 = c51232OnsNewBuilder.A01();
        Device device2 = (Device) AbstractC51198OmT.A00(c51231OnrNewBuilder);
        device2.peripheralState_ = abstractC51181Om7A01;
        device2.peripheralStateCase_ = 7;
        return (Device) c51231OnrNewBuilder.A01();
    }

    public static final void A01(WarpMessengerCallEngine warpMessengerCallEngine) {
        if (warpMessengerCallEngine.A03 == EnumC51260Oop.PHONE_APPLICATION_LIFECYCLE_STATE_FOREGROUND && !warpMessengerCallEngine.A0A) {
            A05(warpMessengerCallEngine, warpMessengerCallEngine.A0G.A06());
        }
        C51232Ons c51232OnsNewBuilder = PhonePeripheralState.newBuilder();
        EnumC51260Oop enumC51260Oop = warpMessengerCallEngine.A03;
        PhonePeripheralState phonePeripheralState = (PhonePeripheralState) AbstractC51198OmT.A00(c51232OnsNewBuilder);
        phonePeripheralState.phoneApplicationLifecycleState_ = enumC51260Oop.getNumber();
        A02(warpMessengerCallEngine, c51232OnsNewBuilder, phonePeripheralState, phonePeripheralState.bitField0_ | 1);
    }

    public static void A02(WarpMessengerCallEngine warpMessengerCallEngine, C51232Ons c51232Ons, PhonePeripheralState phonePeripheralState, int i) {
        phonePeripheralState.bitField0_ = i;
        C51261Ooq c51261OoqNewBuilder = DeviceActions$UpdatePeripheralState.newBuilder();
        String strValueOf = String.valueOf(QWF.A01.A00.nodeId);
        c51261OoqNewBuilder.A02();
        ((DeviceActions$UpdatePeripheralState) c51261OoqNewBuilder.A00).deviceId_ = strValueOf;
        c51261OoqNewBuilder.A03(c51232Ons);
        warpMessengerCallEngine.dispatchBlocking(AbstractC53357QDp.A02.A01(c51261OoqNewBuilder.A01()));
    }

    public static final void A03(WarpMessengerCallEngine warpMessengerCallEngine, List list) {
        list.size();
        if (!list.isEmpty()) {
            warpMessengerCallEngine.A08 = list;
        }
        C51237Oo1 c51237Oo1NewBuilder = CameraActions$RegisterCameraHardware.newBuilder();
        CameraActions$RegisterCameraHardware cameraActions$RegisterCameraHardware = (CameraActions$RegisterCameraHardware) AbstractC51198OmT.A00(c51237Oo1NewBuilder);
        InterfaceC56206RyA interfaceC56206RyABkp = cameraActions$RegisterCameraHardware.cameras_;
        if (!((AbstractC51190OmI) interfaceC56206RyABkp).A00) {
            interfaceC56206RyABkp = interfaceC56206RyABkp.Bkp(AbstractC50864Ofz.A0E(interfaceC56206RyABkp));
            cameraActions$RegisterCameraHardware.cameras_ = interfaceC56206RyABkp;
        }
        AbstractC51238Oo2.A03(list, interfaceC56206RyABkp);
        warpMessengerCallEngine.dispatchBlocking(AbstractC53362QDu.A01.A01(c51237Oo1NewBuilder.A01()));
    }

    public static final void A04(WarpMessengerCallEngine warpMessengerCallEngine, boolean z) {
        warpMessengerCallEngine.A09 = z;
        C51232Ons c51232OnsNewBuilder = PhonePeripheralState.newBuilder();
        EnumC51234Onw enumC51234Onw = z ? EnumC51234Onw.PHONE_AUDIO_PERMISSION_STATE_GRANTED : EnumC51234Onw.PHONE_AUDIO_PERMISSION_STATE_DENIED;
        PhonePeripheralState phonePeripheralState = (PhonePeripheralState) AbstractC51198OmT.A00(c51232OnsNewBuilder);
        phonePeripheralState.phoneAudioPermissionState_ = enumC51234Onw.getNumber();
        A02(warpMessengerCallEngine, c51232OnsNewBuilder, phonePeripheralState, phonePeripheralState.bitField0_ | 4);
    }

    public static final void A05(WarpMessengerCallEngine warpMessengerCallEngine, boolean z) {
        warpMessengerCallEngine.A0A = z;
        C51232Ons c51232OnsNewBuilder = PhonePeripheralState.newBuilder();
        EnumC51235Onx enumC51235Onx = z ? EnumC51235Onx.PHONE_CAMERA_PERMISSION_STATE_GRANTED : EnumC51235Onx.PHONE_CAMERA_PERMISSION_STATE_DENIED;
        PhonePeripheralState phonePeripheralState = (PhonePeripheralState) AbstractC51198OmT.A00(c51232OnsNewBuilder);
        phonePeripheralState.phoneCameraPermissionState_ = enumC51235Onx.getNumber();
        A02(warpMessengerCallEngine, c51232OnsNewBuilder, phonePeripheralState, phonePeripheralState.bitField0_ | 2);
    }

    @Override // p000X.InterfaceC55782RpU
    @NeverInline
    public void dispatchBlocking(Any any) {
        C24750yX.A0G(any, 0);
        this.A0Q.dispatchBlocking(any);
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine
    public Context getActivityContext() {
        return this.A0B;
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine
    public ILifecycleObserver.LifecycleListener getAppLifecycleListener() {
        return this.A0L;
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine
    public FeatureCameraApi getCameraApi() {
        Object value = this.A0T.A01.getValue();
        C24750yX.A0C(value);
        return (FeatureCameraApi) value;
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine
    public IRemoteRtcEndpoint getConnection() {
        return this.A0J.connection;
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine
    public String getCurrentCallId() {
        return this.A07;
    }

    @Override // p000X.InterfaceC55927Rsd
    public EngineState getState() {
        return this.A0Q.getState();
    }

    @Override // p000X.InterfaceC55927Rsd
    public C0WF getStateFlow() {
        return this.A0Q.A02;
    }

    @Override // p000X.InterfaceC55927Rsd
    public C0WF getStateFlowOpt() {
        return this.A0Q.A03;
    }

    @Override // p000X.InterfaceC55927Rsd
    public InterfaceC12090Wz getStateFlowOptNonConflated() {
        return this.A0Q.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    @Override // p000X.InterfaceC55849Rr0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object init(InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        WarpMessengerCallEngine warpMessengerCallEngine;
        if (C28995Dkl.A00(18, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 18);
            }
        }
        Object obj = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            AbstractC50863Ofy.A1N(obj);
            C36565HYs c36565HYs = this.A0R;
            C22372AkY c22372AkY = new C22372AkY(this, null, 28);
            c28995Dkl.A01 = this;
            c28995Dkl.A00 = 1;
            if (c36565HYs.A02(c28995Dkl, c22372AkY) == c0ay) {
                return c0ay;
            }
            warpMessengerCallEngine = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            warpMessengerCallEngine = (WarpMessengerCallEngine) c28995Dkl.A01;
            C0AX.A01(obj);
        }
        C18960nH.A0F("WarpMessengerCallEngine", "initialized");
        warpMessengerCallEngine.A0J.forcePush();
        C18960nH.A0F("WarpMessengerCallEngine", "Connection bridge initialized & force pushed");
        Device deviceA00 = A00(warpMessengerCallEngine);
        C51236Onz c51236OnzNewBuilder = DeviceActions$RegisterDevice.newBuilder();
        DeviceActions$RegisterDevice deviceActions$RegisterDevice = (DeviceActions$RegisterDevice) AbstractC51198OmT.A00(c51236OnzNewBuilder);
        deviceA00.getClass();
        deviceActions$RegisterDevice.device_ = deviceA00;
        warpMessengerCallEngine.dispatchBlocking(AbstractC53357QDp.A00.A01(c51236OnzNewBuilder.A01()));
        RsysBridge rsysBridge = warpMessengerCallEngine.A0G;
        rsysBridge.A0N = new C51173OlY(warpMessengerCallEngine, 0);
        rsysBridge.A0K = new C51173OlY(warpMessengerCallEngine, 1);
        rsysBridge.A0M = new C51173OlY(warpMessengerCallEngine, 2);
        rsysBridge.A0P = new C22708Aq8(warpMessengerCallEngine, 1);
        rsysBridge.A0O = new C51239Oo3(warpMessengerCallEngine, 0);
        rsysBridge.A0L = new C51173OlY(warpMessengerCallEngine, 3);
        ((C40561pr) C273418w.A0D(rsysBridge.A09)).A03(rsysBridge.A0C, C18170lm.A00);
        ((C40591pv) C273418w.A0D(rsysBridge.A0B)).A01(rsysBridge.A0D);
        A03(warpMessengerCallEngine, rsysBridge.A02());
        C18960nH.A0F("WarpMessengerCallEngine", "rsys bridge hooked up!");
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC55849Rr0
    public Object reset(InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        this.A0G.A04();
        Object objA01 = this.A0R.A01(interfaceC09350Kg);
        return objA01 != C0AY.A02 ? C0Es.A00 : objA01;
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine
    public void setActivityContext(Context context) {
        this.A0B = context;
        this.A0G.A00 = context;
    }
}
