package p000X;

import com.facebook.rsys.appstate.gen.AppstateApi;
import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;
import com.facebook.rsys.grid.gen.GridApi;
import com.facebook.rsys.mediastats.gen.MediaStatsApi;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridApi;
import com.facebook.rsys.raisehands.gen.RaiseHandsApi;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.rsys.screenshare.gen.ScreenShareApi;
import com.facebook.rsys.tslog.gen.TslogApi;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptions;
import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.google.common.base.Optional;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.8MU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8MU implements InterfaceC22301AjO {
    public C8MY A00;
    public RtcCameraViewCoordinator A01;
    public volatile InterfaceC22301AjO A02;

    @Override // p000X.InterfaceC22301AjO
    public void A3f(boolean z, boolean z2) {
        this.A02.A3f(z, z2);
    }

    @Override // p000X.InterfaceC22301AjO
    public void A3i(ArrayList arrayList) {
        this.A02.A3i(arrayList);
    }

    @Override // p000X.InterfaceC22301AjO
    public void A3j(ArrayList arrayList) {
        this.A02.A3j(arrayList);
    }

    @Override // p000X.InterfaceC22301AjO
    public void A7G(ArrayList arrayList) {
        this.A02.A7G(arrayList);
    }

    @Override // p000X.InterfaceC22301AjO
    public void A93(InterfaceC22301AjO interfaceC22301AjO) {
        C24750yX.A0G(interfaceC22301AjO, 0);
        this.A02.A93(interfaceC22301AjO);
    }

    @Override // p000X.InterfaceC22301AjO
    public void A9N(Integer num, ArrayList arrayList) {
        C24750yX.A0G(num, 1);
        this.A02.A9N(num, arrayList);
    }

    @Override // p000X.InterfaceC22301AjO
    public void AQQ(boolean z) {
        this.A02.AQQ(z);
    }

    @Override // p000X.InterfaceC22301AjO
    public void AQY(boolean z) {
        this.A02.AQY(z);
    }

    @Override // p000X.InterfaceC22301AjO
    @NeverInline
    public void ARD(int i, String str) {
        C24750yX.A0G(str, 1);
        this.A02.ARD(i, str);
    }

    @Override // p000X.InterfaceC22301AjO
    public void AUm() {
        this.A02.AUm();
    }

    @Override // p000X.InterfaceC22301AjO
    public C9U0 AZ4() {
        return this.A02.AZ4();
    }

    @Override // p000X.InterfaceC22301AjO
    public AppstateApi AZZ() {
        return this.A02.AZZ();
    }

    @Override // p000X.InterfaceC22301AjO
    public AudioApi AZt() {
        return this.A02.AZt();
    }

    @Override // p000X.InterfaceC22301AjO
    public AudioDeviceApi AZz() {
        return this.A02.AZz();
    }

    @Override // p000X.InterfaceC22301AjO
    public CallApi AdE() {
        return this.A02.AdE();
    }

    @Override // p000X.InterfaceC22301AjO
    public CallContext AdF() {
        return this.A02.AdF();
    }

    @Override // p000X.InterfaceC22301AjO
    public CowatchPlayerApi Agv() {
        return this.A02.Agv();
    }

    @Override // p000X.InterfaceC22301AjO
    public Integer Aha() {
        return this.A02.Aha();
    }

    @Override // p000X.InterfaceC22301AjO
    public GridApi Aqb() {
        return this.A02.Aqb();
    }

    @Override // p000X.InterfaceC22301AjO
    public C8MY AwN() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22301AjO
    public String Awk() {
        return this.A02.Awk();
    }

    @Override // p000X.InterfaceC22301AjO
    public MediaStatsApi Ayh() {
        return this.A02.Ayh();
    }

    @Override // p000X.InterfaceC22301AjO
    public MosaicGridApi B18() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC22301AjO
    public RaiseHandsApi B8Q() {
        return this.A02.B8Q();
    }

    @Override // p000X.InterfaceC22301AjO
    public ScreenShareApi BCA() {
        return this.A02.BCA();
    }

    @Override // p000X.InterfaceC22301AjO
    public TslogApi BLF() {
        return this.A02.BLF();
    }

    @Override // p000X.InterfaceC22301AjO
    public VideoEffectCommunicationApi BNE() {
        return this.A02.BNE();
    }

    @Override // p000X.InterfaceC21936Acv
    public void BQ5(RSVideoFrame rSVideoFrame) {
        this.A02.BQ5(rSVideoFrame);
    }

    @Override // p000X.InterfaceC22301AjO
    public boolean BYD() {
        return this.A02.BYD();
    }

    @Override // p000X.InterfaceC22301AjO
    public void CpN(ArrayList arrayList) {
        this.A02.CpN(arrayList);
    }

    @Override // p000X.InterfaceC22301AjO
    public void Cuu(FbWebrtcDataMessage fbWebrtcDataMessage) {
        this.A02.Cuu(fbWebrtcDataMessage);
    }

    @Override // p000X.InterfaceC22301AjO
    public void Cuw(FbWebrtcDataMessage fbWebrtcDataMessage) {
        this.A02.Cuw(fbWebrtcDataMessage);
    }

    @Override // p000X.InterfaceC22301AjO
    public void Cx2(RtcCameraViewCoordinator rtcCameraViewCoordinator) {
        this.A01 = rtcCameraViewCoordinator;
        this.A02.Cx2(rtcCameraViewCoordinator);
    }

    @Override // p000X.InterfaceC22301AjO
    public void D0l(C8MY c8my) {
        this.A00 = c8my;
        this.A02.D0l(this.A00);
    }

    @Override // p000X.InterfaceC22301AjO
    public void D76() {
        this.A02.D76();
    }

    @Override // p000X.InterfaceC22301AjO
    public void D77(Map map) {
        this.A02.D77(map);
    }

    @Override // p000X.InterfaceC22301AjO
    public void DHH(String str) {
        this.A02.DHH(str);
    }

    @Override // p000X.InterfaceC22301AjO
    public void DJK(Optional optional, String str) {
        this.A02.DJK(optional, str);
    }

    @Override // p000X.InterfaceC22301AjO
    public void DJP(VideoSubscriptions videoSubscriptions) {
        this.A02.DJP(videoSubscriptions);
    }
}
