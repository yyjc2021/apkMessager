package p000X;

import java.util.List;

/* loaded from: classes9.dex */
public final class NvG implements InterfaceC162697jC {
    public final /* synthetic */ C104674vK A00;
    public final /* synthetic */ MHC A01;
    public final /* synthetic */ OUE A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ List A04;

    public NvG(C104674vK c104674vK, MHC mhc, OUE oue, List list, List list2) {
        this.A00 = c104674vK;
        this.A03 = list;
        this.A04 = list2;
        this.A01 = mhc;
        this.A02 = oue;
    }

    @Override // p000X.InterfaceC162697jC
    public final void CU3(MI9 mi9) {
        C24750yX.A0G(mi9, 0);
        if (mi9 != MI9.A0P) {
            this.A02.CQ2(new Nv1(1), MI9.A0G, C05A.A0E());
        } else {
            this.A00.A06(this.A01, this.A02, this.A03, this.A04);
        }
    }
}
