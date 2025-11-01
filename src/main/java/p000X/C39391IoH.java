package p000X;

/* renamed from: X.IoH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39391IoH extends AbstractC40091J0f {
    public float A00;
    public float A01;
    public int A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39391IoH) {
                C39391IoH c39391IoH = (C39391IoH) obj;
                if (Float.compare(this.A01, c39391IoH.A01) != 0 || this.A02 != c39391IoH.A02 || Float.compare(this.A00, c39391IoH.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B((AbstractC36435HSq.A09(this.A01) + this.A02) * 31, this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CardWithBorders(cornerRadius=");
        sbA0k.append(this.A01);
        sbA0k.append(", borderColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", borderWidth=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
