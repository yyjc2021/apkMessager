package p000X;

/* renamed from: X.PuX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52852PuX {
    public long A00;
    public long A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52852PuX) {
                C52852PuX c52852PuX = (C52852PuX) obj;
                if (this.A00 != c52852PuX.A00 || this.A01 != c52852PuX.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A00;
        return AnonymousClass002.A02(this.A01, ((int) (j ^ (j >>> 32))) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LinkSetupConfig(encryptTimeoutMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", setLinkTimeoutMs=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
