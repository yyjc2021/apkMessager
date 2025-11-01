package p000X;

/* renamed from: X.RGr */
/* loaded from: classes10.dex */
public final class C54648RGr implements InterfaceC55822eV {
    public final Long A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public C54648RGr(C48492Bq c48492Bq, C54649RGs c54649RGs) {
        this.A05 = c54649RGs.A01;
        C0Js c0Js = c48492Bq.A00;
        c0Js.now();
        this.A07 = c54649RGs.BEv();
        this.A06 = c54649RGs.BEu();
        this.A02 = c54649RGs.Ajg();
        this.A01 = c54649RGs.Ajf();
        this.A03 = c54649RGs.Ajh();
        this.A00 = Long.valueOf(c0Js.now());
        InterfaceC56194Rxu interfaceC56194RxuA00 = AbstractC81193pq.A00((C1PO) C273418w.A0D(c48492Bq.A01));
        this.A04 = interfaceC56194RxuA00 != null ? ((C55802eT) interfaceC56194RxuA00).A00 : null;
    }

    @Override // p000X.InterfaceC55812eU
    public Long Agx() {
        return this.A00;
    }

    @Override // p000X.InterfaceC873144l
    public String Aif() {
        return "GnvNavData";
    }

    @Override // p000X.InterfaceC55812eU
    public String Ajf() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55812eU
    public String Ajg() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55812eU
    public String Ajh() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55812eU
    public String Amv() {
        return null;
    }

    @Override // p000X.InterfaceC55812eU
    public String An0() {
        return this.A04;
    }

    @Override // p000X.InterfaceC873144l
    public String Aug() {
        return this.A05;
    }

    @Override // p000X.InterfaceC55812eU
    public String Axo() {
        return null;
    }

    @Override // p000X.InterfaceC55812eU
    public String BEu() {
        return this.A06;
    }

    @Override // p000X.InterfaceC55812eU
    public String BEv() {
        return this.A07;
    }
}
