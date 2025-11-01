package p000X;

/* renamed from: X.2O6, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2O6 implements U9Q {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public C2O6(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A03 = i;
        this.A02 = i2;
    }

    @Override // p000X.U9Q
    public int AiN() {
        return this.A02;
    }

    @Override // p000X.U9Q
    public int Aw8() {
        return this.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C2O6 c2o6 = (C2O6) obj;
                if (this.A01 != c2o6.A01 || this.A00 != c2o6.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.A01 + 31) * 31) + this.A00;
    }
}
