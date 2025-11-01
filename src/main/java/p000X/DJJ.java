package p000X;

/* loaded from: classes6.dex */
public final class DJJ implements C4If {
    public final /* synthetic */ C27615Cyf A00;

    public DJJ(C27615Cyf c27615Cyf) {
        this.A00 = c27615Cyf;
    }

    @Override // p000X.C4If
    public void C9F() {
    }

    @Override // p000X.C4If
    public void CCO(boolean z) {
        Object value;
        BSS bss;
        C0WC c0wc = this.A00.A08;
        do {
            value = c0wc.getValue();
            bss = (BSS) value;
        } while (!BSS.A01(bss, value, c0wc, bss.A03, false));
    }

    @Override // p000X.C4If
    public void CCd(boolean z) {
        Object value;
        BSS bss;
        C0WC c0wc = this.A00.A08;
        do {
            value = c0wc.getValue();
            bss = (BSS) value;
        } while (!BSS.A01(bss, value, c0wc, bss.A03, true));
    }

    @Override // p000X.C4If
    public void CCm(boolean z) {
        Object value;
        BSS bss;
        C0WC c0wc = this.A00.A08;
        do {
            value = c0wc.getValue();
            bss = (BSS) value;
        } while (!BSS.A01(bss, value, c0wc, bss.A03, false));
    }
}
