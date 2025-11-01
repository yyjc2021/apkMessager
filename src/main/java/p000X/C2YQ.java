package p000X;

/* renamed from: X.2YQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2YQ extends C0JW {
    public final boolean A00;
    public final String A01;

    public C2YQ(boolean z, String str) {
        C24750yX.A0G(str, 2);
        this.A00 = z;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2YQ) {
                C2YQ c2yq = (C2YQ) obj;
                if (this.A00 != c2yq.A00 || !C24750yX.areEqual(this.A01, c2yq.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC56782gY.A02(this.A00) * 31) + this.A01.hashCode();
    }
}
