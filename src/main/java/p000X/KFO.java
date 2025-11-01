package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;

/* loaded from: classes8.dex */
public final class KFO implements InterfaceC44530KyC {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C38956Id0 A01;
    public final /* synthetic */ P2pPaymentData A02;

    public KFO(FbUserSession fbUserSession, C38956Id0 c38956Id0, P2pPaymentData p2pPaymentData) {
        this.A01 = c38956Id0;
        this.A00 = fbUserSession;
        this.A02 = p2pPaymentData;
    }

    @Override // p000X.InterfaceC44530KyC
    public void CDv() {
        C38956Id0 c38956Id0 = this.A01;
        C6UO c6uo = c38956Id0.A05;
        MZp mZpA04 = C45074LNr.A04("custom");
        mZpA04.A01(MLA.A0a);
        mZpA04.A05("select_media_capture");
        P2pPaymentData p2pPaymentData = this.A02;
        mZpA04.A06(p2pPaymentData.A0B);
        mZpA04.A04(p2pPaymentData.A06);
        mZpA04.A00(p2pPaymentData.A00());
        mZpA04.A0B(AnonymousClass001.A1S(p2pPaymentData.A04));
        c6uo.A06(mZpA04);
        JOK jok = c38956Id0.A02;
        if (jok != null) {
            C38958Id2 c38958Id2 = jok.A00;
            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_p2p_media_composer");
            C6HV c6hv = C6HV.A0N;
            C147906v1 c147906v1 = new C147906v1();
            c147906v1.A0O = false;
            c147906v1.A0N = false;
            c147906v1.A0L = true;
            MediaPickerEnvironment mediaPickerEnvironment = new MediaPickerEnvironment(c147906v1);
            MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
            builder.A0E = c6hv;
            builder.A0a = false;
            builder.A0A = C6HZ.A02;
            builder.A02 = mediaPickerEnvironment;
            builder.A0D = C6HY.A02;
            builder.A04(AbstractC147896v0.A07(AbstractC36435HSq.A0v(c38958Id2.A05)));
            C18O.A0M().A0D(MontageComposerActivity.A1A(c38958Id2.A00, builder.A00(), navigationTriggerA03), c38958Id2.A01, 7377);
        }
    }

    @Override // p000X.InterfaceC44530KyC
    public void CEZ() {
        C38956Id0 c38956Id0 = this.A01;
        C6UO c6uo = c38956Id0.A05;
        MZp mZpA04 = C45074LNr.A04("field_change");
        mZpA04.A01(MLA.A0a);
        mZpA04.A02(ML3.MEMO);
        mZpA04.A06(c38956Id0.A01.A0B);
        mZpA04.A04(c38956Id0.A01.A06);
        mZpA04.A00(c38956Id0.A01.A00());
        mZpA04.A0B(AnonymousClass001.A1S(c38956Id0.A01.A04));
        c6uo.A06(mZpA04);
    }

    @Override // p000X.InterfaceC44530KyC
    public void CZV() {
        C18960nH.A03(C38956Id0.class, "Attempting to open theme picker but required variable is null");
    }
}
