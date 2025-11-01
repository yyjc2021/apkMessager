package p000X;

import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I0m extends AbstractC37931I1b {
    public C89744Gn A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        C41681s6 c41681s6 = this.A04;
        IV1 iv1 = new IV1();
        IGS igs = new IGS(iv1, c41681s6, 0, 0);
        igs.A03 = new String[]{"context", "isChecked", "isClickable", "isEnabled"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        igs.A02 = bitSetA1D;
        igs.A00 = iv1;
        igs.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iv1.A00 = c40334JAd;
        bitSetA1D.set(0);
        iv1.A02 = this.A01;
        bitSetA1D.set(1);
        iv1.A04 = this.A03;
        bitSetA1D.set(3);
        iv1.A03 = this.A02;
        bitSetA1D.set(2);
        iv1.A01 = this.A00;
        return igs;
    }
}
