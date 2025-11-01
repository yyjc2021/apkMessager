package p000X;

/* loaded from: classes6.dex */
public final class CFa extends AbstractC26056CPz {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CFa) {
                CFa cFa = (CFa) obj;
                if (this.A01 != cFa.A01 || this.A00 != cFa.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }
}
