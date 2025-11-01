package com.facebook.messaging.wearable.callengine;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rsys.camera.gen.CameraModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.rsys.wearabledevicestate.gen.WearableDeviceStateApi;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.Call;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallIntent;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.Participant;
import com.google.common.util.concurrent.ListenableFuture;
import com.meta.warp.core.api.engine.camera.CameraHardware;
import com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioProxy;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraInfraProxy;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraProviderProxy;
import com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatarProxy;
import com.meta.wearable.comms.calling.hera.engine.core.FeatureCoreProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC08530Ft;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC186988qx;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22360AkL;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass463;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1920493h;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29007Dkx;
import p000X.C40591pv;
import p000X.C42811uK;
import p000X.C4BO;
import p000X.C51255Oof;
import p000X.C8S7;
import p000X.C9UY;
import p000X.HDF;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC186928qq;
import p000X.InterfaceC56206RyA;
import p000X.InterfaceC881448s;

/* loaded from: classes7.dex */
public final class RsysBridge {
    public Context A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C4BO A0C;
    public C1920493h A0D;
    public FeatureAudioProxy A0E;
    public FeatureCameraInfraProxy A0F;
    public FeatureCameraProviderProxy A0G;
    public FeatureCodecAvatarProxy A0H;
    public FeatureCoreProxy A0I;
    public C0K4 A0J;
    public Function1 A0K;
    public Function1 A0L;
    public Function1 A0M;
    public Function1 A0N;
    public Function2 A0O;
    public Function3 A0P;

