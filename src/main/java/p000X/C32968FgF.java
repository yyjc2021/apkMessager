package p000X;

/* renamed from: X.FgF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32968FgF {
    public String A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32968FgF) {
                C32968FgF c32968FgF = (C32968FgF) obj;
                if (this.A01 != c32968FgF.A01 || !C24750yX.areEqual(this.A00, c32968FgF.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A05(this.A01));
    }
}
