package p000X;

/* loaded from: classes6.dex */
public final class CYy {
    public int A00;
    public long A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CYy) {
                CYy cYy = (CYy) obj;
                if (this.A00 != cYy.A00 || this.A01 != cYy.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + C18O.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiBotMessageWordStop(index=");
        sbA0k.append(this.A00);
        sbA0k.append(", timeDelay=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
