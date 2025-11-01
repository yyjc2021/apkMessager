package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.FDy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32384FDy extends AbstractC49534NqB {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A01;
    public FE2 A02;

    public static C32384FDy create(C46135Lrp c46135Lrp, FE2 fe2) {
        C32384FDy c32384FDy = new C32384FDy();
        c32384FDy.A02 = fe2;
        c32384FDy.A01 = fe2.A01;
        c32384FDy.A00 = fe2.A00;
        return c32384FDy;
    }

    @Override // p000X.AbstractC49534NqB
    public C1GB A00(C46135Lrp c46135Lrp) {
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(migColorScheme, 1);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c46135Lrp);
        AbstractC165617oR.A1A(anonymousClass273A00);
        ECL.A0L(c46135Lrp, anonymousClass273A00, migColorScheme);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.AbstractC49534NqB
    public /* bridge */ /* synthetic */ C1GB A01(C46135Lrp c46135Lrp, Object obj) {
        ENZ enz = (ENZ) obj;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        AbstractC93764aE.A0k(1, enz, fbUserSession, migColorScheme);
        if (((C112265Nr) enz).A04 == null) {
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c46135Lrp);
            AbstractC165617oR.A1A(anonymousClass273A00);
            ECL.A0L(c46135Lrp, anonymousClass273A00, migColorScheme);
            return anonymousClass273A00.A00;
        }
        C24254Bcp c24254Bcp = new C24254Bcp();
        c24254Bcp.A00 = fbUserSession;
        c24254Bcp.A02 = enz;
        c24254Bcp.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24254Bcp;
    }

    @Override // p000X.AbstractC49534NqB
    public /* bridge */ /* synthetic */ AbstractC64162vT A03() {
        return new C32071EyV();
    }

    @Override // p000X.AbstractC49534NqB
    public void A07() {
        C32071EyV c32071EyV = (C32071EyV) super.A01;
        Object objA05 = AbstractC272018e.A05(49374);
        if (objA05 != null) {
            c32071EyV.A00 = (C145286qN) objA05;
        }
    }

    @Override // p000X.AbstractC49534NqB
    public void A0A(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C32071EyV) abstractC64162vT2).A00 = ((C32071EyV) abstractC64162vT).A00;
    }
}
