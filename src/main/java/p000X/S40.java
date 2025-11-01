package p000X;

/* loaded from: classes11.dex */
public final class S40 extends AbstractC57330SlU {
    public float A00;

    public static S40 A00(float f) {
        S40 s40 = new S40();
        s40.A00 = f;
        return s40;
    }

    public boolean equals(Object obj) {
        return (obj instanceof S40) && ((S40) obj).A00 == this.A00;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0U("AnimationVector1D: value = ", this.A00);
    }
}
