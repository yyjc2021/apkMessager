package p000X;

/* renamed from: X.DOg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28156DOg implements InterfaceC30080E7r {
    public final /* synthetic */ C72 A00;

    public C28156DOg(C72 c72) {
        this.A00 = c72;
    }

    @Override // p000X.InterfaceC30080E7r
    public final void CF0(Integer num, int i) {
        C72 c72 = this.A00;
        if (!((C4F2) C273418w.A0D(c72.A04)).isConnected()) {
            AbstractC165617oR.A1T((C133746Pz) AbstractC22356AkH.A0l(c72, 49494), 2132029133);
            return;
        }
        BTF btf = new BTF(num, i, 7);
        if (c72.getContext() != null) {
            C23147Axz c23147Axz = (C23147Axz) c72.A07.getValue();
            C0WC c0wc = c23147Axz.A08;
            if (C23147Axz.A00((BTF) c0wc.getValue(), btf, c23147Axz)) {
                c0wc.DG3(btf);
            }
        }
    }
}
