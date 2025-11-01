package p000X;

/* loaded from: classes5.dex */
public final class ADS implements InterfaceC21880Abz {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ADS) {
                ADS ads = (ADS) obj;
                if (this.A00 != ads.A00 || this.A01 != ads.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.A00 + 31) * 31) + this.A01;
    }
}
