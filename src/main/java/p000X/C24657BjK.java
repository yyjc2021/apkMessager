package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.BjK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24657BjK extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public C27073CoQ A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C58G c58gA0Y;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C58G c58gA0Y2 = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        Context context = c41681s62.A0C;
        c93934aXA05.A2X(AbstractC22360AkL.A0r(context.getResources(), i, R.plurals._name_removed__res_0x7f120014));
        c93934aXA05.A2T(this.A02);
        c93934aXA05.A2Q();
        C28260DSg.A01(c93934aXA05, this, 73);
        c93934aXA05.A2a(false);
        c93934aXA05.A2Z(false);
        c93934aXA05.A2b(true);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        if (this.A04) {
            C58H c58hA05 = C58G.A05(c41681s62);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            AbstractC22354AkF.A1U(c1083656wA0c, c2h4A0V, 2132021538);
            MigColorScheme migColorScheme = this.A02;
            c1083656wA0c.A05(migColorScheme);
            c1083656wA0c.A03 = C5D0.A05.A02(context, AbstractC480029j.A08(c2h4A0V, 2132019495), c45761zkA0K.A01(), migColorScheme.Ajl());
            c1083656wA0c.A04(EnumC1083756x.DESTRUCTIVE);
            c58gA0Y = AbstractC22360AkL.A0Y(c58hA05, new DRA(this, 18), c1083656wA0c);
        } else {
            c58gA0Y = null;
        }
        c2h4A0V.A00(c58gA0Y);
        if (this.A05) {
            FbUserSession fbUserSession = this.A01;
            C272118f.A01(148152);
            int i2 = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72343458471225299L) ? 2132021540 : 2132021539;
            C58H c58hA052 = C58G.A05(c41681s62);
            C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
            AbstractC22354AkF.A1U(c1083656wA0c2, c2h4A0V, i2);
            MigColorScheme migColorScheme2 = this.A02;
            c1083656wA0c2.A05(migColorScheme2);
            c1083656wA0c2.A03 = C5D0.A05.A02(context, AbstractC480029j.A08(c2h4A0V, 2132019496), c45761zkA0K.A01(), migColorScheme2.Ajl());
            c1083656wA0c2.A04(EnumC1083756x.DESTRUCTIVE);
            c58gA0Y2 = AbstractC22360AkL.A0Y(c58hA052, new DRA(this, 19), c1083656wA0c2);
        }
        return AbstractC165617oR.A0H(c58gA0Y2, c41681s6, c2h4A0V);
    }
}
