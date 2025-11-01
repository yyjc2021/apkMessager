package p000X;

/* loaded from: classes10.dex */
public final class QQr {
    public float A03 = 1.0f;
    public float A02 = 0.0f;
    public float A00 = 0.0f;
    public float A01 = 0.0f;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof QQr) {
                QQr qQr = (QQr) obj;
                if (Float.compare(this.A03, qQr.A03) != 0 || Float.compare(this.A02, qQr.A02) != 0 || Float.compare(this.A00, qQr.A00) != 0 || Float.compare(this.A01, qQr.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(C18N.A01(Float.floatToIntBits(this.A03) * 31, this.A02), this.A00) + Float.floatToIntBits(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Crop(scale=");
        sbA0k.append(this.A03);
        sbA0k.append(", rotationDegrees=");
        sbA0k.append(this.A02);
        sbA0k.append(", posX=");
        sbA0k.append(this.A00);
        sbA0k.append(", posY=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
