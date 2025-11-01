package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.BgT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24480BgT extends C1H4 {
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(this.A02.BHB()), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        c93934aXA0h.A2T(this.A02);
        c93934aXA0h.A2V(this.A03);
        c93934aXA0h.A20(AnonymousClass277.TOP, 100);
        c93934aXA0h.A2a(zA1b);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0h);
        MigColorScheme migColorScheme = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132019718);
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        long jA05 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19001f);
        Integer num = C0RG.A1O;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA05);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String str = this.A04;
        MigColorScheme migColorScheme2 = this.A02;
        String strA09 = AbstractC480029j.A09(c2h4A0V, str, 2132019717);
        C29T c29t2 = C29T.A02;
        C29V c29v2 = C29V.A0B;
        C29X c29xA0N = AbstractC22361AkM.A0N(null, c2h4A0V, num, C01882._name_removed__res_0x7f190008, zA1b ? 1 : 0);
        long jA00 = AbstractC480029j.A00(c2h4A0V);
        Integer num2 = C0RG.A03;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(c29xA0N, num2, zA1b ? 1 : 0, jA00), null, enumC49722Gy, c29v2, null, c29t2, migColorScheme2, null, strA09, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        MigColorScheme migColorScheme3 = this.A02;
        C29X c29xA0N2 = AbstractC22361AkM.A0N(null, c2h4A0V, num2, 2132344911, zA1b ? 1 : 0);
        C49332Fj c49332FjA00 = C29971E3m.A00(c2h4A0V, this, 22);
        C24750yX.A0G(migColorScheme3, 1);
        C24662BjP c24662BjP = new C24662BjP();
        c24662BjP.A05 = migColorScheme3;
        c24662BjP.A02 = 6;
        c24662BjP.A01 = 2;
        c24662BjP.A06 = true;
        c24662BjP.A00 = 6;
        c24662BjP.A03 = c49332FjA00;
        c24662BjP.A04 = c29xA0N2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24662BjP);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132019716);
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132019716);
        MigColorScheme migColorScheme4 = this.A02;
        return AbstractC165607oQ.A0Y(new C25040BpV(C29971E3m.A00(c2h4A0V, this, 23), AbstractC22361AkM.A0N(null, c2h4A0V, num, 2132344911, zA1b ? 1 : 0), EnumC94054aj.A02, migColorScheme4, strA082, strA083, true), c41681s6, c2h4A0V, c29xA0d);
    }
}
