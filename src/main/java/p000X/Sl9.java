package p000X;

/* loaded from: classes11.dex */
public final class Sl9 {
    public int A00;
    public int A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Sl9) {
                Sl9 sl9 = (Sl9) obj;
                if (this.A01 != sl9.A01 || this.A00 != sl9.A00 || this.A02 != sl9.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(((this.A01 * 31) + this.A00) * 31, this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BidiRun(start=");
        sbA0k.append(this.A01);
        sbA0k.append(", end=");
        sbA0k.append(this.A00);
        sbA0k.append(", isRtl=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
