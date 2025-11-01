package p000X;

/* renamed from: X.9hI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201499hI {
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C201499hI) {
                C201499hI c201499hI = (C201499hI) obj;
                if (!C24750yX.areEqual(this.A00, c201499hI.A00) || !C24750yX.areEqual(this.A01, c201499hI.A01) || !C24750yX.areEqual(this.A02, c201499hI.A02) || !C24750yX.areEqual(this.A03, c201499hI.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }
}
