package p000X;

/* loaded from: classes8.dex */
public final class JA3 {
    public float A00;
    public float A01;
    public float A02;
    public int A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JA3) {
                JA3 ja3 = (JA3) obj;
                if (this.A03 != ja3.A03 || Float.compare(this.A00, ja3.A00) != 0 || Float.compare(this.A01, ja3.A01) != 0 || Float.compare(this.A02, ja3.A02) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(this.A03 * 31, this.A00), this.A01), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Shadow(color=");
        sbA0k.append(this.A03);
        sbA0k.append(", offsetX=");
        sbA0k.append(this.A00);
        sbA0k.append(", offsetY=");
        sbA0k.append(this.A01);
        sbA0k.append(", radius=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
