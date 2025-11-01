package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Btx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25296Btx extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C28063DKi A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C25296Btx() {
        super("LandingPageInnerSectionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C28063DKi c28063DKi = this.A01;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0H(c41681s6, 0, c28063DKi);
        AbstractC272018e.A05(82451);
        C26u c26uA00 = C26D.A00(c41681s6);
        AbstractC93744aC.A1D(c26uA00, EnumC45451zD.A06);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c26uA00.A1t(anonymousClass277, 24.0f);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        AbstractC22358AkJ.A1R(c2heA0o, c28063DKi.A00);
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A2g(1);
        c2heA0o.A01.A00 = 1.0f;
        c26uA00.A2O(c2heA0o);
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
        AbstractC22358AkJ.A1Q(c2heA0o2, c28063DKi.A01);
        c2heA0o2.A2p(migColorScheme);
        c2heA0o2.A1s(anonymousClass277, 8.0f);
        c26uA00.A2O(c2heA0o2);
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
