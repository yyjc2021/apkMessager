package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final /* synthetic */ class QN9 {
    public final /* synthetic */ InterfaceC55675Rmc A00;
    public final /* synthetic */ C51620OwQ A01;

    public /* synthetic */ QN9(InterfaceC55675Rmc interfaceC55675Rmc, C51620OwQ c51620OwQ) {
        this.A01 = c51620OwQ;
        this.A00 = interfaceC55675Rmc;
    }

    public final void A00(R1V r1v) {
        C51620OwQ c51620OwQ = this.A01;
        InterfaceC55675Rmc interfaceC55675Rmc = this.A00;
        C54416R4y c54416R4y = c51620OwQ.A02;
        if (c54416R4y == null) {
            c54416R4y = new C54416R4y();
            c54416R4y.A04 = AnonymousClass001.A0w();
            c54416R4y.A02 = AnonymousClass001.A0t();
            c54416R4y.A03 = AnonymousClass001.A0t();
            c54416R4y.A00 = r1v;
            C52776PtC c52776PtC = r1v.A0G;
            R53 r53 = new R53();
            r53.A00 = c52776PtC;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c54416R4y.A01 = r53;
            r1v.A0T = c54416R4y;
            if (r1v.A0E.A0d) {
                r1v.A05();
            }
            r1v.A0Q = new C53369QEe(c54416R4y);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51620OwQ.A02 = c54416R4y;
        }
        interfaceC55675Rmc.CDj(c54416R4y);
    }
}
