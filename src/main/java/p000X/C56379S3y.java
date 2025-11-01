package p000X;

/* renamed from: X.S3y, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56379S3y extends AbstractC57330SlU {
    public float A00;
    public float A01;
    public float A02;

    public boolean equals(Object obj) {
        if (!(obj instanceof C56379S3y)) {
            return false;
        }
        C56379S3y c56379S3y = (C56379S3y) obj;
        return c56379S3y.A00 == this.A00 && c56379S3y.A01 == this.A01 && c56379S3y.A02 == this.A02;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(AbstractC36435HSq.A09(this.A00), this.A01), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AnimationVector3D: v1 = ");
        sbA0k.append(this.A00);
        sbA0k.append(", v2 = ");
        sbA0k.append(this.A01);
        sbA0k.append(", v3 = ");
        sbA0k.append(this.A02);
        return sbA0k.toString();
    }
}
