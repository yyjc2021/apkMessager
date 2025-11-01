package p000X;

import android.os.Bundle;
import android.view.View;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.IsW */
/* loaded from: classes8.dex */
public final class C39642IsW extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "MetaAIAppInstallFragment";
    public C40181J3v A00;
    public final C273418w A01 = C273318u.A00(66216);
    public final EAN A02 = new DU0(this, 3);
    public final C0K4 A03;

    public C39642IsW() {
        C43760Kki c43760KkiA01 = C43760Kki.A01(this, 30);
        C0K4 c0k4A00 = C43760Kki.A00(C0RG.A0C, C43760Kki.A01(this, 32), 33);
        this.A03 = AbstractC22352AkD.A0C(C43760Kki.A01(c0k4A00, 34), c43760KkiA01, C43754Kkc.A00(null, c0k4A00, 6), AbstractC93734aB.A1G(C23105AxC.class));
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(-870307158);
        super.onCreate(bundle);
        AnonymousClass473 anonymousClass473 = ((C42770KKr) A07()).A00.A00;
        J92 j92 = ((C42770KKr) A07()).A00.A01;
        C24750yX.A0G(anonymousClass473, 0);
        InterfaceC12540aG interfaceC12540aG = JJP.A00;
        C24750yX.A0C(interfaceC12540aG);
        C24750yX.A0G(j92, 2);
        C40181J3v c40181J3v = new C40181J3v();
        c40181J3v.A01 = j92;
        c40181J3v.A00 = interfaceC12540aG;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c40181J3v;
        C0DX.A08(165451924, iA02);
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(883553);
        InterfaceC44496Kxd interfaceC44496Kxd = ((C42770KKr) A07()).A00.A02;
        if (interfaceC44496Kxd != null) {
            interfaceC44496Kxd.C07("Meta Ai App Install Fragment");
        }
        super.onDestroy();
        C0DX.A08(871345325, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        ((C23105AxC) this.A03.getValue()).A03.observe(this, new HUD(C43986Kod.A00(this, 26), 34));
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39607Irx.class);
        InterfaceC44496Kxd interfaceC44496Kxd = ((C42770KKr) A07()).A00.A02;
        if (interfaceC44496Kxd != null) {
            interfaceC44496Kxd.CeE("Meta Ai App Install Fragment");
        }
    }
}
