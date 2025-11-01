package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.AccountSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.appstate.gen.AppstateApi;
import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.audio.gen.AudioProxy;
import com.facebook.rsys.audio.gen.EnableAudioParameters;
import com.facebook.rsys.audiomodule.gen.AudioModule;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callmanager.callclient.gen.CallClient;
import com.facebook.rsys.callmanager.gen.Call;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.camera.gen.CameraApi;
import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;
import com.facebook.rsys.crypto.gen.CryptoApi;
import com.facebook.rsys.devxcallagent.gen.DevXAgentCallConfig;
import com.facebook.rsys.grid.gen.GridApi;
import com.facebook.rsys.grid.gen.GridProxy;
import com.facebook.rsys.mediastats.gen.MediaStatsApi;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridApi;
import com.facebook.rsys.raisehands.gen.RaiseHandsApi;
import com.facebook.rsys.roomtypecalling.gen.CallingAppContextUtils;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.rsys.screenshare.gen.ScreenShareApi;
import com.facebook.rsys.screenshare.gen.ScreenShareProxy;
import com.facebook.rsys.state.gen.State;
import com.facebook.rsys.tslog.gen.TslogApi;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy;
import com.facebook.rsys.videoscore.gen.VideoScoreProxy;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptions;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptionsApi;
import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.8NP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8NP extends CallClient implements InterfaceC22301AjO, C4AN {
    public C51176Olb A00;
    public Call A01;
    public CallApi A02;
    public C8PV A03;
    public C8MY A04;
    public final Context A05;
    public final FbUserSession A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C8NW A0H;
    public final AccountSession A0I;
    public final CallContext A0J;
    public final C8NT A0K;
    public final C8NS A0L;
    public final String A0M;
    public final C0K4 A0N;
    public final C0K4 A0O;
    public final C0K4 A0P;
    public final C8NR A0Q;
    public final AudioProxy A0R;
    public final Map A0S;

    public C8NP(Context context, Handler handler, FbUserSession fbUserSession, AccountSession accountSession, AudioModule audioModule, CallContext callContext, DevXAgentCallConfig devXAgentCallConfig, String str) {
        C51176Olb c51176Olb;
        C51211Omm c51211OmmA01;
        AudioProxy audioProxy;
        C24750yX.A0G(context, 1);
        this.A05 = context;
        this.A0M = str;
        this.A0J = callContext;
        this.A06 = fbUserSession;
        new C271918d(67482).get();
        this.A0Q = new C8NR(context, handler, fbUserSession, this);
        this.A0D = C273318u.A00(67483);
        this.A0B = C273318u.A00(67484);
        this.A0G = C273518x.A00(68241);
        this.A0C = C273318u.A00(66449);
        this.A07 = C273318u.A00(68208);
        this.A08 = C273518x.A00(32776);
        this.A09 = C273318u.A00(67481);
        this.A0F = C273518x.A00(66853);
        this.A0L = new C8NS();
        this.A0K = new C8NT();
        this.A0S = new HashMap();
        this.A0E = C273318u.A01(context, 67035);
        C9U1 c9u1 = null;
        if (devXAgentCallConfig != null && (audioProxy = devXAgentCallConfig.audioProxy) != null) {
            c9u1 = new C9U1(audioProxy);
        }
        this.A0R = c9u1;
        this.A0A = C273518x.A00(66450);
        this.A0O = AnonymousClass016.A01(new C186688qS(40, devXAgentCallConfig, this));
        this.A0P = AnonymousClass016.A00(C0RG.A01, new C186638qM(this, 2));
        this.A0N = AnonymousClass016.A01(new C186638qM(this, 1));
        ((C4N0) this.A08.A00.get()).A03(this);
        this.A0I = accountSession;
        C273318u.A05(context, 68437);
        this.A00 = ((C95764e4) this.A0G.A00.get()).A01();
        C40811JTm c40811JTm = (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320949287863286L) || (c51176Olb = this.A00) == null || (c51211OmmA01 = c51176Olb.A01()) == null) ? null : c51211OmmA01.A00;
        this.A09.A00.get();
        String str2 = this.A0M;
        ScreenShareProxy screenShareProxy = (ScreenShareProxy) this.A0E.A00.get();
        this.A0D.A00.get();
        VideoScoreProxy videoScoreProxy = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320648636678777L) ? (VideoScoreProxy) AbstractC272018e.A05(131939) : null;
        CallContext callContext2 = this.A0J;
        C24750yX.A0G(callContext2, 0);
        this.A0H = new C8NW(context, fbUserSession, c40811JTm, audioModule, screenShareProxy, videoScoreProxy, str2, CallingAppContextUtils.CProxy.getIsMetaAiCall(callContext2));
        AbstractC79973nY.A01(null, this.A0M, false).A01(new C186618qK(this, 30), true);
    }

    public final AudioProxy A00() {
        AudioProxy audioProxy = this.A0R;
        if (audioProxy == null) {
            return (AudioProxy) (((C174148Bf) this.A0F.A00.get()).A01() ? this.A0N.getValue() : this.A0B.A00.get());
        }
        return audioProxy;
    }

    @Override // p000X.InterfaceC22301AjO
    public void A3f(boolean z, boolean z2) {
        CallApi callApi = this.A02;
        if (callApi == null) {
            throw AnonymousClass001.A0P("Used before CallClient is ready");
        }
        callApi.accept(z, z, z2);
    }

    @Override // p000X.InterfaceC22301AjO
    public void A3i(ArrayList arrayList) {
        C8PV c8pv = this.A03;
        if (c8pv != null) {
            CryptoApi cryptoApi = (CryptoApi) c8pv.A00.A01(CryptoApi.CONVERTER);
            if (cryptoApi != null) {
                cryptoApi.ackNewDeviceNotifications(arrayList);
                return;
            }
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC22301AjO
    public void A3j(ArrayList arrayList) {
        C8PV c8pv = this.A03;
        if (c8pv != null) {
            CryptoApi cryptoApi = (CryptoApi) c8pv.A00.A01(CryptoApi.CONVERTER);
            if (cryptoApi != null) {
                cryptoApi.ackUiDisplayedParticipantIds(arrayList);
                return;
            }
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC22301AjO
    public void A7G(ArrayList arrayList) {
        CallApi callApi = this.A02;
        if (callApi == null) {
            throw AnonymousClass001.A0P("Used before CallClient is ready");
        }
        callApi.addUsers(arrayList, null);
    }

    @Override // p000X.InterfaceC22301AjO
    public void A93(InterfaceC22301AjO interfaceC22301AjO) {
        throw AnonymousClass001.A0q("Cannot apply actual call to another call.");
    }

    @Override // p000X.InterfaceC22301AjO
    public void A9N(Integer num, ArrayList arrayList) {
        C24750yX.A0G(num, 1);
        CallApi callApi = this.A02;
        if (callApi == null) {
            throw AnonymousClass001.A0P("Used before CallClient is ready");
        }
        callApi.respondToApprovalRequests(arrayList, num.intValue());
    }

    @Override // p000X.InterfaceC22301AjO
    public void AQQ(boolean z) {
        CameraApi cameraApi = ((C8PE) this.A0O.getValue()).A00;
        if (cameraApi == null) {
            throw AnonymousClass001.A0P("Api used before proxy is ready");
        }
        cameraApi.enableCamera(z);
        ((C174278Bu) this.A0A.A00.get()).A00.markerPoint(887568194, "camera_api_enable_camera");
    }

    @Override // p000X.InterfaceC22301AjO
    public void AQY(boolean z) {
        List listSingletonList = Collections.singletonList(new EnableAudioParameters(null, 1, z));
        C24750yX.A0C(listSingletonList);
        AZt().enableAudio(new ArrayList(listSingletonList));
        QuickPerformanceLogger quickPerformanceLogger = ((C174278Bu) this.A0A.A00.get()).A00;
        quickPerformanceLogger.markerPoint(887558797, "audio_api_enable_audio");
        quickPerformanceLogger.markerEnd(887558797, (short) 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    @Override // p000X.InterfaceC22301AjO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ARD(int i, String str) {
        boolean z;
        C24750yX.A0G(str, 1);
        CallApi callApi = this.A02;
        if (callApi == null) {
            throw AnonymousClass001.A0P("Used before CallClient is ready");
        }
        if (i != 4) {
            z = i != 20;
        }
        callApi.end(i, str, z);
        C174278Bu.A00(this.A0A).markerPoint(887560851, "call_api_end_call");
    }

    @Override // p000X.InterfaceC22301AjO
    public void AUm() {
        this.A0Q.A09();
        CallApi callApi = this.A02;
        if (callApi == null) {
            throw AnonymousClass001.A0P("Used before CallClient is ready");
        }
        callApi.finishSetup();
    }

    @Override // p000X.InterfaceC22301AjO
    public C9U0 AZ4() {
        if (C174148Bf.A00(this.A0F)) {
            return (C9U0) this.A0N.getValue();
        }
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public AppstateApi AZZ() {
        C8PV c8pv = this.A03;
        if (c8pv == null) {
            return null;
        }
        return (AppstateApi) c8pv.A00.A01(AppstateApi.CONVERTER);
    }

    @Override // p000X.InterfaceC22301AjO
    public AudioApi AZt() {
        AudioApi audioApi;
        AudioProxy audioProxy = this.A0R;
        if (audioProxy != null) {
            audioApi = ((C9U1) audioProxy).A00;
            if (audioApi == null) {
                throw AnonymousClass001.A0O();
            }
        } else if (((C174148Bf) this.A0F.A00.get()).A01()) {
            audioApi = ((C9U0) this.A0N.getValue()).A00;
            if (audioApi == null) {
                throw AnonymousClass001.A0P("setApi must be called");
            }
        } else {
            audioApi = ((C8PC) this.A0B.A00.get()).A00;
            if (audioApi == null) {
                throw AnonymousClass001.A0P("Api is used before proxy is ready");
            }
        }
        return audioApi;
    }

    @Override // p000X.InterfaceC22301AjO
    public AudioDeviceApi AZz() {
        C8PV c8pv = this.A03;
        if (c8pv == null) {
            return null;
        }
        return (AudioDeviceApi) c8pv.A00.A01(AudioDeviceApi.CONVERTER);
    }

    @Override // p000X.InterfaceC22301AjO
    public CallApi AdE() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22301AjO
    public CallContext AdF() {
        return this.A0J;
    }

    @Override // p000X.InterfaceC22301AjO
    public CowatchPlayerApi Agv() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public Integer Aha() {
        State stateA00;
        AbstractC186988qx abstractC186988qx = ((C80023nd) ((C8O2) this.A0H.A0D.getValue()).A05.AqB().invoke()).A00;
        if (abstractC186988qx == null || (stateA00 = C8QV.A00(abstractC186988qx)) == null) {
            return null;
        }
        return Integer.valueOf(stateA00.callState);
    }

    @Override // p000X.InterfaceC22301AjO
    public GridApi Aqb() {
        GridProxy gridProxy = this.A0H.getGridProxy();
        if (gridProxy != null) {
            return ((C176768Nk) gridProxy).A00;
        }
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public C8MY AwN() {
        return this.A04;
    }

    @Override // p000X.InterfaceC22301AjO
    public String Awk() {
        return this.A0M;
    }

    @Override // p000X.InterfaceC22301AjO
    public MediaStatsApi Ayh() {
        MediaStatsApi mediaStatsApi = this.A0K.A00;
        AnonymousClass066.A01(mediaStatsApi, "Used before proxy is ready");
        C24750yX.A0C(mediaStatsApi);
        return mediaStatsApi;
    }

    @Override // p000X.InterfaceC22301AjO
    public MosaicGridApi B18() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public RaiseHandsApi B8Q() {
        C8PV c8pv = this.A03;
        if (c8pv == null) {
            return null;
        }
        return (RaiseHandsApi) c8pv.A00.A01(RaiseHandsApi.CONVERTER);
    }

    @Override // p000X.InterfaceC22301AjO
    public ScreenShareApi BCA() {
        ScreenShareProxy screenShareProxy = this.A0H.A0B;
        if (screenShareProxy == null) {
            return null;
        }
        ScreenShareApi screenShareApi = ((C8NV) screenShareProxy).A02;
        if (screenShareApi != null) {
            return screenShareApi;
        }
        C24750yX.A0O("api");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC22301AjO
    public TslogApi BLF() {
        C8PV c8pv = this.A03;
        if (c8pv == null) {
            return null;
        }
        return (TslogApi) c8pv.A00.A01(TslogApi.CONVERTER);
    }

    @Override // p000X.InterfaceC22301AjO
    public VideoEffectCommunicationApi BNE() {
        VideoEffectCommunicationProxy videoEffectCommunicationProxy = this.A0H.getVideoEffectCommunicationProxy();
        if (videoEffectCommunicationProxy != null) {
            return ((C176778Nr) videoEffectCommunicationProxy).A00;
        }
        return null;
    }

    @Override // p000X.InterfaceC21936Acv
    public void BQ5(RSVideoFrame rSVideoFrame) {
        C8NR c8nr = this.A0Q;
        CameraApi cameraApi = ((C8PE) this.A0O.getValue()).A00;
        if (cameraApi == null) {
            throw AnonymousClass001.A0P("Api used before proxy is ready");
        }
        c8nr.A00 = C273418w.A00(c8nr.A03);
        C273418w.A0E(c8nr.A05).execute(new ASO(cameraApi, rSVideoFrame));
    }

    @Override // p000X.InterfaceC22301AjO
    public boolean BYD() {
        Integer numAha = Aha();
        if (numAha == null) {
            return false;
        }
        int iIntValue = numAha.intValue();
        return iIntValue == 0 || iIntValue == 4;
    }

    @Override // p000X.C4AN
    public Map Cih() {
        return this.A0Q.A08((C8O2) this.A0H.A0D.getValue());
    }

    @Override // p000X.InterfaceC22301AjO
    public void CpN(ArrayList arrayList) {
        CallApi callApi = this.A02;
        if (callApi == null) {
            throw AnonymousClass001.A0P("Used before CallClient is ready");
        }
        callApi.removeUsers(arrayList);
    }

    @Override // p000X.InterfaceC22301AjO
    public void Cuu(FbWebrtcDataMessage fbWebrtcDataMessage) {
        C8NR c8nr = this.A0Q;
        c8nr.A0A.getValue();
        C8NR.A01(c8nr, fbWebrtcDataMessage, false);
    }

    @Override // p000X.InterfaceC22301AjO
    public void Cuw(FbWebrtcDataMessage fbWebrtcDataMessage) {
        C8NR c8nr = this.A0Q;
        if (C18P.A1Z(c8nr.A0A)) {
            c8nr.A01.post(new ASP(c8nr, fbWebrtcDataMessage));
        } else {
            C8NR.A01(c8nr, fbWebrtcDataMessage, true);
        }
    }

    @Override // p000X.InterfaceC22301AjO
    public void Cx2(RtcCameraViewCoordinator rtcCameraViewCoordinator) {
        ((C8PE) this.A0O.getValue()).A01 = rtcCameraViewCoordinator;
        if (rtcCameraViewCoordinator != null) {
            rtcCameraViewCoordinator.CwQ(null);
        }
    }

    @Override // p000X.InterfaceC22301AjO
    public void D0l(final C8MY c8my) {
        this.A04 = c8my;
        if (c8my == null) {
            this.A0Q.A0A(this.A06);
            C0K4 c0k4 = this.A0H.A0D;
            ((C8O2) c0k4.getValue()).A00 = null;
            ((C8O2) c0k4.getValue()).A09 = false;
            return;
        }
        C0K4 c0k42 = this.A0H.A0D;
        C8O2 c8o2 = (C8O2) c0k42.getValue();
        InterfaceC21977Ada interfaceC21977Ada = new InterfaceC21977Ada() { // from class: X.8oE
            @Override // p000X.InterfaceC21977Ada
            public void CHA(AbstractC186988qx abstractC186988qx) {
                C8RR c8rr = c8my.A00;
                ((C8RS) c8rr.A09.A00.get()).A00.post(new RunnableC185678oF(c8rr, abstractC186988qx));
            }
        };
        c8o2.A00 = interfaceC21977Ada;
        AbstractC186988qx abstractC186988qx = c8o2.A08;
        if (abstractC186988qx != null) {
            interfaceC21977Ada.CHA(abstractC186988qx);
        }
        C8O2 c8o22 = (C8O2) c0k42.getValue();
        c8o22.A09 = true;
        AbstractC186988qx abstractC186988qx2 = c8o22.A08;
        if (abstractC186988qx2 != null) {
            ((C40561pr) c8o22.A04.A00.get()).A05(abstractC186988qx2);
        }
        C8NR c8nr = this.A0Q;
        FbUserSession fbUserSession = this.A06;
        VideoSubscriptionsApi videoSubscriptionsApi = this.A0L.A00;
        if (videoSubscriptionsApi == null) {
            throw AnonymousClass001.A0P("Used before proxy is ready");
        }
        c8nr.A0B(fbUserSession, videoSubscriptionsApi);
    }

    @Override // p000X.InterfaceC22301AjO
    public void D76() {
        C8NR c8nr = this.A0Q;
        if (((Boolean) c8nr.A0A.getValue()).booleanValue()) {
            c8nr.A01.post(new AQQ(c8nr));
        } else {
            C8NR.A00(c8nr);
        }
    }

    @Override // p000X.InterfaceC22301AjO
    public void D77(Map map) {
        this.A0Q.A0C(map);
    }

    @Override // p000X.InterfaceC22301AjO
    public void DHH(String str) {
        C8NR c8nr = this.A0Q;
        if (C18P.A1Z(c8nr.A0A)) {
            c8nr.A01.post(new ASQ(c8nr, str));
        } else {
            C8NR.A03(c8nr, str);
        }
    }

    @Override // p000X.InterfaceC22301AjO
    public void DJK(Optional optional, String str) {
        C8NR c8nr = this.A0Q;
        if (C18P.A1Z(c8nr.A0A)) {
            c8nr.A01.post(new RunnableC21625ATx(c8nr, optional, str));
        } else {
            C8NR.A02(c8nr, optional, str);
        }
    }

    @Override // p000X.InterfaceC22301AjO
    public void DJP(VideoSubscriptions videoSubscriptions) {
        if (C18P.A1Z(this.A0P)) {
            return;
        }
        VideoSubscriptionsApi videoSubscriptionsApi = this.A0L.A00;
        if (videoSubscriptionsApi == null) {
            throw AnonymousClass001.A0P("Used before proxy is ready");
        }
        videoSubscriptionsApi.updateSubscriptions(videoSubscriptions);
    }

    @Override // com.facebook.rsys.callmanager.callclient.gen.CallClient
    public void dummyApi() {
    }
}
