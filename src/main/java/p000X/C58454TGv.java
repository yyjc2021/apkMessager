package p000X;

/* renamed from: X.TGv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58454TGv {
    public final float A00;
    public final float A01;

    public C58454TGv(float f, float f2) {
        this.A00 = f;
        this.A01 = f2;
    }

    public final float[] A00() {
        float f = this.A00;
        float f2 = this.A01;
        return new float[]{f / f2, 1.0f, ((1.0f - f) - f2) / f2};
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58454TGv) {
                C58454TGv c58454TGv = (C58454TGv) obj;
                if (Float.compare(this.A00, c58454TGv.A00) != 0 || Float.compare(this.A01, c58454TGv.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(AbstractC36435HSq.A09(this.A00), this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A0d("WhitePoint(x=", ", y=", ')', this.A00, this.A01);
    }
}
