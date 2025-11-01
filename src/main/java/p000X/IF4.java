package p000X;

/* loaded from: classes8.dex */
public final class IF4 extends C0JW {
    public final float A00;
    public final float A01;
    public final EnumC41571rt A02;

    public IF4(EnumC41571rt enumC41571rt, float f, float f2) {
        this.A01 = f;
        this.A00 = f2;
        this.A02 = enumC41571rt;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IF4) {
                IF4 if4 = (IF4) obj;
                if (Float.compare(0.0f, 0.0f) != 0 || Float.compare(this.A01, if4.A01) != 0 || Float.compare(this.A00, if4.A00) != 0 || this.A02 != if4.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, C18N.A01(C18N.A01(AbstractC36435HSq.A09(0.0f), this.A01), this.A00));
    }
}
