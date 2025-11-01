package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMultimap;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IN0 extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public InterfaceC22208Ahj A02;
    public InterfaceC22184AhD A03;
    public ImmutableMultimap A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C43491KgK.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43492KgL.A00);
        C2JI.A00(c479229a, new C187348rc(45, c2jgA00, c1075453gA00, this), new Object[]{this.A04, c1075453gA00});
        C37011Hh6 c37011Hh6 = (C37011Hh6) C2J4.A00(c479229a, new C187348rc(46, c2jgA00, c1075453gA00, this), new Object[]{c2jgA00.A00()});
        BTR btr = (BTR) c2jgA00.A00();
        if (btr == null) {
            return C2H5.A00(c479229a.A06);
        }
        C41681s6 c41681s6 = c479229a.A06;
        ITM itm = new ITM();
        IJD ijd = new IJD(itm, c41681s6, 0, 0);
        ijd.A03 = new String[]{"animatorListener", "colorStrategy", "drawableFactory", "fbUserSession", "hasViewerReacted", "reactionToAnimate"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        ijd.A02 = bitSetA1D;
        ijd.A01 = itm;
        ijd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        itm.A01 = this.A00;
        bitSetA1D.set(3);
        AbstractC49322Fi.A00(ijd, this.A01);
        ITM itm2 = ijd.A01;
        itm2.A00 = c37011Hh6;
        BitSet bitSet = ijd.A02;
        bitSet.set(0);
        itm2.A04 = this.A03;
        bitSet.set(2);
        itm2.A03 = this.A02;
        bitSet.set(1);
        itm2.A02 = btr;
        bitSet.set(5);
        itm2.A05 = this.A05;
        bitSet.set(4);
        AbstractC88894Cm.A05(bitSet, ijd.A03, 6);
        ijd.A0D();
        return ijd.A01;
    }
}
