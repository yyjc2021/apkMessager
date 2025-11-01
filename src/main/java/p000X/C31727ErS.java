package p000X;

/* renamed from: X.ErS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31727ErS extends C0JW {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31727ErS) {
                C31727ErS c31727ErS = (C31727ErS) obj;
                if (!C24750yX.areEqual(this.A01, c31727ErS.A01) || !C24750yX.areEqual(this.A00, c31727ErS.A00)) {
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
