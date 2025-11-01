package p000X;

/* loaded from: classes9.dex */
public final class Lr7 extends C0JW implements ORT {
    public SY2 A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Lr7) {
                Lr7 lr7 = (Lr7) obj;
                if (this.A00 != lr7.A00 || !C24750yX.areEqual(this.A01, lr7.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, C18N.A06(this.A00));
    }
}
