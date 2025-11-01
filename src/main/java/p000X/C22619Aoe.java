package p000X;

/* renamed from: X.Aoe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22619Aoe extends C1H4 {
    public final EH0 A00;
    public final InterfaceC36408HRi A01;
    public final boolean A02;
    public static final int[] A04 = {2130706432, 0};
    public static final int[] A03 = {0, 2130706432};

    public C22619Aoe(EH0 eh0, InterfaceC36408HRi interfaceC36408HRi, boolean z) {
        this.A00 = eh0;
        this.A01 = interfaceC36408HRi;
        this.A02 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "gradient_longPress");
        AbstractC22352AkD.A1L(c51932RwA00);
        AbstractC165607oQ.A1R(c51932RwA00, 200);
        C2S1.A00(c479229a, c51932RwA00);
        boolean z2 = ((C2Pl) C272118f.A01(98439)).A01;
        if (EIL.A00(this.A01) != C0RG.A1O) {
            this.A00.A04.A03();
            z = true;
        } else {
            z = false;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA00 = AbstractC120875mq.A00(AbstractC165627oS.A0X(c41681s6, c29xA0S, enumC51922Rv, "gradient_longPress"), this.A02 ? 0.0f : 1.0f);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C190758yW c190758yWA05 = C190768yX.A05(c41681s62);
        c190758yWA05.A2P(A04);
        c190758yWA05.A0F();
        c190758yWA05.A0a(z2 ? 32.0f : 100.0f);
        c190758yWA05.A0q(100.0f);
        c2h4A0V.A00(c190758yWA05.A2N());
        if (z) {
            C190758yW c190758yWA052 = C190768yX.A05(c41681s62);
            c190758yWA052.A2P(A03);
            c190758yWA052.A0H();
            c190758yWA052.A0a(z2 ? 32.0f : 100.0f);
            c190758yWA052.A0q(100.0f);
            c2h4A0V.A00(c190758yWA052.A2N());
        }
        return C2H5.A0A(c41681s6, c2h4A0V, c29xA00);
    }
}
