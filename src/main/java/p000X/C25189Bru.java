package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Bru, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25189Bru extends C1H4 {
    public final C273418w A00;
    public final DAH A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final FbUserSession A05;
    public final C1075453g A06;
    public final InterfaceC30048E6l A07;
    public final CLL A08;
    public final MigColorScheme A09;

    @NeverInline
    public C25189Bru(FbUserSession fbUserSession, C1075453g c1075453g, DAH dah, InterfaceC30048E6l interfaceC30048E6l, CLL cll, MigColorScheme migColorScheme, int i, int i2, int i3) {
        C18Q.A0W(fbUserSession, migColorScheme, dah);
        C18O.A1Q(interfaceC30048E6l, 5, c1075453g);
        this.A05 = fbUserSession;
        this.A09 = migColorScheme;
        this.A01 = dah;
        this.A08 = cll;
        this.A07 = interfaceC30048E6l;
        this.A02 = i;
        this.A03 = i2;
        this.A04 = i3;
        this.A06 = c1075453g;
        this.A00 = C273518x.A00(82999);
    }

    private final C2GM A05(EnumC81763qp enumC81763qp, C1075453g c1075453g, InterfaceC881248q interfaceC881248q, InterfaceC30048E6l interfaceC30048E6l, BQ3 bq3, CLL cll, InterfaceC78183kB interfaceC78183kB, CharSequence charSequence, CharSequence charSequence2, Double d, String str, int i, int i2, int i3, boolean z) {
        CKD ckd;
        C58I c58i = (C58I) C272118f.A01(82993);
        C34841eo c34841eoA0e = AbstractC22358AkJ.A0e();
        String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132030317);
        C27650CzL c27650CzL = new C27650CzL();
        c27650CzL.A00 = i;
        c27650CzL.A06(charSequence);
        if (z) {
            c27650CzL.A03 = AbstractC22743Aqr.A01(charSequence2, 2);
            ckd = CKD.DEFAULT_WITH_INVERSE_TITLE_STYLES;
        } else {
            c27650CzL.A05(charSequence2);
            ckd = CKD.DEFAULT_WITH_LABEL_TITLE;
        }
        c27650CzL.A07 = ckd;
        if (!c34841eoA0e.A07(this.A05)) {
            c27650CzL.A02(AbstractC22770ArN.A00(new DSF(enumC81763qp, this, interfaceC30048E6l, cll, str, i2, i3, 0), this.A09, strA08, strA08));
        }
        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
        anonymousClass572.A03(interfaceC78183kB);
        anonymousClass572.A01(AbstractC53282Ze.A0A);
        MigColorScheme migColorScheme = this.A09;
        anonymousClass572.A02(migColorScheme);
        c27650CzL.A01(new C5CZ(anonymousClass572.A00(), new DRU(enumC81763qp, this, interfaceC30048E6l, bq3, cll, str, i2, i3, 0)));
        c27650CzL.A0B.add(C57A.A09.A00(new DRO(enumC81763qp, this, interfaceC30048E6l, cll, str, i2, i3, 0), null));
        c27650CzL.A03(migColorScheme);
        InterfaceC163557ke interfaceC163557keA00 = c27650CzL.A00();
        C24750yX.A0C(interfaceC163557keA00);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C1GB c1gbA00 = c58i.A00(c41681s6AgU, interfaceC163557keA00);
        if (c1gbA00 == null) {
            return null;
        }
        C29Y c29y = C29X.A02;
        return AbstractC22358AkJ.A0U(c1gbA00, AbstractC22360AkL.A0V(AbstractC22362AkN.A0g(null, C0RG.A0C, false), new C29743Dxc(enumC81763qp, c1075453g, this, interfaceC30048E6l, cll, d, str, i2, i3)), C2GL.A00(c41681s6AgU));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        CLL cll;
        int i;
        CharSequence charSequence;
        CharSequence charSequence2;
        String str;
        InterfaceC78183kB interfaceC78183kB;
        Double d;
        BQ3 bq3;
        int i2;
        int i3;
        C1075453g c1075453g;
        EnumC81763qp enumC81763qp;
        C24750yX.A0G(c479229a, 0);
        boolean zA03 = AbstractC22358AkJ.A0e().A03(this.A05);
        InterfaceC30048E6l interfaceC30048E6l = this.A07;
        if (interfaceC30048E6l instanceof BVv) {
            cll = this.A08;
            i = this.A02;
            BVv bVv = (BVv) interfaceC30048E6l;
            charSequence = bVv.A04;
            charSequence2 = bVv.A03;
            str = bVv.A06;
            interfaceC78183kB = bVv.A02;
            d = bVv.A05;
            i2 = this.A03;
            i3 = this.A04;
            c1075453g = this.A06;
            enumC81763qp = null;
            bq3 = null;
        } else {
            if (!(interfaceC30048E6l instanceof C23976BVw)) {
                return null;
            }
            cll = this.A08;
            i = this.A02;
            C23976BVw c23976BVw = (C23976BVw) interfaceC30048E6l;
            charSequence = c23976BVw.A05;
            charSequence2 = c23976BVw.A04;
            str = c23976BVw.A07;
            interfaceC78183kB = c23976BVw.A03;
            d = c23976BVw.A06;
            bq3 = c23976BVw.A01;
            i2 = this.A03;
            i3 = this.A04;
            c1075453g = this.A06;
            enumC81763qp = c23976BVw.A00;
        }
        return A05(enumC81763qp, c1075453g, c479229a, interfaceC30048E6l, bq3, cll, interfaceC78183kB, charSequence, charSequence2, d, str, i, i2, i3, zA03);
    }
}
