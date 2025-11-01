package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BdA */
/* loaded from: classes6.dex */
public final class C24275BdA extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C24750yX.A0G(c479229a, 0);
        Object objA0q = AbstractC22355AkG.A0q(c479229a, 98831);
        Object objA0q2 = AbstractC22355AkG.A0q(c479229a, 65696);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        BZC bzcA05 = C25466Bx4.A05(c41681s62);
        bzcA05.A2P(this.A00);
        bzcA05.A2Q(AbstractC480029j.A08(c2h4A0V, 2132032320));
        AbstractC165617oR.A1G(bzcA05, EnumC45451zD.A03);
        bzcA05.A01.A08 = true;
        c2h4A0V.A00(bzcA05.A2N());
        C29Y c29y = C29X.A02;
        C29X c29xA0K = AbstractC22363AkO.A0K(null, EnumC45451zD.A04, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C58H c58hA05 = C58G.A05(c41681s63);
        DRI dri = new DRI(8, objA0q2, objA0q, this, c2h4A0V2);
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(migColorScheme, 2);
        Context context = c41681s63.A0C;
        Resources resources = context.getResources();
        String strA0k = AbstractC93744aC.A0k(resources, 2132032336);
        String string = resources.getString(2132032337);
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        C1083556v c1083556vA01 = AbstractC22601AoK.A01(enumC45771zl, migColorScheme, "");
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A08(strA0k);
        AbstractC22743Aqr.A02(c1083656wA0c, string);
        c1083656wA0c.A0A = null;
        c1083656wA0c.A04 = dri;
        c1083656wA0c.A05(migColorScheme);
        AbstractC22355AkG.A1S(c1083656wA0c, c1083556vA01);
        AbstractC22359AkK.A1L(c2h4A0V2, AbstractC22353AkE.A0W(c1083656wA0c), c58hA05);
        C58H c58hA052 = C58G.A05(c41681s63);
        DRI dri2 = new DRI(9, objA0q2, objA0q, this, c2h4A0V2);
        Resources resources2 = context.getResources();
        String strA0k2 = AbstractC93744aC.A0k(resources2, 2132032338);
        String string2 = resources2.getString(2132032339);
        C1083556v c1083556vA012 = AbstractC22601AoK.A01(enumC45771zl, migColorScheme, "");
        C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
        c1083656wA0c2.A08(strA0k2);
        AbstractC22743Aqr.A02(c1083656wA0c2, string2);
        c1083656wA0c2.A0A = null;
        c1083656wA0c2.A04 = dri2;
        c1083656wA0c2.A05(migColorScheme);
        AbstractC22355AkG.A1S(c1083656wA0c2, c1083556vA012);
        c58hA052.A2P(AbstractC22353AkE.A0W(c1083656wA0c2));
        AbstractC165627oS.A1I(c58hA052.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0K);
        return C2H5.A0F(c41681s6, c2h4A0V, c29x);
    }
}
