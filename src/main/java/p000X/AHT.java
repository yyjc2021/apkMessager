package p000X;

/* loaded from: classes5.dex */
public final class AHT implements InterfaceC55820RqG {
    public final float A00;
    public final int A01;
    public final int A02;

    public AHT(int i, int i2, float f) {
        this.A02 = i;
        this.A01 = i2;
        this.A00 = f;
    }

    @Override // p000X.InterfaceC55820RqG
    public boolean ANi() {
        return true;
    }

    @Override // p000X.InterfaceC55820RqG
    public C8F8 BLR() {
        return C8F8.A0c;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                AHT aht = (AHT) obj;
                if (this.A02 != aht.A02 || this.A01 != aht.A01 || this.A00 != aht.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A02 * 31) + this.A01) * 31) + ((int) this.A00);
    }
}
