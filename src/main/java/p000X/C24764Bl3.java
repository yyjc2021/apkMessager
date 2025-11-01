package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bl3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24764Bl3 extends C1H4 {
    public double A00;
    public double A01;
    public int A02;
    public int A03;
    public FbUserSession A04;
    public EGI A05;
    public EAE A06;
    public MigColorScheme A07;
    public HashMap A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        C1GB c1gb;
        C24750yX.A0G(c479229a, 0);
        ((C22711AqC) C272118f.A01(83094)).A00(AbstractC480329m.A00(c479229a));
        EnumC22669ApV enumC22669ApV = this.A05.A01;
        AbstractC26424CdF abstractC26424CdF = AbstractC26424CdF.$redex_init_class;
        switch (enumC22669ApV.ordinal()) {
            case 0:
                BXG bxgA05 = C25477BxF.A05(c479229a.A06);
                FbUserSession fbUserSession = this.A04;
                C25477BxF c25477BxF = bxgA05.A01;
                c25477BxF.A05 = fbUserSession;
                BitSet bitSet = bxgA05.A02;
                bitSet.set(0);
                c25477BxF.A06 = this.A05;
                bitSet.set(4);
                c25477BxF.A08 = this.A07;
                bitSet.set(3);
                c25477BxF.A01 = this.A01;
                bitSet.set(8);
                c25477BxF.A00 = this.A00;
                bitSet.set(6);
                c25477BxF.A04 = 0;
                bitSet.set(7);
                c25477BxF.A02 = this.A02;
                bitSet.set(1);
                c25477BxF.A03 = this.A03;
                bitSet.set(5);
                c25477BxF.A09 = true;
                c25477BxF.A07 = this.A06;
                bitSet.set(2);
                AbstractC22357AkI.A1H(bxgA05, bitSet, bxgA05.A03);
                c1gbA2N = bxgA05.A01;
                C24750yX.A0C(c1gbA2N);
                c1gb = c1gbA2N;
                break;
            case 1:
                BZ9 bz9A05 = C25444Bwi.A05(c479229a.A06);
                C39014Iem c39014IemA0o = AbstractC22362AkN.A0o();
                c39014IemA0o.A02(0.6f);
                bz9A05.A2Q(c39014IemA0o.A00());
                bz9A05.A0T();
                MigColorScheme migColorScheme = this.A07;
                int i = this.A03;
                double d = this.A01;
                double d2 = this.A00;
                C24750yX.A0G(migColorScheme, 1);
                C24375Bem c24375Bem = new C24375Bem();
                c24375Bem.A03 = migColorScheme;
                c24375Bem.A02 = i;
                c24375Bem.A01 = d;
                c24375Bem.A00 = d2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bz9A05.A2P(c24375Bem);
                c1gbA2N = bz9A05.A2N();
                C24750yX.A0C(c1gbA2N);
                c1gb = c1gbA2N;
                break;
            default:
                C22654ApG c22654ApG = new C22654ApG(c479229a.A06, new C22591AoA());
                EGI egi = this.A05;
                C22591AoA c22591AoA = c22654ApG.A01;
                c22591AoA.A06 = egi;
                BitSet bitSet2 = c22654ApG.A02;
                bitSet2.set(6);
                c22591AoA.A08 = this.A07;
                bitSet2.set(5);
                c22591AoA.A01 = this.A01;
                bitSet2.set(9);
                c22591AoA.A00 = this.A00;
                bitSet2.set(7);
                c22591AoA.A03 = 0;
                bitSet2.set(8);
                c22591AoA.A02 = this.A02;
                bitSet2.set(3);
                c22591AoA.A07 = this.A06;
                bitSet2.set(4);
                c22591AoA.A05 = null;
                bitSet2.set(2);
                FbUserSession fbUserSession2 = this.A04;
                c22591AoA.A04 = fbUserSession2;
                bitSet2.set(0);
                c22591AoA.A09 = this.A08;
                bitSet2.set(1);
                AbstractC165627oS.A1F(c22654ApG, bitSet2, c22654ApG.A03, 10);
                C18O.A1L(fbUserSession2, 2, String.valueOf(egi.A00.A04));
                c1gb = c22591AoA;
                break;
        }
        C5EN.A00(c479229a, C29326Dqp.A00);
        return c1gb;
    }
}
