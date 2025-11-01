package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BkK */
/* loaded from: classes6.dex */
public final class C24719BkK extends C1H4 {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA07 = AbstractC22359AkK.A07();
        long jA05 = C18O.A05(EnumC45451zD.A04);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, zA1b ? 1 : 0, jA07);
        Integer num = C0RG.A0H;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, zA1b ? 1 : 0, jA05);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A03;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132021261);
        C9YR c9yr = C9YR.A03;
        c2h4A0V.A00(new C9NO(C29971E3m.A00(c2h4A0V, this, 10), AbstractC22362AkN.A0c(C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1), EnumC45451zD.A07, num, zA1b ? 1 : 0), c9yr, migColorScheme, strA08, true));
        if (this.A06 && this.A07) {
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132021264);
            c2h4A0V.A00(new C25040BpV(C29971E3m.A00(c2h4A0V, this, 11), null, EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132021264), strA082, true));
        }
        return C2H5.A0b(c41681s6, c2h4A0V, c29xA002);
    }
}
