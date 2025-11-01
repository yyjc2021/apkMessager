package p000X;

/* loaded from: classes10.dex */
public final class PcM extends AbstractC54207QyL {
    public final String A00;
    public final String A01;
    public final String A02;

    public PcM(String str, String str2, String str3) {
        super("COMM");
        this.A01 = str;
        this.A00 = str2;
        this.A02 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PcM pcM = (PcM) obj;
                if (!AbstractC57752iI.A00(this.A00, pcM.A00) || !AbstractC57752iI.A00(this.A01, pcM.A01) || !AbstractC57752iI.A00(this.A02, pcM.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A01, 527)) + AbstractC50863Ofy.A0E(this.A02);
    }

    @Override // p000X.AbstractC54207QyL
    public String toString() {
        return AbstractC10760Rg.A15(super.A00, ": language=", this.A01, ", description=", this.A00, ", text=", this.A02);
    }
}
