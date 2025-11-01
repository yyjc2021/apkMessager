package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BqF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25086BqF extends C1H4 {
    public long A00;
    public EnumC131656Hr A01;
    public FbUserSession A02;
    public C27648CzJ A03;
    public MigColorScheme A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    private final void A05(EnumC81693qi enumC81693qi) {
        ((C22583Ao2) AbstractC272018e.A05(82505)).A01(enumC81693qi, this.A01, C2KO.A0M, this.A05, this.A00);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A0V.A00;
        Context context = c41681s6.A0C;
        String string = context.getResources().getString(2132030960);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A04;
        C29Y c29y = C29X.A02;
        c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61672qw.A00(AbstractC22363AkO.A0N(null, EnumC45451zD.A05, 0, C18O.A05(EnumC45451zD.A06)), C0RG.A01, 1.0f, 1), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, string, null, null, 1.0f, Float.MAX_VALUE, 1, false, false, true, false, false, false, false));
        if (this.A08) {
            A05(EnumC81693qi.A0g);
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A31;
            MigColorScheme migColorScheme2 = this.A04;
            C57C c57cA02 = AbstractC27822D5y.A02(enumC34131dQ, migColorScheme2, "", 0);
            C58H c58hA05 = C58G.A05(c41681s6);
            DAl dAlA01 = DAl.A01();
            dAlA01.A08(context.getResources().getString(2132023534));
            dAlA01.A03 = c57cA02;
            DAl.A04(dAlA01, this, 149);
            dAlA01.A07 = migColorScheme2;
            AbstractC22359AkK.A1L(c2h4A0V, dAlA01.A05(), c58hA05);
        }
        if (!this.A07) {
            A05(EnumC81693qi.A0L);
            DW2 dw2 = new DW2(1);
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A16;
            EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
            EnumC45781zm enumC45781zm = EnumC45781zm.A0F;
            MigColorScheme migColorScheme3 = this.A04;
            C24750yX.A0G(migColorScheme3, 0);
            C57C c57c = new C57C(enumC34131dQ2, enumC45771zl, enumC45781zm, migColorScheme3, "", 0);
            C58H c58hA052 = C58G.A05(c41681s6);
            DAl dAlA012 = DAl.A01();
            dAlA012.A08(context.getResources().getString(this.A06 ? 2132020927 : 2132020918));
            dAlA012.A03 = c57c;
            dAlA012.A06 = CJ8.DESTRUCTIVE;
            dAlA012.A04 = new DRR(dw2, this, 25);
            dAlA012.A07 = migColorScheme3;
            AbstractC22359AkK.A1L(c2h4A0V, dAlA012.A05(), c58hA052);
        }
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
