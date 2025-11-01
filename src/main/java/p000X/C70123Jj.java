package p000X;

/* renamed from: X.3Jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70123Jj {
    public final long A00;
    public final String A01;

    public C70123Jj(String str, long j) {
        this.A01 = str;
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70123Jj) {
                C70123Jj c70123Jj = (C70123Jj) obj;
                if (!C24750yX.areEqual(this.A01, c70123Jj.A01) || this.A00 != c70123Jj.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A03(this.A01), this.A00);
    }
}
