package p000X;

/* renamed from: X.S3z, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56380S3z extends AbstractC57330SlU {
    public float A00;
    public float A01;
    public float A02;
    public float A03;

    public boolean equals(Object obj) {
        if (!(obj instanceof C56380S3z)) {
            return false;
        }
        C56380S3z c56380S3z = (C56380S3z) obj;
        return c56380S3z.A00 == this.A00 && c56380S3z.A01 == this.A01 && c56380S3z.A02 == this.A02 && c56380S3z.A03 == this.A03;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A00), this.A01), this.A02), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AnimationVector4D: v1 = ");
        sbA0k.append(this.A00);
        sbA0k.append(", v2 = ");
        sbA0k.append(this.A01);
        sbA0k.append(", v3 = ");
        sbA0k.append(this.A02);
        sbA0k.append(", v4 = ");
        sbA0k.append(this.A03);
        return sbA0k.toString();
    }
}
