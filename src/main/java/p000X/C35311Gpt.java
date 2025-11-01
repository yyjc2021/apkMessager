package p000X;

/* renamed from: X.Gpt */
/* loaded from: classes7.dex */
public final class C35311Gpt implements HNX {

    /* renamed from: $t */
    public final int f1906$t;
    public final Object A00;

    public C35311Gpt(Object obj, int i) {
        this.f1906$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HNX
    public /* bridge */ /* synthetic */ void BzG(EMV emv, InterfaceC36393HQs interfaceC36393HQs, G65 g65, Object obj) {
        C34799GfW c34799GfW;
        C30239EEm c30239EEm;
        switch (this.f1906$t) {
            case 0:
                C34799GfW c34799GfW2 = (C34799GfW) this.A00;
                c30239EEm = c34799GfW2.A03;
                c34799GfW = c34799GfW2;
                break;
            case 1:
                C34798GfV c34798GfV = (C34798GfV) this.A00;
                c30239EEm = c34798GfV.A02;
                c34799GfW = c34798GfV;
                break;
            case 2:
                C24750yX.A0G(emv, 2);
                GJ4 gj4 = (GJ4) this.A00;
                C273418w.A0E(gj4.A02).execute(new RunnableC36043HCl(gj4, emv));
                return;
            default:
                C24750yX.A0G(emv, 2);
                C35319Gq1 c35319Gq1 = (C35319Gq1) this.A00;
                C30239EEm c30239EEm2 = c35319Gq1.A02;
                EMV emv2 = EMV.A03;
                c30239EEm2.BzG(new EMV(c35319Gq1.A01.DFf(g65, emv.A01), emv.A02), c35319Gq1, g65, obj);
                return;
        }
        c30239EEm.BzG(emv, c34799GfW, g65, obj);
    }
}
