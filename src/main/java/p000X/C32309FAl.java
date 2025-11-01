package p000X;

/* renamed from: X.FAl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32309FAl extends AbstractC32579FQd {
    public long A00;
    public C31727ErS A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32309FAl) {
                C32309FAl c32309FAl = (C32309FAl) obj;
                if (this.A00 != c32309FAl.A00 || !C24750yX.areEqual(this.A01, c32309FAl.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC22358AkJ.A03(this.A00) + AnonymousClass001.A00(this.A01);
    }
}
