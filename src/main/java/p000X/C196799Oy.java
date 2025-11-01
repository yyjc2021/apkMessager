package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9Oy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196799Oy extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public long A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A07;

    public C196799Oy() {
        super("PollPublishedOptionComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        Object[] objArr;
        FbUserSession fbUserSession = this.A03;
        CharSequence charSequence = this.A06;
        ImmutableList immutableList = this.A05;
        int i2 = this.A01;
        int i3 = this.A00;
        long j = this.A02;
        String str = this.A07;
        InterfaceC187048r6 interfaceC187048r6 = this.A04;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        int iA0A = AbstractC165627oS.A0A(charSequence, immutableList, 2);
        C24750yX.A0G(interfaceC187048r6, 8);
        C2NL c2nl = (C2NL) C272118f.A01(16776);
        C48332Ba c48332Ba = (C48332Ba) C1C7.A02(null, fbUserSession, 65744);
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0q(100.0f);
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2b();
        c2heA05.A2U();
        c2heA05.A2q(charSequence);
        c2heA05.A2p(migColorSchemeA0m);
        c2heA05.A2g(zA0Q ? 1 : 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        AbstractC165617oR.A1E(c2heA05, enumC45451zD);
        c2heA05.A0Y(1.0f);
        anonymousClass273A01.A2O(c2heA05);
        C56842ge c56842geA0m = AbstractC165607oQ.A0m(fbUserSession, c41681s6);
        c56842geA0m.A0L();
        AbstractC186978qw.A03(c56842geA0m, immutableList);
        AbstractC165637oT.A1K(c56842geA0m);
        c56842geA0m.A2S(iA0A);
        c56842geA0m.A2W(zA0Q);
        c56842geA0m.A2U(migColorSchemeA0m);
        C56832gd c56832gd = c56842geA0m.A01;
        c56832gd.A00 = i2;
        c56832gd.A0B = zA0Q;
        c56832gd.A01 = migColorSchemeA0m.Az7();
        anonymousClass273A01.A2O(c56842geA0m);
        float fMin = i3 > 0 ? Math.min(i2 / i3, 1.0f) : 0.0f;
        int iB7U = interfaceC187048r6.B7U();
        int iCsG = migColorSchemeA0m.CsG(new C2O6(251658240, 352321535));
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0q(100.0f);
        c26uA01.A1B(8);
        String string = charSequence.toString();
        int iMin = Math.min(i2 > iA0A ? Math.min(2, i2) : Math.min(i2, iA0A), immutableList.size());
        int i4 = i2 - iMin;
        int iRound = Math.round(100.0f * fMin);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (int i5 = 0; i5 < iMin; i5++) {
            AbstractC49542Gf.A08(c2nl.A02(c48332Ba.A00((UserKey) immutableList.get(i5)), false), sbA0k, C18O.A1T(i5));
        }
        if (i2 == 0) {
            i = 2132018096;
            objArr = new Object[]{string};
        } else if (i4 == 0) {
            i = 2132018097;
            objArr = new Object[]{string, Integer.valueOf(iRound), sbA0k};
        } else {
            i = 2132018098;
            objArr = new Object[]{string, Integer.valueOf(iRound), sbA0k, Integer.valueOf(i4)};
        }
        CharSequence charSequenceA0Q = c41681s6.A0Q(i, objArr);
        C24750yX.A0F(charSequenceA0Q);
        c26uA01.A2L(charSequenceA0Q);
        AbstractC93744aC.A1E(anonymousClass273A01, enumC45451zD);
        c26uA01.A2O(anonymousClass273A01);
        BZ8 bz8A05 = C25471Bx9.A05(c41681s6);
        bz8A05.A2Q(fMin);
        bz8A05.A00.A02 = iCsG;
        bz8A05.A2P(8.0f);
        C25471Bx9 c25471Bx9 = bz8A05.A00;
        c25471Bx9.A06 = new int[]{iB7U};
        c25471Bx9.A05 = zA0Q;
        c25471Bx9.A04 = AbstractC10760Rg.A0W("poll", j);
        bz8A05.A0q(100.0f);
        bz8A05.A0v(6.0f);
        c26uA01.A2O(bz8A05);
        if (str == null || str.length() == 0) {
            return c26uA01.A00;
        }
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        C56842ge c56842geA0m2 = AbstractC165607oQ.A0m(fbUserSession, c41681s6);
        c56842geA0m2.A2U(migColorSchemeA0m);
        c56842geA0m2.A2R(48.0f);
        AbstractC186978qw.A03(c56842geA0m2, ImmutableList.m411of((Object) C18N.A0a(str)));
        c56842geA0m2.A1o(c28u);
        C18O.A13(c56842geA0m2, EnumC45451zD.A04, AnonymousClass277.RIGHT);
        anonymousClass273A012.A2O(c56842geA0m2);
        anonymousClass273A012.A2R(c28u);
        anonymousClass273A012.A2Q(c28u);
        anonymousClass273A012.A2O(c26uA01);
        return anonymousClass273A012.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A03, Long.valueOf(this.A02), this.A06, this.A04, Integer.valueOf(this.A00), this.A05, Integer.valueOf(this.A01)};
    }
}
