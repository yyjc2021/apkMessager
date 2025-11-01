package p000X;

/* renamed from: X.6Cm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130586Cm {
    public final boolean A00;
    public final long A01;

    public C130586Cm(boolean z, long j) {
        this.A00 = z;
        this.A01 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C130586Cm) {
                C130586Cm c130586Cm = (C130586Cm) obj;
                if (this.A00 != c130586Cm.A00 || this.A01 != c130586Cm.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A05(this.A00), this.A01);
    }
}
