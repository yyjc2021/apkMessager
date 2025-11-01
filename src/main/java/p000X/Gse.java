package p000X;

/* loaded from: classes7.dex */
public final class Gse implements HPR {
    public final /* synthetic */ EW4 A00;

    public Gse(EW4 ew4) {
        this.A00 = ew4;
    }

    @Override // p000X.HPR
    public void BST() {
        HPR hpr = this.A00.A0I;
        if (hpr != null) {
            hpr.BST();
        }
    }

    @Override // p000X.HPR
    public void close() {
        EW4.A06(this.A00);
    }
}
