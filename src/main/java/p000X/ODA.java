package p000X;

/* loaded from: classes9.dex */
public final class ODA implements Runnable {
    public static final String __redex_internal_original_name = "AutofillControllerBase$5";
    public final /* synthetic */ LV2 A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;

    public ODA(LV2 lv2, boolean z, boolean z2) {
        this.A00 = lv2;
        this.A02 = z;
        this.A01 = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        NG9 ng9 = this.A00.A00;
        MZY mzy = ng9.A0B;
        if (mzy != null) {
            boolean z = this.A02;
            boolean z2 = this.A01;
            if (z != z2) {
                mzy.A04 = z2;
                NG9 ng92 = mzy.A01;
                if (NHG.A02(ng92)) {
                    C46102LqD c46102LqD = ng92.A07.A0A;
                    BTP btp = c46102LqD.A01;
                    BTP btp2 = new BTP((EnumC46581MGk) btp.A01, (Integer) btp.A00);
                    c46102LqD.A01 = btp2;
                    AbstractC48723NNk.A04(ng92, btp2, null);
                    mzy.A01();
                } else {
                    mzy.A00();
                }
            }
        }
        C46979MYz c46979MYz = ng9.A0A;
        if (c46979MYz != null) {
            boolean z3 = this.A02;
            boolean z4 = this.A01;
            if (z3 != z4) {
                c46979MYz.A05 = z4;
                if (z4) {
                    NG9 ng93 = c46979MYz.A02;
                    C24750yX.A0G(ng93, 0);
                    C48213Mw2 c48213Mw2 = ng93.A07;
                    C46097Lq7 c46097Lq7 = c48213Mw2.A08;
                    if (NHG.A01(ng93, c46097Lq7.A00) == C0RG.A01) {
                        C99424kh c99424kh = ng93.A0D;
                        if (NQJ.A0E(c48213Mw2, c99424kh, (Integer) c46097Lq7.A00.A00) && !NHH.A02(c48213Mw2, c99424kh)) {
                            C46097Lq7 c46097Lq72 = ng93.A07.A08;
                            BTP btp3 = c46097Lq72.A00;
                            BTP btp4 = new BTP((EnumC46581MGk) btp3.A01, (Integer) btp3.A00);
                            c46097Lq72.A00 = btp4;
                            AbstractC48723NNk.A04(ng93, btp4, null);
                            c46979MYz.A01(AbstractC48725NNn.A01(ng93));
                            return;
                        }
                    }
                }
                c46979MYz.A00();
            }
        }
    }
}
