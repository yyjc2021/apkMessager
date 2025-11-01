package p000X;

/* renamed from: X.Ptw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52818Ptw {
    public int A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C52818Ptw c52818Ptw = (C52818Ptw) obj;
                if (this.A00 != c52818Ptw.A00 || this.A01 != c52818Ptw.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + (this.A01 ? 1 : 0);
    }
}
