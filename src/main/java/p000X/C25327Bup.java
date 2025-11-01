package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bup, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25327Bup extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27027Cnd A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    public C25327Bup() {
        super("GroupInviteComposerBanner");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -780210229) {
            C27027Cnd c27027Cnd = ((C25327Bup) c89744Gn.A00.A01).A01;
            C24750yX.A0G(c27027Cnd, 1);
            B43 b43 = c27027Cnd.A00;
            CZQ czq = b43.A06;
            if (czq == null) {
                C24750yX.A0O("messageRequestsActionHelper");
                throw C0RU.createAndThrow();
            }
            ThreadSummary threadSummaryA1Y = b43.A1Y();
            C0X0 parentFragmentManager = b43.getParentFragmentManager();
            czq.A01(b43.requireContext(), parentFragmentManager, b43.A1X(), threadSummaryA1Y, "group_invite_fragment", C18P.A0i());
            return null;
        }
        if (i == 1561827647) {
            C27027Cnd c27027Cnd2 = ((C25327Bup) c89744Gn.A00.A01).A01;
            C24750yX.A0G(c27027Cnd2, 1);
            B43 b432 = c27027Cnd2.A00;
            if (!((C1722582r) AbstractC272018e.A05(67542)).A01(b432.A1X(), b432.A1Y())) {
                b432.A1Z();
                return null;
            }
            C7H c7h = new C7H(b432, 1);
            AbstractC22355AkG.A0H(631).A16(b432.requireContext(), b432.getParentFragmentManager(), b432.A1X(), b432.A1Y(), c7h).A00(true);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        String str = this.A04;
        String str2 = this.A06;
        String str3 = this.A03;
        String str4 = this.A05;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        AbstractC22363AkO.A1V(migColorScheme, str, str2, str3, str4);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        c26uA01.A2P(new C22721AqR(null, migColorScheme, 0));
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, str4, 0);
        c2heA0h.A2Q();
        AbstractC93744aC.A1E(c2heA0h, EnumC45451zD.A04);
        c2heA0h.A2b();
        c2heA0h.A2V();
        c2heA0h.A2H(zA0Q);
        AbstractC165607oQ.A1L(c26uA01, c2heA0h);
        C2HE c2heA0h2 = AbstractC22359AkK.A0h(c41681s6, migColorScheme, str, 0);
        c2heA0h2.A2Q();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        AbstractC165617oR.A1J(c2heA0h2, enumC45451zD, anonymousClass277);
        AbstractC93744aC.A1E(c2heA0h2, EnumC45451zD.A09);
        c2heA0h2.A2b();
        c2heA0h2.A2V();
        c2heA0h2.A2v(false);
        c2heA0h2.A2H(zA0Q);
        AbstractC165607oQ.A1L(c26uA01, c2heA0h2);
        C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s6);
        c22790ArhA05.A0T();
        c22790ArhA05.A01.A00 = 20;
        C18O.A13(c22790ArhA05, enumC45451zD, anonymousClass277);
        c22790ArhA05.A20(AnonymousClass277.VERTICAL, 20);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0K();
        C22830AsO c22830AsOA06 = C22830AsO.A06(c41681s6);
        c22830AsOA06.A2P(fbUserSession);
        c22830AsOA06.A2U(str2);
        c22830AsOA06.A2Q(new C2O6(-16777216, -1));
        c22830AsOA06.A2R(new C2O6(-1, -16777216));
        c22830AsOA06.A2M(zA0Q);
        c22830AsOA06.A2S(migColorScheme);
        AbstractC22354AkF.A1H(c22830AsOA06, c41681s6, C25327Bup.class, "GroupInviteComposerBanner", 1561827647);
        c22830AsOA06.A2H(zA0Q);
        c22790ArhA05.A2Q(AbstractC22352AkD.A0S(c22830AsOA06.A2N(), anonymousClass273A01));
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0K();
        C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c41681s6);
        c24068BZpA06.A2T(str3);
        AbstractC22354AkF.A1H(c24068BZpA06, c41681s6, C25327Bup.class, "GroupInviteComposerBanner", -780210229);
        AbstractC22357AkI.A1C(c24068BZpA06);
        c24068BZpA06.A2R(migColorScheme);
        c24068BZpA06.A2H(zA0Q);
        return AbstractC165607oQ.A0X(c26uA01, C22790Arh.A06(AbstractC22352AkD.A0S(c24068BZpA06.A2N(), anonymousClass273A012), c22790ArhA05));
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A02, this.A04, this.A00, this.A05, this.A06};
    }
}
