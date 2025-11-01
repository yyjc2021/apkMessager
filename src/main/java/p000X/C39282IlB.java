package p000X;

/* renamed from: X.IlB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39282IlB extends J0Y {
    public int A00;
    public C22641Ap3 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39282IlB) {
                C39282IlB c39282IlB = (C39282IlB) obj;
                if (!C24750yX.areEqual(this.A01, c39282IlB.A01) || this.A00 != c39282IlB.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + this.A00;
    }
}
