package p000X;

import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Ba2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24081Ba2 extends C1H4 {
    public InterfaceC30090E8c A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C49302Fg c49302FgA2N;
        C26T c26tA0Q;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29319Dqi.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29318Dqh.A00);
        C2JI.A00(c479229a, C22496Ama.A00(c2jgA00, this, c2jgA002, 31), AbstractC22352AkD.A1a());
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
        c51932RwA002.A05 = AbstractC165607oQ.A0b(new C22549AnT(8, c2jgA002, c2jgA00, this));
        C2S1.A00(c479229a, new C56568SHz(c51932RwA00, c51932RwA002));
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            C41681s6 c41681s6 = c479229a.A06;
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(c41681s6.A0C.getDrawable(C01892.f_gaming_logo), c41681s6, 0);
            c49312FhA0g.A0q(80.0f);
            c49312FhA0g.A0R();
            c49312FhA0g.A2C("logo_key");
            c49302FgA2N = c49312FhA0g.A2N();
            C29Y c29y = C29X.A02;
            Integer num = C0RG.A00;
            c26tA0Q = C2H5.A0Q(c41681s6, AbstractC165627oS.A0X(c41681s6, AbstractC165637oT.A0Q(AbstractC22363AkO.A0Q(null, num, 100.0f, 0), num, -16777216, 2), EnumC51922Rv.LOCAL, "splash_key"));
        } else {
            c49302FgA2N = null;
            c26tA0Q = null;
        }
        C29Y c29y2 = C29X.A02;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0);
        C41681s6 c41681s62 = c479229a.A06;
        return AbstractC165607oQ.A0a(c49302FgA2N, c41681s62, AbstractC22360AkL.A0O(c26tA0Q, c41681s62), c29xA0Q);
    }
}
