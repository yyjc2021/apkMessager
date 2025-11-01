package p000X;

import android.content.res.Resources;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.Bpd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25048Bpd extends C1H4 {
    public long A00;
    public EnumC131656Hr A01;
    public FbUserSession A02;
    public C27648CzJ A03;
    public C23906BQj A04;
    public MigColorScheme A05;
    public String A06;

    private final void A05(EnumC81693qi enumC81693qi) {
        ((C22583Ao2) AbstractC272018e.A05(82505)).A01(enumC81693qi, this.A01, C2KO.A0J, this.A06, this.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012c  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C23941BRs c23941BRs;
        int i;
        C23941BRs c23941BRs2;
        int i2;
        C23941BRs c23941BRs3;
        C23941BRs c23941BRs4;
        C23941BRs c23941BRs5;
        C24750yX.A0G(c479229a, 0);
        C23906BQj c23906BQj = this.A04;
        if (c23906BQj != null && (c23941BRs4 = c23906BQj.A01) != null && c23941BRs4.A00 == 0 && (c23941BRs5 = c23906BQj.A00) != null && c23941BRs5.A00 == 0) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        String string = AbstractC165607oQ.A09(c41681s62).getString(2132020044);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A05;
        C29Y c29y = C29X.A02;
        c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61672qw.A00(AbstractC22363AkO.A0N(null, EnumC45451zD.A05, 0, C18O.A05(EnumC45451zD.A06)), C0RG.A01, 1.0f, 1), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, string, null, null, 1.0f, Float.MAX_VALUE, 1, false, false, true, false, false, false, false));
        if (c23906BQj == null || (c23941BRs3 = c23906BQj.A00) == null || c23941BRs3.A00 != 0) {
            A05(EnumC81693qi.A0x);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C23906BQj c23906BQj2 = this.A04;
            if (c23906BQj2 != null && (c23941BRs = c23906BQj2.A00) != null && (i = c23941BRs.A00) != 0) {
                C41681s6 c41681s63 = c2h4A0V2.A00;
                String strA0r = AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c41681s63), i, R.plurals._name_removed__res_0x7f120024);
                C24750yX.A0C(strA0r);
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1i;
                EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
                EnumC45781zm enumC45781zm = EnumC45781zm.A0J;
                MigColorScheme migColorScheme2 = this.A05;
                C24750yX.A0G(migColorScheme2, 0);
                C57C c57c = new C57C(enumC34131dQ, enumC45771zl, enumC45781zm, migColorScheme2, "", 0);
                C58H c58hA05 = C58G.A05(c41681s63);
                DAl dAlA01 = DAl.A01();
                dAlA01.A08(strA0r);
                dAlA01.A03 = c57c;
                dAlA01.A07(c23941BRs.A01);
                dAlA01.A07 = migColorScheme2;
                MigColorScheme migColorScheme3 = this.A05;
                C24750yX.A0G(migColorScheme3, 0);
                dAlA01.A05 = AbstractC22601AoK.A01(enumC45771zl, migColorScheme3, "");
                dAlA01.A06(new C57A(null, DRS.A00(this, 145), null, null, null, "android.app.ActionBar$Tab", 1, false, false));
                AbstractC22359AkK.A1L(c2h4A0V2, dAlA01.A05(), c58hA05);
            }
            AbstractC22353AkE.A1I(c41681s62, c2h4A0V2, c2h4A0V);
            if (c23906BQj != null) {
                C23941BRs c23941BRs6 = c23906BQj.A01;
                if (c23941BRs6 == null || c23941BRs6.A00 != 0) {
                    A05(EnumC81693qi.A0S);
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                    C23906BQj c23906BQj3 = this.A04;
                    if (c23906BQj3 != null && (c23941BRs2 = c23906BQj3.A01) != null && (i2 = c23941BRs2.A00) != 0) {
                        C41681s6 c41681s64 = c2h4A0V3.A00;
                        String strA0r2 = AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c41681s64), i2, R.plurals._name_removed__res_0x7f120023);
                        C24750yX.A0C(strA0r2);
                        EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A47;
                        EnumC45771zl enumC45771zl2 = EnumC45771zl.SIZE_32;
                        EnumC45781zm enumC45781zm2 = EnumC45781zm.A0J;
                        MigColorScheme migColorScheme4 = this.A05;
                        C24750yX.A0G(migColorScheme4, 0);
                        C57C c57c2 = new C57C(enumC34131dQ2, enumC45771zl2, enumC45781zm2, migColorScheme4, "", 0);
                        C58H c58hA052 = C58G.A05(c41681s64);
                        DAl dAlA012 = DAl.A01();
                        dAlA012.A08(strA0r2);
                        dAlA012.A03 = c57c2;
                        dAlA012.A07(c23941BRs2.A01);
                        dAlA012.A07 = migColorScheme4;
                        MigColorScheme migColorScheme5 = this.A05;
                        C24750yX.A0G(migColorScheme5, 0);
                        dAlA012.A05 = AbstractC22601AoK.A01(enumC45771zl2, migColorScheme5, "");
                        dAlA012.A06(new C57A(null, DRS.A00(this, 146), null, null, null, "android.app.ActionBar$Tab", 1, false, false));
                        AbstractC22359AkK.A1L(c2h4A0V3, dAlA012.A05(), c58hA052);
                    }
                    AbstractC22353AkE.A1I(c41681s62, c2h4A0V3, c2h4A0V);
                }
            }
        }
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
