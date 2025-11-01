package p000X;

/* loaded from: classes5.dex */
public final class AHR implements InterfaceC55820RqG {
    public final int A00;
    public final int A01;

    public AHR(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.InterfaceC55820RqG
    public boolean ANi() {
        return true;
    }

    @Override // p000X.InterfaceC55820RqG
    public C8F8 BLR() {
        return C8F8.A0N;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                AHR ahr = (AHR) obj;
                if (this.A01 != ahr.A01 || this.A00 != ahr.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }
}
