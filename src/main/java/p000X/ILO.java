package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.text.FDSText;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ILO extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        long jA0G;
        double d;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        boolean z = this.A02;
        if (!z) {
            IOF iof = new IOF();
            iof.A00 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(iof);
        }
        C29Y c29y = C29X.A02;
        if (z) {
            jA0G = AbstractC165627oS.A0G();
            d = 14.0d;
        } else {
            jA0G = AbstractC22358AkJ.A08();
            d = 18.0d;
        }
        C29X c29xA0T = AbstractC165637oT.A0T(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA0G), 0, Double.doubleToRawLongBits(d)), C0RG.A08, "privacy_policy_component");
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        SY2 sy2 = SY2.A0f;
        EnumC40081Izv enumC40081Izv = EnumC40081Izv.FILLED;
        EnumC40079Izt enumC40079Izt = EnumC40079Izt.SIZE_16;
        EnumC41571rt enumC41571rt = EnumC41571rt.A01;
        I1H i1h = HTO.A00;
        c2h4A0V2.A00(new IRE(sy2, enumC40079Izt, enumC40081Izv, enumC41571rt, (HTO) ((HTO) i1h.A0R("android.widget.ImageView")).A0Y(true).A0L(AbstractC480029j.A08(c2h4A0V2, R.string._name_removed__res_0x7f1400c2))));
        String strA08 = AbstractC480029j.A08(c2h4A0V2, R.string._name_removed__res_0x7f1400c1);
        AbstractC22359AkK.A1J(new FDSText(EnumC41571rt.A0B, ((HTO) i1h.A0J(null, C61682qx.A00(null, C0RG.A1G, 0, AbstractC22352AkD.A0f(AbstractC165627oS.A0G()).A00))).A0W(new C43769Kkr(this, 7)), !z ? EnumC39850Ivv.A09 : EnumC39850Ivv.A0J, null, null, strA08), c41681s6, c2h4A0V2, c2h4A0V, c29xA0T);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
