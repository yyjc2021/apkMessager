package p000X;

/* renamed from: X.6sS */
/* loaded from: classes4.dex */
public final class C146366sS implements InterfaceC30135E9v {
    public C1513172d A00;

    @Override // p000X.InterfaceC30135E9v
    public boolean AGj() {
        C1513172d c1513172d = this.A00;
        if (c1513172d == null) {
            return false;
        }
        C1513272e c1513272e = c1513172d.A03;
        if (c1513272e.A08) {
            return false;
        }
        c1513272e.A0V(true);
        return true;
    }

    @Override // p000X.InterfaceC30135E9v
    public void ASp() {
        C1513172d c1513172d = this.A00;
        if (c1513172d != null) {
            C1513272e c1513272e = c1513172d.A03;
            if (c1513272e.A08) {
                c1513272e.A0V(false);
            }
        }
    }
}
