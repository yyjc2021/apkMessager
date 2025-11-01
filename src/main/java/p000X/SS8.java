package p000X;

/* loaded from: classes11.dex */
public final class SS8 extends AbstractC57055Sd1 {
    public int A00;
    public String A01;
    public boolean A02;

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC57055Sd1) {
                SS8 ss8 = (SS8) ((AbstractC57055Sd1) obj);
                if (!this.A01.equals(ss8.A01) || this.A02 != ss8.A02 || this.A00 != ss8.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.A01.hashCode() ^ 1000003) * 1000003) ^ (true != this.A02 ? 1237 : 1231)) * 1000003) ^ this.A00;
    }

    public final String toString() {
        return C18O.A0n(AbstractC56226RyZ.A0g(this.A01, this.A00, this.A02));
    }
}
