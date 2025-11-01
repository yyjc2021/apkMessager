package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;

/* renamed from: X.BvG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25354BvG extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26780CjR A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public C25354BvG() {
        super("RemoveMemberOptionsLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25520Bxw c25520Bxw = (C25520Bxw) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A08;
        MigColorScheme migColorScheme = this.A02;
        InterfaceC36401HRb interfaceC36401HRb = this.A03;
        User user = this.A04;
        C26780CjR c26780CjR = this.A01;
        boolean z2 = this.A09;
        String str = this.A06;
        String str2 = this.A05;
        String str3 = this.A07;
        BSk bSk = c25520Bxw.A00;
        boolean zA1W = AbstractC93744aC.A1W(fbUserSession);
        AbstractC22363AkO.A0u(3, migColorScheme, interfaceC36401HRb, user, c26780CjR);
        AbstractC165637oT.A1O(str, str2);
        AbstractC165617oR.A1V(str3, 10, bSk);
        DBB dbb = new DBB(c41681s6, AbstractC22358AkJ.A0k(), migColorScheme);
        C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
        c1083656wA0W.A04(EnumC1083756x.MEDIUM);
        Context context = c41681s6.A0C;
        c1083656wA0W.A08(context.getResources().getString(2132018054));
        DBB.A08(dbb, AbstractC22353AkE.A0W(c1083656wA0W));
        if (z2) {
            Resources resources = context.getResources();
            DBB.A02(null, dbb, DRS.A00(c41681s6, 34), AbstractC22359AkK.A11(resources, user.A0a.firstName, z ? 2132019497 : 2132019499), AbstractC93744aC.A0k(resources, z ? 2132019498 : 2132019500), 2L, true, bSk.A02);
        }
        if (!z) {
            Resources resources2 = context.getResources();
            Name name = user.A0a;
            DBB.A02(null, dbb, DRS.A00(c41681s6, 35), AbstractC22359AkK.A11(resources2, name.firstName, 2132031595), AbstractC22359AkK.A11(resources2, name.firstName, 2132031594), 1L, true, bSk.A01);
        }
        Resources resources3 = context.getResources();
        int i = z ? 2132031573 : 2132031591;
        Name name2 = user.A0a;
        DBB.A06(dbb, DRS.A00(c41681s6, 36), AbstractC93744aC.A0k(resources3, z ? 2132031574 : 2132031592), AbstractC22359AkK.A11(resources3, name2.firstName, i), bSk.A00);
        C2SW c2sw = new C2SW();
        c2sw.A01 = 1;
        c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, zA1W ? 1 : 0, zA1W ? 1 : 0, zA1W ? 1 : 0, zA1W, zA1W, zA1W, zA1W, true), null, null, zA1W, zA1W);
        dbb.A00 = c2sw.ACS();
        C26u c26uA01 = C26D.A01(c41681s6, null, zA1W ? 1 : 0);
        c26uA01.A1l(z2 ? AbstractC165607oQ.A0b(new C29721DxE(fbUserSession, c41681s6, str2, str, str3)) : null);
        C53402Zq c53402ZqA0g = AbstractC22354AkF.A0g(fbUserSession, c41681s6);
        c53402ZqA0g.A2Q(AbstractC53282Ze.A0A);
        c53402ZqA0g.A2R(migColorScheme);
        c53402ZqA0g.A0G();
        c53402ZqA0g.A2S(C18N.A0a(user.A17));
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        AbstractC93744aC.A1E(c53402ZqA0g, enumC45451zD);
        c26uA01.A2P(c53402ZqA0g.A2N());
        C26u c26uA012 = C26D.A01(c41681s6, null, zA1W ? 1 : 0);
        C2HE c2heA05 = C2H9.A05(c41681s6, zA1W ? 1 : 0);
        Resources resources4 = context.getResources();
        AbstractC22358AkJ.A1T(c2heA05, AbstractC93744aC.A0l(resources4, name2.A00(), 2132031593));
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        AbstractC165607oQ.A1L(c26uA012, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s6, zA1W ? 1 : 0);
        c2heA052.A2q(resources4.getString(z ? 2132031575 : 2132031596));
        c2heA052.A2Z();
        C29V c29v = C29V.A0B;
        c2heA052.A2n(c29v);
        c2heA052.A2p(migColorScheme);
        c2heA052.A2Q();
        AbstractC165607oQ.A1L(c26uA012, c2heA052);
        C18O.A13(c26uA012, enumC45451zD, AnonymousClass277.START);
        C18O.A13(c26uA012, enumC45451zD, AnonymousClass277.END);
        AbstractC165617oR.A1F(c26uA012, EnumC45451zD.A04);
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        c26uA01.A2P(dbb.A0A());
        return AbstractC165607oQ.A0X(c26uA01, new C25098BqR(null, c29v, new DS3(c26780CjR, bSk, 13), EnumC94054aj.A02, migColorScheme, AbstractC93744aC.A0k(context.getResources(), z ? 2132031570 : 2132031557), null, null, null, true));
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25520Bxw();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25520Bxw) abstractC64162vT).A00 = new BSk(3, false, false, false);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A05, this.A00, this.A06, Boolean.valueOf(this.A08), this.A01, Boolean.valueOf(this.A09), this.A07, this.A03, this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
