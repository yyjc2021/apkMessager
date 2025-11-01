package p000X;

/* renamed from: X.6Ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130996Ei extends C0JW {
    public String A00;
    public String A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C130996Ei) {
                C130996Ei c130996Ei = (C130996Ei) obj;
                if (!C24750yX.areEqual(this.A00, c130996Ei.A00) || !C24750yX.areEqual(this.A01, c130996Ei.A01) || this.A02 != c130996Ei.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(((C18P.A05(this.A00) * 31) + AbstractC93734aB.A04(this.A01)) * 31, this.A02);
    }
}
