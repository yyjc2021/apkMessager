package p000X;

/* renamed from: X.0eD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14810eD {
    public long A00 = 0;
    public long A02 = 0;
    public long A01 = 0;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C14810eD c14810eD = (C14810eD) obj;
                if (this.A00 != c14810eD.A00 || this.A02 != c14810eD.A02 || this.A01 != c14810eD.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A01, AnonymousClass002.A01(this.A02, AnonymousClass002.A00(this.A00)));
    }
}
