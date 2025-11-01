package p000X;

/* renamed from: X.FAn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32311FAn extends AbstractC32580FQe {
    public C31727ErS A00;
    public C31740Erf A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32311FAn) {
                C32311FAn c32311FAn = (C32311FAn) obj;
                if (!C24750yX.areEqual(this.A01, c32311FAn.A01) || !C24750yX.areEqual(this.A00, c32311FAn.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + AnonymousClass001.A00(this.A00);
    }
}
