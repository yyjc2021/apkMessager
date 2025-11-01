package p000X;

/* renamed from: X.431, reason: invalid class name */
/* loaded from: classes3.dex */
public final class AnonymousClass431 {
    public final int A00;
    public final int A01;

    public AnonymousClass431(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.fresco.urimod.Dimensions");
                AnonymousClass431 anonymousClass431 = (AnonymousClass431) obj;
                if (this.A01 != anonymousClass431.A01 || this.A00 != anonymousClass431.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0A('x', this.A01, this.A00);
    }
}
