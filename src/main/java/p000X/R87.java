package p000X;

/* loaded from: classes10.dex */
public final class R87 implements InterfaceC55806Rq0 {
    public final /* synthetic */ P2W A00;

    public R87(P2W p2w) {
        this.A00 = p2w;
    }

    @Override // p000X.InterfaceC55806Rq0
    public void CW1() {
        P2W p2w = this.A00;
        if (p2w.A02) {
            boolean z = p2w.A03;
            if (z || p2w.A04) {
                boolean z2 = p2w.A04;
                p2w.A04 = false;
                p2w.A03 = false;
                P2W.A01(p2w, Boolean.valueOf(z2), Boolean.valueOf(z));
            }
        }
    }

    @Override // p000X.InterfaceC55806Rq0
    public void CW2() {
    }
}
