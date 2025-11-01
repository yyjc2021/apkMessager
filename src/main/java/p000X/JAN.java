package p000X;

/* loaded from: classes8.dex */
public final class JAN {
    public long A00;
    public long A01;
    public long A02;
    public long A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAN) {
                JAN jan = (JAN) obj;
                if (this.A02 != jan.A02 || this.A03 != jan.A03 || this.A00 != jan.A00 || this.A01 != jan.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.A00, AnonymousClass002.A01(this.A03, AnonymousClass002.A00(this.A02)));
        long j = this.A01;
        return iA01 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CornerRadiusShape(topLeft=");
        AbstractC36439HSu.A0t(this.A02, sbA0k);
        sbA0k.append(", topRight=");
        AbstractC36439HSu.A0t(this.A03, sbA0k);
        sbA0k.append(", bottomLeft=");
        AbstractC36439HSu.A0t(this.A00, sbA0k);
        sbA0k.append(", bottomRight=");
        return AnonymousClass001.A0a(C2H6.A04(this.A01), sbA0k);
    }
}
