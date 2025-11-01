package p000X;

/* loaded from: classes5.dex */
public final class AHS implements InterfaceC55820RqG {
    public final int A00;
    public final int A01;

    public AHS(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // p000X.InterfaceC55820RqG
    public boolean ANi() {
        return true;
    }

    @Override // p000X.InterfaceC55820RqG
    public C8F8 BLR() {
        return C8F8.A0P;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                AHS ahs = (AHS) obj;
                if (this.A00 != ahs.A00 || this.A01 != ahs.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + this.A01;
    }
}
