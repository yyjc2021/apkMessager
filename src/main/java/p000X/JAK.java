package p000X;

/* loaded from: classes8.dex */
public final class JAK {
    public float A00;
    public float A01;
    public float A02;
    public float A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAK) {
                JAK jak = (JAK) obj;
                if (Float.compare(this.A02, jak.A02) != 0 || Float.compare(this.A03, jak.A03) != 0 || Float.compare(this.A00, jak.A00) != 0 || Float.compare(this.A01, jak.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A02), this.A03), this.A00), this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIMediaGridItemRoundingOptions(topLeftRadius=");
        sbA0k.append(this.A02);
        sbA0k.append(", topRightRadius=");
        sbA0k.append(this.A03);
        sbA0k.append(", bottomLeftRadius=");
        sbA0k.append(this.A00);
        sbA0k.append(", bottomRightRadius=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
