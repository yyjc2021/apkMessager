package p000X;

/* renamed from: X.NrD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49598NrD implements OWV {
    public final /* synthetic */ OWV A00;
    public final /* synthetic */ N3H A01;

    public C49598NrD(OWV owv, N3H n3h) {
        this.A01 = n3h;
        this.A00 = owv;
    }

    @Override // p000X.OWV
    public void CDD() {
        N3H n3h = this.A01;
        if (n3h.A04 != null) {
            n3h.A00();
            this.A00.CDD();
        }
    }

    @Override // p000X.OWV
    public void CDE() {
        N3H n3h = this.A01;
        if (n3h.A04 != null) {
            n3h.A00();
            this.A00.CDE();
        }
    }
}
