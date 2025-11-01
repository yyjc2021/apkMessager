package p000X;

/* renamed from: X.Rib */
/* loaded from: classes10.dex */
public final class C55481Rib extends AbstractC55483Rid {
    public boolean A00;
    public final /* synthetic */ C55117RaY A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55481Rib(C55117RaY c55117RaY) {
        super(c55117RaY);
        this.A01 = c55117RaY;
    }

    @Override // p000X.AbstractC55483Rid, p000X.InterfaceC56200Ry1
    public long Ckm(C5MX c5mx, long j) {
        if (j < 0) {
            throw AbstractC93754aD.A0k("byteCount < 0: ", j);
        }
        if (super.A00) {
            throw AbstractC50865Og0.A0j();
        }
        if (!this.A00) {
            long jCkm = super.Ckm(c5mx, j);
            if (jCkm != -1) {
                return jCkm;
            }
            this.A00 = true;
            A00();
        }
        return -1L;
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (super.A00) {
            return;
        }
        if (!this.A00) {
            A00();
        }
        super.A00 = true;
    }
}
