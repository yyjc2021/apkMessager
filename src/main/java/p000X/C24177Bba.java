package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.Bba, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24177Bba extends C1H4 {
    public int A00;
    public int A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29221Dp8.A00, AbstractC22352AkD.A1b(c479229a));
        C28u c28u = C28u.FLEX_END;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num = C0RG.A08;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA05);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA0E = AbstractC165627oS.A0E();
        C24750yX.A0G(c2h4A0V, 0);
        int iA03 = c2h4A0V.BAl().A03(C01872._name_removed__res_0x7f180125);
        long jA0H = AbstractC165627oS.A0H();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C6G4 c6g4A05 = C6G3.A05(c41681s62);
        boolean z = true;
        c6g4A05.A2i(true);
        AbstractC22361AkM.A1L(c2h4A0V, c6g4A05, iA03, jA0E);
        AbstractC165647oU.A15(c2h4A0V, c6g4A05, jA0H, false);
        C29X c29xA0c = AbstractC22362AkN.A0c(null, enumC45451zD, num, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        int i = this.A00;
        if (1 <= i) {
            int i2 = 1;
            while (true) {
                boolean z2 = i2 <= this.A01;
                if (i2 != i) {
                    z = false;
                }
                MigColorScheme migColorScheme = this.A02;
                int iAYk = z2 ? migColorScheme.AYk() : migColorScheme.BCP();
                float fA00 = z ? 0.0f : AbstractC165607oQ.A00();
                C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V2);
                c2ggA0K.A2S(c45761zk.A05(EnumC34131dQ.A73, EnumC45771zl.SIZE_16));
                c2ggA0K.A0t(fA00);
                c2ggA0K.A2P(iAYk);
                c2h4A0V2.A00(AbstractC165617oR.A0C(c2ggA0K));
                if (i2 == i) {
                    break;
                }
                i2++;
                z = true;
            }
        }
        c6g4A05.A2d(C2H5.A0W(c41681s62, c2h4A0V2, c29xA0c));
        c2h4A0V.A00(c6g4A05.A2N());
        return C2H5.A0I(c41681s6, c2h4A0V, c29xA00, c28u);
    }
}
