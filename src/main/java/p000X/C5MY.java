package p000X;

/* renamed from: X.5MY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5MY implements InterfaceC56200Ry1 {
    public int A00;
    public C5MX A01;
    public InterfaceC56221RyP A02;
    public C111835Ma A03;
    public long A04;
    public boolean A05;

    @Override // p000X.InterfaceC56200Ry1
    public long Ckm(C5MX c5mx, long j) {
        C111835Ma c111835Ma;
        C111835Ma c111835Ma2;
        if (j < 0) {
            throw AbstractC93754aD.A0k("byteCount < 0: ", j);
        }
        if (this.A05) {
            throw AnonymousClass001.A0P("closed");
        }
        C111835Ma c111835Ma3 = this.A03;
        if (c111835Ma3 != null && (c111835Ma3 != (c111835Ma2 = this.A01.A01) || this.A00 != c111835Ma2.A01)) {
            throw AnonymousClass001.A0P("Peek source is invalid because upstream source was used");
        }
        if (j == 0) {
            return 0L;
        }
        if (!this.A02.Cr7(this.A04 + 1)) {
            return -1L;
        }
        if (this.A03 == null && (c111835Ma = this.A01.A01) != null) {
            this.A03 = c111835Ma;
            this.A00 = c111835Ma.A01;
        }
        C5MX c5mx2 = this.A01;
        long j2 = c5mx2.A00;
        long j3 = this.A04;
        long jMin = Math.min(j, j2 - j3);
        c5mx2.A0H(c5mx, j3, jMin);
        this.A04 += jMin;
        return jMin;
    }

    @Override // p000X.InterfaceC56200Ry1
    public C5MT DEx() {
        return this.A02.DEx();
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A05 = true;
    }
}
