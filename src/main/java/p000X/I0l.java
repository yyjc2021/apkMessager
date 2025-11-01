package p000X;

import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I0l extends AbstractC37931I1b {
    public C89744Gn A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        C41681s6 c41681s6 = this.A04;
        IV0 iv0 = new IV0();
        IGR igr = new IGR(iv0, c41681s6, 0, 0);
        igr.A03 = new String[]{"context", "isChecked", "isClickable", "isEnabled"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        igr.A02 = bitSetA1D;
        igr.A00 = iv0;
        igr.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iv0.A00 = c40334JAd;
        bitSetA1D.set(0);
        iv0.A02 = this.A01;
        bitSetA1D.set(1);
        iv0.A04 = this.A03;
        bitSetA1D.set(3);
        iv0.A03 = this.A02;
        bitSetA1D.set(2);
        iv0.A01 = this.A00;
        return igr;
    }
}
