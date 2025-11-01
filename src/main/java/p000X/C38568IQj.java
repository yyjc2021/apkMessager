package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.IQj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38568IQj extends C1H4 {
    public float A00 = 50.0f;

    public C38568IQj() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final IQJ A05(float f, int i) {
        return new IQJ(new C29X(null, null).A00(C61682qx.A00(null, C0RG.A0A, 0, AbstractC22352AkD.A05(i > 0 ? 10 : 0))), AbstractC22352AkD.A0f(AbstractC165627oS.A0G()), null, AbstractC22352AkD.A0f(AbstractC165627oS.A0C()), null, Float.valueOf(f), null, C0RG.A00, i);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, this.A00, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = 0;
        do {
            c2h4A0V.A00(A05(100.0f, i));
            i++;
        } while (i < 4);
        return AbstractC165607oQ.A0Y(A05(50.0f, 4), c41681s6, c2h4A0V, c29xA0S);
    }
}
