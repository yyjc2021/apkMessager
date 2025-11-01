package p000X;

import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.I0i, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37915I0i extends AbstractC37931I1b {
    public ImmutableList A00;
    public Integer A01;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        C41681s6 c41681s6 = this.A04;
        C38633ISz c38633ISz = new C38633ISz();
        IGV igv = new IGV(c38633ISz, c41681s6, 0, 0);
        igv.A03 = new String[]{"fdsContext", "items"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        igv.A02 = bitSetA1D;
        igv.A00 = c38633ISz;
        igv.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38633ISz.A00 = c40334JAd;
        bitSetA1D.set(0);
        c38633ISz.A01 = this.A00;
        bitSetA1D.set(1);
        igv.A0s(1 - this.A01.intValue() != 0 ? 8 : 16);
        igv.A0r(16.0f);
        return igv;
    }
}
