package p000X;

/* loaded from: classes8.dex */
public final class IF6 extends C0JW {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final float A04;

    public IF6(float f, float f2, float f3, float f4, float f5) {
        this.A00 = f;
        this.A04 = f2;
        this.A03 = f3;
        this.A02 = f4;
        this.A01 = f5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IF6) {
                IF6 if6 = (IF6) obj;
                if (Float.compare(this.A00, if6.A00) != 0 || Float.compare(this.A04, if6.A04) != 0 || Float.compare(this.A03, if6.A03) != 0 || Float.compare(this.A02, if6.A02) != 0 || Float.compare(this.A01, if6.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A00), this.A04), this.A03), this.A02), this.A01);
    }
}