    /* JADX WARN: Removed duplicated region for block: B:94:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(RsysBridge rsysBridge, Call call, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        String str;
        if (C29007Dkx.A03(44, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(rsysBridge, interfaceC09350Kg, 44);
            }
        }
        Object objA0F = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA0F);
            CallIntent callIntent = call.intent_;
            if (callIntent == null) {
                callIntent = CallIntent.DEFAULT_INSTANCE;
            }
            if (C24750yX.areEqual(callIntent.trigger_, AbstractC76793hO.A00(119))) {
                FbUserSession fbUserSession = rsysBridge.A02;
                if (C18N.A1X(C1CO.A0A(fbUserSession), 36320949285569511L)) {
                    str = ((FbUserSessionImpl) fbUserSession).A02;
                } else {
                    CallIntent callIntent2 = call.intent_;
                    if (callIntent2 == null) {
                        callIntent2 = CallIntent.DEFAULT_INSTANCE;
                    }
                    str = callIntent2.selfId_;
                }
                CallIntent callIntent3 = call.intent_;
                if (callIntent3 == null) {
                    callIntent3 = CallIntent.DEFAULT_INSTANCE;
                }
                InterfaceC56206RyA<Participant> interfaceC56206RyA = callIntent3.participants_;
                C24750yX.A0C(interfaceC56206RyA);
                for (Participant participant : interfaceC56206RyA) {
                    if (!participant.isSelf_) {
                        long jA09 = AbstractC93734aB.A09(participant.id_);
                        C24750yX.A0F(str);
                        ThreadKey threadKeyA0N = ThreadKey.A0N(jA09, Long.parseLong(str));
                        String str2 = call.id_;
                        C24750yX.A0C(str2);
                        CallIntent callIntent4 = call.intent_;
                        CallIntent callIntent5 = callIntent4;
                        if (callIntent4 == null) {
                            callIntent4 = CallIntent.DEFAULT_INSTANCE;
                        }
                        boolean z = callIntent4.startWithVideo_;
                        if (callIntent5 == null) {
                            callIntent5 = CallIntent.DEFAULT_INSTANCE;
                        }
                        String str3 = callIntent5.trigger_;
                        C24750yX.A0C(str3);
                        C9UY c9uy = new C9UY(threadKeyA0N, null, str2, str3, null, "hera", null, jA09, z, true, true, false);
                        ListenableFuture listenableFutureA0F = ((AnonymousClass463) C273418w.A0D(rsysBridge.A0A)).A0F(rsysBridge.A01, rsysBridge.A02, c9uy);
                        C29007Dkx.A00(rsysBridge, listenableFutureA0F, c29007Dkx, 1);
                        C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c29007Dkx);
                        listenableFutureA0F.addListener(new HDF(listenableFutureA0F, c42811uKA0w), C273418w.A0E(rsysBridge.A07));
                        objA0F = c42811uKA0w.A0F();
                        if (objA0F == c0ay) {
                            return c0ay;
                        }
                    }
                }
                throw new NoSuchElementException(AbstractC22351AkC.A00(5));
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA0F);
        }
        if (AnonymousClass001.A1U(objA0F)) {
            return C0Es.A00;
        }
        throw AnonymousClass001.A0P("Failed to start call!");
    }

    public final String A01() {
        AbstractC186988qx abstractC186988qxA0k = AbstractC165637oT.A0k(this.A09);
        InterfaceC881448s interfaceC881448s = CameraModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CameraModel cameraModel = (CameraModel) abstractC186988qxA0k.A05(interfaceC881448s);
        if (cameraModel == null || !cameraModel.cameraOn) {
            return null;
        }
        return AbstractC165627oS.A0v(this.A04).A1T.A01 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT;
    }

    public final List A02() {
        if (!AbstractC165627oS.A0v(this.A04).A0u()) {
            return C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C51255Oof c51255OofNewBuilder = CameraHardware.newBuilder();
        c51255OofNewBuilder.A02();
        ((CameraHardware) c51255OofNewBuilder.A00).deviceId_ = ConstantsKt.DEVICE_ID_HOST;
        c51255OofNewBuilder.A02();
        ((CameraHardware) c51255OofNewBuilder.A00).cameraId_ = ConstantsKt.CAMERA_ID_FRONT;
        c51255OofNewBuilder.A02();
        CameraHardware cameraHardware = (CameraHardware) c51255OofNewBuilder.A00;
        cameraHardware.bitField0_ |= 2;
        cameraHardware.isHost_ = true;
        arrayListA0t.add(c51255OofNewBuilder.A01());
        if (AbstractC165627oS.A0v(this.A04).A1T.A01()) {
            C51255Oof c51255OofNewBuilder2 = CameraHardware.newBuilder();
            c51255OofNewBuilder2.A02();
            ((CameraHardware) c51255OofNewBuilder2.A00).deviceId_ = ConstantsKt.DEVICE_ID_HOST;
            c51255OofNewBuilder2.A02();
            ((CameraHardware) c51255OofNewBuilder2.A00).cameraId_ = ConstantsKt.CAMERA_ID_BACK;
            c51255OofNewBuilder2.A02();
            CameraHardware cameraHardware2 = (CameraHardware) c51255OofNewBuilder2.A00;
            cameraHardware2.bitField0_ |= 2;
            cameraHardware2.isHost_ = true;
            arrayListA0t.add(c51255OofNewBuilder2.A01());
        }
        return AbstractC12100Xa.A0m(arrayListA0t);
    }

    public final void A03() {
        String str;
        AbstractC186988qx abstractC186988qxA0k = AbstractC165637oT.A0k(this.A09);
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        State state = (State) abstractC186988qxA0k.A05(interfaceC881448s);
        String str2 = null;
        if (state == null || (str = state.localCallId) == null) {
            C18960nH.A0E("RsysBridge", "callId is null when invoking notifyActiveCameraUpdated. Call may be ended.");
            return;
        }
        AbstractC186988qx abstractC186988qxA0k2 = AbstractC165637oT.A0k(this.A09);
        InterfaceC881448s interfaceC881448s2 = CameraModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s2);
        CameraModel cameraModel = (CameraModel) abstractC186988qxA0k2.A05(interfaceC881448s2);
        if (cameraModel != null && cameraModel.cameraOn) {
            str2 = ConstantsKt.DEVICE_ID_HOST;
        }
        this.A0P.invoke(str, str2, A01());
    }

    public final void A04() {
        AbstractC165617oR.A0M(this.A09).A02(this.A0C);
        ((C40591pv) C273418w.A0D(this.A0B)).A02(this.A0D);
    }

    public final void A05(String str, boolean z) {
        this.A0J.getValue();
        InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(str);
        if (interfaceC186928qq != null) {
            InterfaceC881448s interfaceC881448s = WearableDeviceStateApi.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            WearableDeviceStateApi wearableDeviceStateApi = (WearableDeviceStateApi) interfaceC186928qq.AZE(interfaceC881448s);
            if (wearableDeviceStateApi != null) {
                wearableDeviceStateApi.setWearableVideoState(z);
                return;
            }
        }
        C18960nH.A0E("WearableRsysLogger", "Call or wearable device state api is null when setting video state");
    }

    public final boolean A06() {
        return AbstractC08530Ft.A00(this.A01, "android.permission.CAMERA") == 0;
    }
}
