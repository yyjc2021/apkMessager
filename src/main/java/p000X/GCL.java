package p000X;

/* loaded from: classes7.dex */
public final class GCL {
    public final int A00;
    public final FND A01;

    public GCL(FND fnd, int i) {
        this.A00 = i;
        this.A01 = fnd;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GCL) {
                GCL gcl = (GCL) obj;
                if (this.A00 != gcl.A00 || this.A01 != gcl.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00 + 31;
        return (i * 31) + AbstractC165647oU.A08(this.A01);
    }
}
