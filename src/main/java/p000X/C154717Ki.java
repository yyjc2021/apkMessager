package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.text.NumberFormat;
import java.util.Locale;

/* renamed from: X.7Ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154717Ki extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, zA1b ? 1 : 0, AbstractC480029j.A04(c479229a));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        int i = this.A02;
        C29X c29xA002 = C61682qx.A00(null, C0RG.A0G, zA1b ? 1 : 0, AbstractC480029j.A02(c2h4A00));
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C2HE c2heA05 = C2H9.A05(c2h4A002.A00, zA1b ? 1 : 0);
        c2heA05.A2q(AbstractC480029j.A09(c2h4A002, String.valueOf(i), 2132022163));
        c2heA05.A2X();
        c2heA05.A2U();
        c2heA05.A0F();
        c2heA05.A2p(this.A04);
        AbstractC93744aC.A1H(c2h4A002, c2heA05);
        c2h4A00.A00(C2H5.A0Y(c41681s62, c2h4A002, c29xA002));
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, C0RG.A0C, zA1b ? 1 : 0, AbstractC480029j.A01(c2h4A00)), C0RG.A0H, zA1b ? 1 : 0, AbstractC480029j.A05(c2h4A00, C01882._name_removed__res_0x7f19002c));
        C1287564u c1287564u = new C1287564u(c41681s62);
        c1287564u.A02(6.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c1287564u.A07(anonymousClass277, 3.0f);
        MigColorScheme migColorScheme = this.A04;
        c1287564u.A08(anonymousClass277, migColorScheme.BHB());
        C29X c29xA01 = C61692qy.A01(c29xA003, C0RG.A01, c1287564u.A01(), 1);
        C2H4 c2h4A003 = C1GB.A00(c41681s62);
        int iAWr = migColorScheme.AWr();
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        c2h4A003.A00(C2H5.A0q(c2h4A003.AgU(), C61692qy.A01(AbstractC93754aD.A0S(num, i, 0), num, new C480229l(iAWr), 2)));
        c2h4A003.A00(C2H5.A0q(c2h4A003.AgU(), C61692qy.A01(AbstractC93754aD.A0S(num, 100 - i, 0), num, new C480229l(migColorScheme.Az7()), 2)));
        c2h4A00.A00(C2H5.A0Y(c41681s62, c2h4A003, c29xA01));
        int i2 = this.A00;
        int i3 = this.A01;
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.getDefault());
        C29X c29xA004 = C61682qx.A00(null, C0RG.A09, zA1b ? 1 : 0, AbstractC480029j.A02(c2h4A00));
        C2H4 c2h4A004 = C1GB.A00(c41681s62);
        String strA0A = AbstractC480029j.A0A(c2h4A004, new Object[]{numberFormat.format(Integer.valueOf(i2)), numberFormat.format(Integer.valueOf(i3))}, 2132022162);
        C29X c29xA005 = C61682qx.A00(null, C0RG.A0B, zA1b ? 1 : 0, AbstractC480029j.A04(c2h4A004));
        C41681s6 c41681s63 = c2h4A004.A00;
        C2H4 c2h4A005 = C1GB.A00(c41681s63);
        C41681s6 c41681s64 = c2h4A005.A00;
        C78993ln c78993lnA05 = C78983lm.A05(c41681s64);
        MigColorScheme migColorScheme2 = this.A04;
        c78993lnA05.A2R(migColorScheme2.AWr());
        c78993lnA05.A2Q(8.0f);
        c78993lnA05.A0t(4.0f);
        c2h4A005.A00(c78993lnA05.A2O());
        C2HE c2heA052 = C2H9.A05(c41681s64, zA1b ? 1 : 0);
        c2heA052.A0K();
        c2heA052.A2q(strA0A);
        c2heA052.A2W();
        c2heA052.A2V();
        c2heA052.A2p(migColorScheme2);
        AbstractC93744aC.A1H(c2h4A005, c2heA052);
        c2h4A004.A00(C2H5.A0Y(c41681s63, c2h4A005, c29xA005));
        c2h4A00.A00(C2H5.A0F(c41681s62, c2h4A004, c29xA004));
        return C2H5.A0F(c41681s6, c2h4A00, c29xA00);
    }
}
