package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Beg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24369Beg extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public String A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C94074al c94074alA05 = C94064ak.A05(AbstractC22352AkD.A0N(c479229a));
        c94074alA05.A2Y(this.A01);
        long jA05 = AbstractC165617oR.A05();
        int iA02 = AbstractC165617oR.A02(c479229a, jA05);
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A00 = iA02;
        c94074alA05.A2R(48.0f);
        AbstractC22355AkG.A1R(c94074alA05, EnumC45451zD.A03);
        c94074alA05.A2b(this.A03);
        AbstractC22356AkH.A1G(c94074alA05, C2IH.A06);
        c94074alA05.A2d(false);
        c94074alA05.A2M(true);
        c94064ak.A0H = EnumC94054aj.A02;
        c94064ak.A0E = this.A00;
        c94074alA05.A2X(AbstractC50172Iv.A03(AbstractC22358AkJ.A01(c479229a, jA05), 0, this.A02.AbE()));
        c94074alA05.A2Q();
        MigColorScheme migColorScheme = this.A02;
        c94064ak.A07 = migColorScheme.BCP();
        c94074alA05.A2W(migColorScheme.BOd());
        return c94074alA05.A2N();
    }
}
