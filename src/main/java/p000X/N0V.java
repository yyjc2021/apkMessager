package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.orca.R;

/* loaded from: classes9.dex */
public final class N0V {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C34820Gfu A01;
    public final /* synthetic */ C46317Lwd A02;
    public final /* synthetic */ C46314Lwa A03;
    public final /* synthetic */ String A04;

    public N0V(View view, C34820Gfu c34820Gfu, C46317Lwd c46317Lwd, C46314Lwa c46314Lwa, String str) {
        this.A01 = c34820Gfu;
        this.A04 = str;
        this.A02 = c46317Lwd;
        this.A00 = view;
        this.A03 = c46314Lwa;
    }

    public void A00(C45650Lhk c45650Lhk, Integer num) {
        this.A01.DDQ();
        if (num == C0RG.A01) {
            C48658NEx.A00().A01(MG2.FINAL_NOTICE_STEP);
            return;
        }
        if (c45650Lhk == null || num != C0RG.A00) {
            this.A03.A1X();
            return;
        }
        int intValue = AbstractC165607oQ.A0H(c45650Lhk, C45652Lhm.class, -205779324, -971286613).getIntValue(-876405488);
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
}
