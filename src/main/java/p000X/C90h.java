package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.appstate.gen.AppstateApi;
import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.camera.gen.CameraApi;
import com.facebook.rsys.clienttransportmonitor.gen.ClientTransportMonitorProxy;
import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;
import com.facebook.rsys.crypto.gen.CryptoApi;
import com.facebook.rsys.grid.gen.GridApi;
import com.facebook.rsys.mediastats.gen.MediaStatsApi;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridApi;
import com.facebook.rsys.raisehands.gen.RaiseHandsApi;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.rsys.screenshare.gen.ScreenShareApi;
import com.facebook.rsys.state.gen.State;
import com.facebook.rsys.tslog.gen.TslogApi;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptions;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptionsApi;
import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.90h, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C90h implements InterfaceC186928qq, InterfaceC22301AjO, C4AN {
    public C8MY A00;
    public C51176Olb A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC186928qq A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final Context A08;
    public final C8NR A09;
    public final C97p A0A;
    public final C8O2 A0B;
    public final ClientTransportMonitorProxy A0C;
    public final Map A0D;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.97p, X.Ag6] */
    public C90h(Context context, final Handler handler, FbUserSession fbUserSession, C8O2 c8o2, ClientTransportMonitorProxy clientTransportMonitorProxy, InterfaceC186928qq interfaceC186928qq) {
        C51176Olb c51176Olb;
        C51176Olb c51176Olb2;
        C18P.A1J(context, c8o2);
        AbstractC93754aD.A1M(handler, fbUserSession);
        this.A08 = context;
        this.A05 = interfaceC186928qq;
        this.A0B = c8o2;
        this.A02 = fbUserSession;
        C271918d.A00(67482).get();
        this.A09 = new C8NR(context, handler, fbUserSession, this);
        this.A07 = C187098rB.A01(this, 38);
        this.A06 = C187098rB.A00(C0RG.A01, this, 37);
        C271818c c271818cA00 = C271818c.A00(68241);
        this.A01 = ((C95764e4) c271818cA00.get()).A00();
        c271818cA00.get();
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        if (AbstractC95784e6.A00(contextA0H) && (c51176Olb = this.A01) != null && c51176Olb.A08() && (c51176Olb2 = this.A01) != null) {
            VideoRenderSurface videoRenderSurface = (VideoRenderSurface) this.A07.getValue();
            C1918792e c1918792e = c51176Olb2.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918792e.A04;
            c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "onVideoRenderSurfaceAvailable");
            try {
                if (C1918792e.A00(c1918792e)) {
                    AbstractC165617oR.A1Q(c1ye, "onVideoRenderSurfaceAvailable", atomicIntegerA15);
                    try {
                        try {
                            HeraMessengerPluginImplementation heraMessengerPluginImplementation = c1918792e.A05;
                            C24750yX.A0G(videoRenderSurface, 0);
                            heraMessengerPluginImplementation.A02 = videoRenderSurface;
                            C18P.A18(c1ye);
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
        this.A0D = AnonymousClass001.A0w();
        C273418w c273418wA00 = C273518x.A00(32776);
        this.A03 = c273418wA00;
        this.A04 = C273518x.A00(66450);
        ?? r1 = new Ag6() { // from class: X.97p
            public Integer A00;

            @Override // p000X.Ag6
            public /* synthetic */ void Bsb(InterfaceC186928qq interfaceC186928qq2) {
            }

            @Override // p000X.Ag6
            public void CFe(InterfaceC186928qq interfaceC186928qq2, AbstractC186988qx abstractC186988qx) {
                C24750yX.A0I(interfaceC186928qq2, abstractC186988qx);
                int i = AbstractC186988qx.A02(abstractC186988qx).callState;
                Integer num = this.A00;
                if (num == null || i != num.intValue()) {
                    if (i == 4 || i == 0) {
                        AbstractC203139kG.A00(handler, new C22472AmC(20, this, this, interfaceC186928qq2));
                        this.A00 = Integer.valueOf(i);
                    }
                }
            }
        };
        this.A0A = r1;
        ((C4N0) C273418w.A0D(c273418wA00)).A03(this);
        interfaceC186928qq.A6P(r1);
        this.A0C = clientTransportMonitorProxy;
    }

    @Override // p000X.InterfaceC22301AjO
    public void A3f(boolean z, boolean z2) {
        this.A05.AZD().accept(z, z, z2);
    }

    @Override // p000X.InterfaceC22301AjO
    public void A3i(ArrayList arrayList) {
        InterfaceC186928qq interfaceC186928qq = this.A05;
        InterfaceC881448s interfaceC881448s = CryptoApi.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        ((CryptoApi) interfaceC186928qq.Crh(interfaceC881448s)).ackNewDeviceNotifications(arrayList);
    }

    @Override // p000X.InterfaceC22301AjO
    public void A3j(ArrayList arrayList) {
        InterfaceC186928qq interfaceC186928qq = this.A05;
        InterfaceC881448s interfaceC881448s = CryptoApi.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        ((CryptoApi) interfaceC186928qq.Crh(interfaceC881448s)).ackUiDisplayedParticipantIds(arrayList);
    }

    @Override // p000X.InterfaceC186928qq
    public void A6P(Ag6 ag6) {
        this.A05.A6P(ag6);
    }

    @Override // p000X.InterfaceC22301AjO
    public void A7G(ArrayList arrayList) {
        this.A05.AZD().addUsers(arrayList, null);
    }

    @Override // p000X.InterfaceC22301AjO
    public void A93(InterfaceC22301AjO interfaceC22301AjO) {
        throw AnonymousClass001.A0q("Cannot apply actual call to another call.");
    }

    @Override // p000X.InterfaceC22301AjO
    public void A9N(Integer num, ArrayList arrayList) {
        C24750yX.A0G(num, 1);
        this.A05.AZD().respondToApprovalRequests(arrayList, num.intValue());
    }

    @Override // p000X.InterfaceC22301AjO
    public void AQQ(boolean z) {
        InterfaceC186928qq interfaceC186928qq = this.A05;
        InterfaceC881448s interfaceC881448s = CameraApi.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        ((CameraApi) interfaceC186928qq.Crh(interfaceC881448s)).enableCamera(z);
        C174278Bu.A00(this.A04).markerPoint(887568194, "camera_api_enable_camera");
    }

    @Override // p000X.InterfaceC22301AjO
    public void AQY(boolean z) {
        AbstractC165637oT.A1L(AZt(), 1, z);
        QuickPerformanceLogger quickPerformanceLoggerA00 = C174278Bu.A00(this.A04);
        quickPerformanceLoggerA00.markerPoint(887558797, "audio_api_enable_audio");
        quickPerformanceLoggerA00.markerEnd(887558797, (short) 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    @Override // p000X.InterfaceC22301AjO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ARD(int i, String str) {
        boolean z;
        C24750yX.A0G(str, 1);
        CallApi callApiAZD = this.A05.AZD();
        if (i != 4) {
            z = i != 20;
        }
        callApiAZD.end(i, str, z);
        C174278Bu.A00(this.A04).markerPoint(887560851, "call_api_end_call");
    }

    @Override // p000X.InterfaceC22301AjO
    public void AUm() {
        this.A09.A09();
        this.A05.AZD().finishSetup();
    }

    @Override // p000X.InterfaceC22301AjO
    public C9U0 AZ4() {
        C9U2 c9u2Aa7 = this.A05.Aa7();
        if (c9u2Aa7 instanceof C9U0) {
            return (C9U0) c9u2Aa7;
        }
        return null;
    }

    @Override // p000X.InterfaceC186928qq
    public CallApi AZD() {
        return this.A05.AZD();
    }

    @Override // p000X.InterfaceC186928qq
    public Object AZE(InterfaceC881448s interfaceC881448s) {
        return this.A05.AZE(interfaceC881448s);
    }

    @Override // p000X.InterfaceC186928qq
    public AbstractC186988qx AZP() {
        return this.A05.AZP();
    }

    @Override // p000X.InterfaceC22301AjO
    public AppstateApi AZZ() {
        return (AppstateApi) InterfaceC186928qq.A00(AppstateApi.CONVERTER, this.A05);
    }

    @Override // p000X.InterfaceC22301AjO
    public AudioApi AZt() {
        InterfaceC186928qq interfaceC186928qq = this.A05;
        InterfaceC881448s interfaceC881448s = AudioApi.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        Object objCrh = interfaceC186928qq.Crh(interfaceC881448s);
        C24750yX.A0C(objCrh);
        return (AudioApi) objCrh;
    }

    @Override // p000X.InterfaceC22301AjO
    public AudioDeviceApi AZz() {
        return (AudioDeviceApi) InterfaceC186928qq.A00(AudioDeviceApi.CONVERTER, this.A05);
    }

    @Override // p000X.InterfaceC186928qq
    public C9U2 Aa7() {
        return this.A05.Aa7();
    }

    @Override // p000X.InterfaceC22301AjO
    public CallApi AdE() {
        return this.A05.AZD();
    }

    @Override // p000X.InterfaceC186928qq
    public CallContext AdF() {
        return this.A05.AdF();
    }

    @Override // p000X.InterfaceC186928qq
    public C9U6 Ade() {
        return this.A05.Ade();
    }

    @Override // p000X.InterfaceC22301AjO
    public CowatchPlayerApi Agv() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public Integer Aha() {
        State stateA00;
        AbstractC186988qx abstractC186988qx = AbstractC165607oQ.A0u(this.A0B.A05).A00;
        if (abstractC186988qx == null || (stateA00 = C8QV.A00(abstractC186988qx)) == null) {
            return null;
        }
        return Integer.valueOf(stateA00.callState);
    }

    @Override // p000X.InterfaceC22301AjO
    public GridApi Aqb() {
        return (GridApi) InterfaceC186928qq.A00(GridApi.CONVERTER, this.A05);
    }

    @Override // p000X.InterfaceC22301AjO
    public C8MY AwN() {
        return this.A00;
    }

    @Override // p000X.InterfaceC186928qq
    public String Awk() {
        return this.A05.Awk();
    }

    @Override // p000X.InterfaceC22301AjO
    public MediaStatsApi Ayh() {
        return (MediaStatsApi) InterfaceC186928qq.A00(MediaStatsApi.CONVERTER, this.A05);
    }

    @Override // p000X.InterfaceC22301AjO
    public MosaicGridApi B18() {
        return (MosaicGridApi) InterfaceC186928qq.A00(MosaicGridApi.CONVERTER, this.A05);
    }

    @Override // p000X.InterfaceC22301AjO
    public RaiseHandsApi B8Q() {
        return (RaiseHandsApi) InterfaceC186928qq.A00(RaiseHandsApi.CONVERTER, this.A05);
    }

    @Override // p000X.InterfaceC22301AjO
    public ScreenShareApi BCA() {
        return (ScreenShareApi) InterfaceC186928qq.A00(ScreenShareApi.CONVERTER, this.A05);
    }

    @Override // p000X.InterfaceC22301AjO
    public TslogApi BLF() {
        return (TslogApi) InterfaceC186928qq.A00(TslogApi.CONVERTER, this.A05);
    }

    @Override // p000X.InterfaceC22301AjO
    public VideoEffectCommunicationApi BNE() {
        return (VideoEffectCommunicationApi) InterfaceC186928qq.A00(VideoEffectCommunicationApi.CONVERTER, this.A05);
    }

    @Override // p000X.InterfaceC21936Acv
    public void BQ5(RSVideoFrame rSVideoFrame) {
        C8NR c8nr = this.A09;
        InterfaceC186928qq interfaceC186928qq = this.A05;
        InterfaceC881448s interfaceC881448s = CameraApi.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        Object objCrh = interfaceC186928qq.Crh(interfaceC881448s);
        C24750yX.A0C(objCrh);
        CameraApi cameraApi = (CameraApi) objCrh;
        C24750yX.A0G(cameraApi, 1);
        c8nr.A00 = C273418w.A00(c8nr.A03);
        C273418w.A0E(c8nr.A05).execute(new ASO(cameraApi, rSVideoFrame));
    }

    @Override // p000X.InterfaceC186928qq
    public boolean BYC() {
        return this.A05.BYC();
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
        return this.A09.A08(this.A0B);
    }

    @Override // p000X.InterfaceC186928qq
    public void Cox(Ag6 ag6) {
        C24750yX.A0G(ag6, 0);
        this.A05.Cox(ag6);
    }

    @Override // p000X.InterfaceC22301AjO
    public void CpN(ArrayList arrayList) {
        this.A05.AZD().removeUsers(arrayList);
    }

    @Override // p000X.InterfaceC186928qq
    public Object Crh(InterfaceC881448s interfaceC881448s) {
        return this.A05.Crh(interfaceC881448s);
    }

    @Override // p000X.InterfaceC22301AjO
    public void Cuu(FbWebrtcDataMessage fbWebrtcDataMessage) {
        C8NR c8nr = this.A09;
        c8nr.A0A.getValue();
        C8NR.A01(c8nr, fbWebrtcDataMessage, false);
    }

    @Override // p000X.InterfaceC22301AjO
    public void Cuw(FbWebrtcDataMessage fbWebrtcDataMessage) {
        C8NR c8nr = this.A09;
        if (C18P.A1Z(c8nr.A0A)) {
            c8nr.A01.post(new ASP(c8nr, fbWebrtcDataMessage));
        } else {
            C8NR.A01(c8nr, fbWebrtcDataMessage, true);
        }
    }

    @Override // p000X.InterfaceC22301AjO
    public void Cx2(RtcCameraViewCoordinator rtcCameraViewCoordinator) {
        C9U6 c9u6Ade = this.A05.Ade();
        C24750yX.A0K(c9u6Ade, "null cannot be cast to non-null type com.facebook.expression.camera.legacycameraproxy.LegacyCameraProxy");
        ((C8PE) c9u6Ade).A01 = rtcCameraViewCoordinator;
        if (rtcCameraViewCoordinator != null) {
            rtcCameraViewCoordinator.CwQ(null);
        }
    }

    @Override // p000X.InterfaceC22301AjO
    public void D0l(C8MY c8my) {
        this.A00 = c8my;
        if (c8my == null) {
            this.A09.A0A(this.A02);
            C8O2 c8o2 = this.A0B;
            c8o2.A00 = null;
            c8o2.A09 = false;
            return;
        }
        C8O2 c8o22 = this.A0B;
        InterfaceC21977Ada interfaceC21977Ada = new InterfaceC21977Ada() { // from class: X.8p3
            @Override // p000X.InterfaceC21977Ada
            public void CHA(AbstractC186988qx abstractC186988qx) {
                C8MY c8my2 = this.A00.A00;
                if (c8my2 != null) {
                    C8RR c8rr = c8my2.A00;
                    ((C8RS) c8rr.A09.A00.get()).A00.post(new RunnableC185678oF(c8rr, abstractC186988qx));
                }
            }
        };
        c8o22.A00 = interfaceC21977Ada;
        AbstractC186988qx abstractC186988qx = c8o22.A08;
        if (abstractC186988qx != null) {
            interfaceC21977Ada.CHA(abstractC186988qx);
        }
        c8o22.A09 = true;
        AbstractC186988qx abstractC186988qx2 = c8o22.A08;
        if (abstractC186988qx2 != null) {
            AbstractC165617oR.A0M(c8o22.A04).A05(abstractC186988qx2);
        }
        C8NR c8nr = this.A09;
        FbUserSession fbUserSession = this.A02;
        InterfaceC881448s interfaceC881448s = VideoSubscriptionsApi.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        c8nr.A0B(fbUserSession, (VideoSubscriptionsApi) this.A05.AZE(interfaceC881448s));
    }

    @Override // p000X.InterfaceC22301AjO
    public void D76() {
        C8NR c8nr = this.A09;
        if (C18P.A1Z(c8nr.A0A)) {
            c8nr.A01.post(new AQQ(c8nr));
        } else {
            C8NR.A00(c8nr);
        }
    }

    @Override // p000X.InterfaceC22301AjO
    public void D77(Map map) {
        this.A09.A0C(map);
    }

    @Override // p000X.InterfaceC22301AjO
    public void DHH(String str) {
        C8NR c8nr = this.A09;
        if (C18P.A1Z(c8nr.A0A)) {
            c8nr.A01.post(new ASQ(c8nr, str));
        } else {
            C8NR.A03(c8nr, str);
        }
    }

    @Override // p000X.InterfaceC22301AjO
    public void DJK(Optional optional, String str) {
        C8NR c8nr = this.A09;
        if (C18P.A1Z(c8nr.A0A)) {
            c8nr.A01.post(new RunnableC21625ATx(c8nr, optional, str));
        } else {
            C8NR.A02(c8nr, optional, str);
        }
    }

    @Override // p000X.InterfaceC22301AjO
    public void DJP(VideoSubscriptions videoSubscriptions) {
        if (C18P.A1Z(this.A06)) {
            return;
        }
        InterfaceC186928qq interfaceC186928qq = this.A05;
        InterfaceC881448s interfaceC881448s = VideoSubscriptionsApi.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        ((VideoSubscriptionsApi) interfaceC186928qq.Crh(interfaceC881448s)).updateSubscriptions(videoSubscriptions);
    }
}
