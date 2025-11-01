package p000X;

import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I0n extends AbstractC37931I1b {
    public C89744Gn A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        C41731sB c41731sB = this.A05;
        String strA0C = c41731sB.A0C(2132017797);
        String strA0C2 = c41731sB.A0C(2132017798);
        if (C18N.A1X(C41868Jqo.A00(), 72340129872482601L)) {
            C2GO c2goA00 = C2GL.A00(this.A04);
            boolean z = this.A01;
            boolean z2 = this.A03;
            boolean z3 = this.A02;
            HV6 hv6 = new HV6(this, 8);
            C38585IRb c38585IRb = new C38585IRb();
            c38585IRb.A03 = z;
            c38585IRb.A05 = z2;
            c38585IRb.A04 = z3;
            c38585IRb.A01 = strA0C;
            c38585IRb.A00 = strA0C2;
            c38585IRb.A02 = hv6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2goA00.A2P(c38585IRb);
            return c2goA00;
        }
        C41681s6 c41681s6 = this.A04;
        IV4 iv4 = new IV4();
        IJT ijt = new IJT(iv4, c41681s6, 0, 0);
        ijt.A03 = new String[]{"context", "isChecked", "isClickable", "isEnabled", "textOff", "textOn"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        ijt.A02 = bitSetA1D;
        ijt.A00 = iv4;
        ijt.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iv4.A00 = c40334JAd;
        bitSetA1D.set(0);
        iv4.A05 = this.A01;
        bitSetA1D.set(1);
        iv4.A07 = this.A03;
        bitSetA1D.set(3);
        iv4.A06 = this.A02;
        bitSetA1D.set(2);
        iv4.A04 = strA0C;
        bitSetA1D.set(5);
        iv4.A03 = strA0C2;
        bitSetA1D.set(4);
        iv4.A01 = this.A00;
        return ijt;
    }
}
