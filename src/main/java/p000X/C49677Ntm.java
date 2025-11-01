package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.orca.R;

/* renamed from: X.Ntm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49677Ntm implements InterfaceC50511OWd {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C34820Gfu A01;
    public final /* synthetic */ C46317Lwd A02;
    public final /* synthetic */ C46314Lwa A03;
    public final /* synthetic */ String A04;

    public C49677Ntm(View view, C34820Gfu c34820Gfu, C46317Lwd c46317Lwd, C46314Lwa c46314Lwa, String str) {
        this.A01 = c34820Gfu;
        this.A04 = str;
        this.A02 = c46317Lwd;
        this.A00 = view;
        this.A03 = c46314Lwa;
    }

    @Override // p000X.InterfaceC50511OWd
    public void CPy(LlZ llZ, Integer num) {
        this.A01.DDQ();
        if (num == C0RG.A01) {
            C48658NEx.A00().A01(MG2.FINAL_NOTICE_STEP);
            return;
        }
        if (llZ == null || num != C0RG.A00) {
            this.A03.A1X();
            return;
        }
        int intValue = llZ.getIntValue(2009177097);
        boolean zA0c = AbstractC18140lj.A0c(this.A04, ((NFz) this.A02).A00.A0C, true);
        Resources resources = this.A00.getResources();
        int i = R.plurals._name_removed__res_0x7f120050;
        if (zA0c) {
            i = R.plurals._name_removed__res_0x7f120051;
        }
        String strA0r = AbstractC22360AkL.A0r(resources, intValue, i);
        C24750yX.A0F(strA0r);
        this.A03.A1Y(strA0r);
    }

    @Override // p000X.InterfaceC50511OWd
    public void CPz(LlZ llZ) {
        this.A01.DDQ();
        C48658NEx.A00().A01(MG2.FINAL_NOTICE_STEP);
    }
}
