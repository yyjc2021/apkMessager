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
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.8L9 */
/* loaded from: classes5.dex */
public final class C8L9 implements InterfaceC22301AjO {
    public C8MY A00;
    public final C8JQ A01;
    public final String A02;
    public final C0NH A03;

    public C8L9(C0NH c0nh, String str, boolean z) {
        C24750yX.A0G(c0nh, 3);
        this.A02 = str;
        this.A01 = new C8JQ(z);
        this.A03 = c0nh;
    }

    @Override // p000X.InterfaceC22301AjO
    public void A3f(boolean z, boolean z2) {
        throw AnonymousClass001.A0q("Cannot perform in pre-call object");
    }

    @Override // p000X.InterfaceC22301AjO
    public void A3i(ArrayList arrayList) {
    }

    @Override // p000X.InterfaceC22301AjO
    public void A3j(ArrayList arrayList) {
    }

    @Override // p000X.InterfaceC22301AjO
    public void A7G(ArrayList arrayList) {
        throw AnonymousClass001.A0q("Cannot perform in pre-call object");
    }

    @Override // p000X.InterfaceC22301AjO
    public void A93(InterfaceC22301AjO interfaceC22301AjO) {
        C24750yX.A0G(interfaceC22301AjO, 0);
        C8JQ c8jq = this.A01;
        C8JR c8jr = c8jq.A03;
        if (c8jr.A01) {
            c8jr.A01 = false;
            interfaceC22301AjO.AQY(AnonymousClass001.A1U(c8jr.A00));
        }
        C8JR c8jr2 = c8jq.A04;
        if (c8jr2.A01) {
            c8jr2.A01 = false;
            interfaceC22301AjO.AQQ(AnonymousClass001.A1U(c8jr2.A00));
        }
        if (c8jq.A02) {
            int i = c8jq.A00;
            String str = c8jq.A01;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            interfaceC22301AjO.ARD(i, str);
            CallApi callApiAdE = interfaceC22301AjO.AdE();
            if (callApiAdE != null) {
                callApiAdE.removeWhenEnded();
            }
        }
    }

    @Override // p000X.InterfaceC22301AjO
    public void A9N(Integer num, ArrayList arrayList) {
        throw AnonymousClass001.A0q("Cannot perform in pre-call object");
    }

    @Override // p000X.InterfaceC22301AjO
    public void AQQ(boolean z) {
        C8JR c8jr = this.A01.A04;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (Objects.equal(boolValueOf, c8jr.A00)) {
            return;
        }
        c8jr.A00 = boolValueOf;
        c8jr.A01 = true;
    }

    @Override // p000X.InterfaceC22301AjO
    public void AQY(boolean z) {
        C8JR c8jr = this.A01.A03;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (Objects.equal(boolValueOf, c8jr.A00)) {
            return;
        }
        c8jr.A00 = boolValueOf;
        c8jr.A01 = true;
    }

    @Override // p000X.InterfaceC22301AjO
    public void ARD(int i, String str) {
        C24750yX.A0G(str, 1);
        C8JQ c8jq = this.A01;
        c8jq.A02 = true;
        c8jq.A00 = i;
        c8jq.A01 = str;
        AbstractC79973nY.A02(this.A02).A00.invoke(new C4M8(new C8BR(i, str)));
    }

    @Override // p000X.InterfaceC22301AjO
    public void AUm() {
        this.A03.DBR("OrcaRsysPreCall", "Unsupported operation:finishSetup in pre call ");
    }

    @Override // p000X.InterfaceC22301AjO
    public C9U0 AZ4() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public AppstateApi AZZ() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public AudioApi AZt() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public AudioDeviceApi AZz() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public CallApi AdE() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public CallContext AdF() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public CowatchPlayerApi Agv() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public Integer Aha() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public GridApi Aqb() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public C8MY AwN() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC22301AjO
    public String Awk() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22301AjO
    public MediaStatsApi Ayh() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public MosaicGridApi B18() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC22301AjO
    public RaiseHandsApi B8Q() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public ScreenShareApi BCA() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public TslogApi BLF() {
        return null;
    }

    @Override // p000X.InterfaceC22301AjO
    public VideoEffectCommunicationApi BNE() {
        return null;
    }

    @Override // p000X.InterfaceC21936Acv
    public void BQ5(RSVideoFrame rSVideoFrame) {
    }

    @Override // p000X.InterfaceC22301AjO
    public boolean BYD() {
        return false;
    }

    @Override // p000X.InterfaceC22301AjO
    public void CpN(ArrayList arrayList) {
        throw AnonymousClass001.A0q("Cannot perform in pre-call object");
    }

    @Override // p000X.InterfaceC22301AjO
    public void Cuu(FbWebrtcDataMessage fbWebrtcDataMessage) {
    }

    @Override // p000X.InterfaceC22301AjO
    public void Cuw(FbWebrtcDataMessage fbWebrtcDataMessage) {
    }

    @Override // p000X.InterfaceC22301AjO
    public void Cx2(RtcCameraViewCoordinator rtcCameraViewCoordinator) {
    }

    @Override // p000X.InterfaceC22301AjO
    public void D0l(C8MY c8my) {
        this.A00 = c8my;
    }

    @Override // p000X.InterfaceC22301AjO
    public void D76() {
        throw AnonymousClass001.A0q("Cannot perform in pre-call object");
    }

    @Override // p000X.InterfaceC22301AjO
    public void D77(Map map) {
        this.A03.DBR("OrcaRsysPreCall", "Unsupported operation:setupInitialStateSyncMessages in pre call ");
    }

    @Override // p000X.InterfaceC22301AjO
    public void DHH(String str) {
    }

    @Override // p000X.InterfaceC22301AjO
    public void DJK(Optional optional, String str) {
    }

    @Override // p000X.InterfaceC22301AjO
    public void DJP(VideoSubscriptions videoSubscriptions) {
        this.A03.DBI("OrcaRsysPreCall", AbstractC10760Rg.A0Z("updateSubscriptions called on pre-call object with localCallId: ", this.A02));
    }
}
