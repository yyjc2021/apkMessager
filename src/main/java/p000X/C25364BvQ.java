package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.BvQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25364BvQ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26903ClS A00;

    public C25364BvQ() {
        super("QuicksilverSplashViewComponent");
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "logo_key");
        AnonymousClass488 anonymousClass488 = C2IU.A00;
        c51932RwA00.A03(anonymousClass488);
        c51932RwA00.A01(0.0f);
        c51932RwA00.A02(0.0f);
        AbstractC165607oQ.A1R(c51932RwA00, 250);
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, "splash_key");
        c51932RwA002.A03(anonymousClass488);
        c51932RwA002.A02(0.0f);
        c51932RwA002.A05 = c41681s6.A0E(C25364BvQ.class, "QuicksilverSplashViewComponent", 832808755);
        return new C56568SHz(c51932RwA00, c51932RwA002);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 832808755) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            boolean z = ((C25526By2) AbstractC165617oR.A0K(c1gf.A00)).A00;
            C26903ClS c26903ClS = ((C25364BvQ) c4aq).A00;
            C24750yX.A0G(c26903ClS, 2);
            if (!z) {
                c26903ClS.A00.Bp4();
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C49302Fg c49302FgA2N;
        C26T c26t;
        if (((C25526By2) AbstractC165617oR.A0K(c41681s6)).A00) {
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(c41681s6.A0C.getDrawable(C01892.f_gaming_logo), c41681s6, 0);
            c49312FhA0g.A0q(80.0f);
            c49312FhA0g.A0R();
            c49312FhA0g.A2C("logo_key");
            c49302FgA2N = c49312FhA0g.A2N();
            C26u c26uA00 = C26D.A00(c41681s6);
            c26uA00.A0q(100.0f);
            c26uA00.A0b(100.0f);
            c26uA00.A15(-16777216);
            c26uA00.A2C("splash_key");
            c26t = c26uA00.A00;
        } else {
            c49302FgA2N = null;
            c26t = null;
        }
        C26u c26uA002 = C26D.A00(c41681s6);
        c26uA002.A0q(100.0f);
        c26uA002.A0b(100.0f);
        c26uA002.A2P(c26t);
        c26uA002.A2P(c49302FgA2N);
        c26uA002.A2V();
        c26uA002.A2U();
        return c26uA002.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25526By2();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C24750yX.A0G(c41681s6, 0);
        AnonymousClass001.A09().postDelayed(new DdX(c41681s6), 750L);
        ((C25526By2) abstractC64162vT).A00 = true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
