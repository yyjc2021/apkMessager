package p000X;

/* renamed from: X.Cy3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27584Cy3 {
    public final int A00;
    public final int A01;

    public C27584Cy3(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C27584Cy3) {
                C27584Cy3 c27584Cy3 = (C27584Cy3) obj;
                if (this.A00 != c27584Cy3.A00 || this.A01 != c27584Cy3.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.A00 + 31) * 31) + this.A01;
    }
}
