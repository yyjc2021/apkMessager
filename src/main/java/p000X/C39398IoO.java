package p000X;

/* renamed from: X.IoO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39398IoO extends AbstractC40093J0h {
    public float A00;
    public float A01;
    public long A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39398IoO) {
                C39398IoO c39398IoO = (C39398IoO) obj;
                if (Float.compare(this.A01, c39398IoO.A01) != 0 || Float.compare(this.A00, c39398IoO.A00) != 0 || this.A02 != c39398IoO.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(AbstractC36435HSq.A09(this.A01), this.A00) + ((int) this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ScaleY(startValue=");
        sbA0k.append(this.A01);
        sbA0k.append(", endValue=");
        sbA0k.append(this.A00);
        sbA0k.append(", durationMs=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
