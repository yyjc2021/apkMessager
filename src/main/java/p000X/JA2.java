package p000X;

/* loaded from: classes8.dex */
public final class JA2 {
    public float A00;
    public int A01;
    public int A02;
    public int A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JA2) {
                JA2 ja2 = (JA2) obj;
                if (this.A02 != ja2.A02 || this.A01 != ja2.A01 || this.A03 != ja2.A03 || Float.compare(this.A00, ja2.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(((((this.A02 * 31) + this.A01) * 31) + this.A03) * 31, this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BodyParametricStyleParameters(thumbColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", filledTrackColor=");
        sbA0k.append(this.A01);
        sbA0k.append(", unfilledTrackColor=");
        sbA0k.append(this.A03);
        sbA0k.append(", stepSize=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
