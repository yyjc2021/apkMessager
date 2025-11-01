package p000X;

/* renamed from: X.5rR */
/* loaded from: classes4.dex */
public final class C123395rR {
    public final float A00;
    public final C123385rQ A01;

    public C123395rR(C123385rQ c123385rQ, float f) {
        this.A01 = c123385rQ;
        this.A00 = f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C123395rR c123395rR = (C123395rR) obj;
                if (Float.compare(c123395rR.A00, this.A00) != 0 || !this.A01.equals(c123395rR.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A01);
        float f = this.A00;
        return iA06 + (f != 0.0f ? Float.floatToIntBits(f) : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PropertyAnimation{ PropertyHandle=");
        sbA0k.append(this.A01);
        sbA0k.append(", TargetValue=");
        sbA0k.append(this.A00);
        return C18O.A0n(sbA0k);
    }
}
