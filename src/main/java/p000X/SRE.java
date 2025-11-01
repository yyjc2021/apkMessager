package p000X;

import java.util.Set;

/* loaded from: classes11.dex */
public final class SRE extends AbstractC56861SZd {
    public long A00;
    public long A01;
    public Set A02;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC56861SZd) {
                SRE sre = (SRE) ((AbstractC56861SZd) obj);
                if (this.A00 != sre.A00 || this.A01 != sre.A01 || !this.A02.equals(sre.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((1000003 ^ ((int) this.A00)) * 1000003) ^ ((int) this.A01)) * 1000003) ^ this.A02.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ConfigValue{delta=");
        sbA0k.append(this.A00);
        sbA0k.append(", maxAllowedDelay=");
        sbA0k.append(this.A01);
        sbA0k.append(", flags=");
        return AbstractC165637oT.A0v(this.A02, sbA0k);
    }
}
