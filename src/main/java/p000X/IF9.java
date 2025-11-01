package p000X;

/* loaded from: classes8.dex */
public final class IF9 extends C0JW {
    public static final IF9 A04 = new IF9(0.0f, 0.0f, 0.0f, 0.0f);
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;

    public IF9(float f, float f2, float f3, float f4) {
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = f4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IF9) {
                IF9 if9 = (IF9) obj;
                if (Float.compare(this.A00, if9.A00) != 0 || Float.compare(this.A01, if9.A01) != 0 || Float.compare(this.A02, if9.A02) != 0 || Float.compare(this.A03, if9.A03) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A00), this.A01), this.A02), this.A03);
    }
}
