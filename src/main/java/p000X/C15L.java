package p000X;

/* renamed from: X.15L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C15L implements C15K {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    @Override // p000X.C15K
    public boolean BRd(boolean z) {
        return this.A02 < (z ? this.A00 : this.A01);
    }

    @Override // p000X.C15K
    public C15O BG2() {
        return C15O.BACK_TO_BACK;
    }

    public String toString() {
        return AnonymousClass002.A08("BackToBackRetryStrategy: attempt:%d/%d/%d, delay:%d seconds", new Object[]{Integer.valueOf(this.A02), Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A03)});
    }

    @Override // p000X.C15K
    public int BlP(boolean z) {
        if (!BRd(z)) {
            return -1;
        }
        this.A02++;
        return this.A03;
    }
}
