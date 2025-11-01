package p000X;

/* renamed from: X.S3x, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56378S3x extends AbstractC57330SlU {
    public float A00;
    public float A01;

    public boolean equals(Object obj) {
        if (!(obj instanceof C56378S3x)) {
            return false;
        }
        C56378S3x c56378S3x = (C56378S3x) obj;
        return c56378S3x.A00 == this.A00 && c56378S3x.A01 == this.A01;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(AbstractC36435HSq.A09(this.A00), this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AnimationVector2D: v1 = ");
        sbA0k.append(this.A00);
        sbA0k.append(", v2 = ");
        sbA0k.append(this.A01);
        return sbA0k.toString();
    }
}
