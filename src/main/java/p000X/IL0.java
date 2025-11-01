package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IL0 extends C1H4 {
    public C29X A00;
    public C37453Hqx A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C37453Hqx c37453Hqx = this.A01;
        C41995JtQ c41995JtQ = (C41995JtQ) AbstractC51082Nu.A00(c479229a, c37453Hqx.A0M);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43612KiI.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43611KiH.A00);
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        C41728JmZ c41728JmZ = (C41728JmZ) c2jgA00.A00();
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA002);
        C0Es c0Es = C0Es.A00;
        AbstractC51102Nw.A00(c479229a, new C43331KdY(this, c2jgA00, null, 34), new Object[]{c0Es});
        AbstractC51102Nw.A00(c479229a, new C43331KdY(this, c2jgA002, null, 35), new Object[]{c0Es});
        boolean zA1U = AnonymousClass001.A1U(C2J4.A00(c479229a, C43758Kkg.A01(this, 47), new Object[0]));
        C29X c29x = this.A00;
        C50192Ix c50192Ix = new C50192Ix(C0RG.A00, C43990Kol.A01(this, 36));
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c50192Ix);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(c37453Hqx, 34);
        C29X c29xA0I = AbstractC22361AkM.A0I(null);
        C18O.A1L(c41995JtQ, 1, c36894Hf4A00);
        C38469IMo c38469IMo = new C38469IMo();
        c38469IMo.A02 = c41995JtQ;
        c38469IMo.A03 = c43345KdpA1L;
        c38469IMo.A01 = c36894Hf4A00;
        c38469IMo.A04 = zA1Y;
        c38469IMo.A00 = c29xA0I;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38469IMo);
        if (c41995JtQ.A0I) {
            C43345Kdp c43345KdpA1L2 = AbstractC36435HSq.A1L(c37453Hqx, 35);
            C43345Kdp c43345KdpA1L3 = AbstractC36435HSq.A1L(c37453Hqx, 36);
            INO ino = new INO();
            ino.A02 = c41995JtQ;
            ino.A03 = c43345KdpA1L2;
            ino.A00 = c36894Hf4A00;
            ino.A04 = c43345KdpA1L3;
            ino.A01 = c41728JmZ;
            ino.A06 = zA1Y;
            ino.A05 = zA1U;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(ino);
        }
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0d);
    }
}
