package p000X;

import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.I0j, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37916I0j extends AbstractC37931I1b {
    public JIY A00;
    public ImmutableList.Builder A01;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        C41681s6 c41681s6 = this.A04;
        C38623ISp c38623ISp = new C38623ISp();
        IGY igy = new IGY(c38623ISp, c41681s6, 0, 0);
        igy.A03 = new String[]{"context", "isGlimmerComponent", "overrides"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        igy.A02 = bitSetA1D;
        igy.A00 = c38623ISp;
        igy.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38623ISp.A00 = c40334JAd;
        bitSetA1D.set(0);
        bitSetA1D.set(1);
        ImmutableList immutableListBuild = this.A01.build();
        C38623ISp c38623ISp2 = igy.A00;
        c38623ISp2.A03 = immutableListBuild;
        c38623ISp2.A01 = this.A00;
        igy.A02.set(2);
        return igy;
    }
}
