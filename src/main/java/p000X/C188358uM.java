package p000X;

/* renamed from: X.8uM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188358uM {
    public final int A00;
    public final int A01;

    public C188358uM(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C188358uM) {
                C188358uM c188358uM = (C188358uM) obj;
                if (this.A00 != c188358uM.A00 || this.A01 != c188358uM.A01) {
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
