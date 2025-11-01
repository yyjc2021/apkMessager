package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwV */
/* loaded from: classes6.dex */
public final class C25431BwV extends AbstractC63432tz {
    public static final C26521Ceu A06 = new C26521Ceu();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2YN A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A05;

    public C25431BwV() {
        super("ThreadSettingsLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25550ByQ c25550ByQ = (C25550ByQ) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        List list = this.A05;
        ImmutableList immutableList = this.A04;
        C2YN c2yn = this.A03;
        MigColorScheme migColorScheme = this.A01;
        InterfaceC36401HRb interfaceC36401HRb = this.A02;
        C57162hE c57162hE = c25550ByQ.A00;
        C22947AuK c22947AuK = c25550ByQ.A01;
        boolean zA1W = AbstractC93744aC.A1W(fbUserSession);
        AbstractC22363AkO.A1V(list, immutableList, c2yn, migColorScheme, interfaceC36401HRb);
        AbstractC22360AkL.A1Q(c57162hE, c22947AuK);
        GPV gpv = (GPV) C272118f.A01(101330);
        GPV.A00(gpv).markerAnnotate(554175916, AbstractC76793hO.A00(88), AnonymousClass000.A00(74));
        GPV.A00(gpv).markerPoint(554175916, "onCreateLayout");
        AbstractC272018e.A05(82065);
        C26u c26uA00 = C26D.A00(c41681s6);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, zA1W);
        c93934aXA0X.A1m(c57162hE);
        c93934aXA0X.A2V(interfaceC36401HRb);
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2Y(list);
        c93934aXA0X.A2a(zA1W);
        AbstractC22355AkG.A1E(c26uA00, c93934aXA0X);
        C2GO c2goA00 = C2GL.A00(c41681s6);
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(A06, 116);
        C24568Bht c24568Bht = new C24568Bht();
        c24568Bht.A01 = fbUserSession;
        c24568Bht.A03 = immutableList;
        c24568Bht.A02 = c2yn;
        c24568Bht.A00 = c22947AuK;
        c24568Bht.A04 = c22615AoZA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2goA00.A2P(c24568Bht);
        AbstractC22353AkE.A1G(c2goA00, migColorScheme);
        c2goA00.A0K();
        return AbstractC165607oQ.A0X(c26uA00, c2goA00.A2N());
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25550ByQ();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25550ByQ c25550ByQ = (C25550ByQ) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        C22947AuK c22947AuK = new C22947AuK(c41681s6, c57162hEA0Q);
        c25550ByQ.A00 = c57162hEA0Q;
        c25550ByQ.A01 = c22947AuK;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A05, this.A02, this.A03, this.A04};
    }
}
