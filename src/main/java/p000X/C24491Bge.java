package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Bge, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24491Bge extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        int i = 0;
        do {
            C29Y c29y = C29X.A02;
            int i2 = this.A02;
            C29X c29xA0I = AbstractC22362AkN.A0I(null, 16 - i2, 0);
            C41681s6 c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            int i3 = this.A00;
            for (int i4 = 0; i4 < i3; i4++) {
                MigColorScheme migColorScheme = this.A04;
                int iB7V = migColorScheme.B7V();
                Integer num = C0RG.A00;
                C29X c29xA0S = AbstractC165637oT.A0S(AbstractC22362AkN.A0f(null, num, iB7V), num, C28u.CENTER);
                int i5 = this.A03;
                C29X c29xA0O = AbstractC165637oT.A0O(c29xA0S, num, i5, 0);
                int i6 = this.A01;
                C29X c29xA0J = AbstractC165637oT.A0J(c29xA0O, i6, 0);
                C41681s6 c41681s62 = c2h4A0V2.A00;
                C26T c26tA0F = C2H5.A0F(c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA0J);
                C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s62);
                c22594AoDA05.A2Y(c26tA0F);
                c22594AoDA05.A2Q(1.0f);
                c22594AoDA05.A00.A00 = migColorScheme.BHB();
                c22594AoDA05.A2V(C01882._name_removed__res_0x7f19001b);
                c22594AoDA05.A2P();
                C22594AoD.A07(c22594AoDA05, migColorScheme);
                c22594AoDA05.A1s(AnonymousClass277.ALL, i2);
                c22594AoDA05.A0p(i5);
                c22594AoDA05.A0a(i6);
                c2h4A0V2.A00(c22594AoDA05.A2N());
            }
            AbstractC22353AkE.A1J(c41681s6, c2h4A0V2, c2h4A0V, c29xA0I);
            i++;
        } while (i < 3);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
