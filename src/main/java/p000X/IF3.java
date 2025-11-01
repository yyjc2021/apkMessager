package p000X;

/* loaded from: classes8.dex */
public final class IF3 extends C0JW {
    public final float A00;
    public final Object A01;
    public final Object A02;

    public IF3(Object obj, Object obj2, float f) {
        this.A00 = f;
        this.A01 = obj;
        this.A02 = obj2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IF3) {
                IF3 if3 = (IF3) obj;
                if (Float.compare(this.A00, if3.A00) != 0 || !C24750yX.areEqual(this.A01, if3.A01) || !C24750yX.areEqual(this.A02, if3.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC36435HSq.A09(this.A00) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A02);
    }
}
