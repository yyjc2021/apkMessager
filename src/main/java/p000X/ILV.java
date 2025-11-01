package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* loaded from: classes8.dex */
public final class ILV extends C1H4 {
    public float A00;
    public int A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 100.0f, zA1b ? 1 : 0);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0S, num, 100.0f, zA1b ? 1 : 0);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA01 = C61692qy.A01(c29xA00, num, new C480229l(migColorScheme.BHB()), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C38328IHd c38328IHdA05 = C38666IUh.A05(c2h4A0V.A00);
        Integer num2 = C0RG.A0C;
        C38666IUh c38666IUh = c38328IHdA05.A01;
        c38666IUh.A03 = num2;
        BitSet bitSet = c38328IHdA05.A02;
        bitSet.set(2);
        c38666IUh.A02 = migColorScheme;
        bitSet.set(1);
        c38666IUh.A01 = this.A01;
        bitSet.set(zA1b ? 1 : 0);
        c38328IHdA05.A0q(100.0f);
        c38328IHdA05.A0b(100.0f);
        c38666IUh.A00 = AbstractC22352AkD.A01(c38328IHdA05, this.A00);
        AbstractC88894Cm.A03(c38328IHdA05.A02, c38328IHdA05.A03);
        c38328IHdA05.A0D();
        return AbstractC165617oR.A0J(c38328IHdA05.A01, c41681s6, c2h4A0V, c29xA01);
    }
}
