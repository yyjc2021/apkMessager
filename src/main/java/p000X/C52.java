package p000X;

/* loaded from: classes6.dex */
public final class C52 extends AbstractC26044CPn {
    public final EnumC34131dQ A00;
    public final U9Q A01;

    public C52(EnumC34131dQ enumC34131dQ, U9Q u9q) {
        C24750yX.A0G(u9q, 2);
        this.A00 = enumC34131dQ;
        this.A01 = u9q;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52) {
                C52 c52 = (C52) obj;
                if (this.A00 != c52.A00 || !C24750yX.areEqual(this.A01, c52.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }
}
