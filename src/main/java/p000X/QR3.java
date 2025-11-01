package p000X;

/* loaded from: classes10.dex */
public final class QR3 {
    public float A03 = 1.0f;
    public float A02 = 0.0f;
    public float A00 = 0.0f;
    public float A01 = 0.0f;
    public boolean A04 = false;
    public boolean A05 = false;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof QR3) {
                QR3 qr3 = (QR3) obj;
                if (Float.compare(this.A03, qr3.A03) != 0 || Float.compare(this.A02, qr3.A02) != 0 || Float.compare(this.A00, qr3.A00) != 0 || Float.compare(this.A01, qr3.A01) != 0 || this.A04 != qr3.A04 || this.A05 != qr3.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(C18N.A01(C18N.A01(C18N.A01(Float.floatToIntBits(this.A03) * 31, this.A02), this.A00), this.A01), this.A04) + AbstractC56782gY.A02(this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Transformation(scale=");
        sbA0k.append(this.A03);
        sbA0k.append(", rotationDegrees=");
        sbA0k.append(this.A02);
        sbA0k.append(", posX=");
        sbA0k.append(this.A00);
        sbA0k.append(", posY=");
        sbA0k.append(this.A01);
        sbA0k.append(", flipX=");
        sbA0k.append(this.A04);
        sbA0k.append(", flipY=");
        return AbstractC36440HSv.A0i(sbA0k, this.A05);
    }
}
