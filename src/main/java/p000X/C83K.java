package p000X;

/* renamed from: X.83K, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C83K {
    public final EnumC34131dQ A00;
    public final U9Q A01;
    public final U9Q A02;

    public C83K(EnumC34131dQ enumC34131dQ, U9Q u9q, U9Q u9q2) {
        this.A01 = u9q;
        this.A00 = enumC34131dQ;
        this.A02 = u9q2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C83K) {
                C83K c83k = (C83K) obj;
                if (!C24750yX.areEqual(this.A01, c83k.A01) || this.A00 != c83k.A00 || !C24750yX.areEqual(this.A02, c83k.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A03(this.A01) * 31) + AbstractC165647oU.A08(this.A00));
    }
}
