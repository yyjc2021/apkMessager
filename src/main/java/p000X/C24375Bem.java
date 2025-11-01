package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bem, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24375Bem extends C1H4 {
    public double A00;
    public double A01;
    public int A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        for (int i = 0; i < this.A02; i = 1) {
            C41681s6 c41681s6 = c2h4A0V.A00;
            C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s6);
            C29Y c29y = C29X.A02;
            MigColorScheme migColorScheme = this.A03;
            int iB7V = migColorScheme.B7V();
            Integer num = C0RG.A00;
            C29X c29xA0S = AbstractC165637oT.A0S(AbstractC165637oT.A0Q(null, num, iB7V, 2), num, C28u.CENTER);
            double d = this.A01;
            C29X c29xA0O = AbstractC165637oT.A0O(c29xA0S, num, d, 0);
            double d2 = this.A00;
            c22594AoDA05.A2Y(C2H5.A0F(c41681s6, AbstractC165627oS.A0V(c41681s6), AbstractC165637oT.A0J(c29xA0O, d2, 0)));
            c22594AoDA05.A2Q(1.0f);
            c22594AoDA05.A00.A00 = migColorScheme.BHB();
            c22594AoDA05.A2R(12.0f);
            c22594AoDA05.A2P();
            C22594AoD.A07(c22594AoDA05, migColorScheme);
            c22594AoDA05.A1s(AnonymousClass277.ALL, 0.0f);
            c22594AoDA05.A0p((float) d);
            c22594AoDA05.A0a((float) d2);
            c2h4A0V.A00(c22594AoDA05.A2N());
        }
        return C2H5.A0T(c41681s6A0N, c2h4A0V);
    }
}
