package p000X;

/* renamed from: X.9I1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9I1 extends C0JW implements InterfaceC21875Abu {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9I1) {
                C9I1 c9i1 = (C9I1) obj;
                if (!C24750yX.areEqual(this.A01, c9i1.A01) || !C24750yX.areEqual(this.A00, c9i1.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AbstractC93734aB.A03(this.A01));
    }
}
