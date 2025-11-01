package p000X;

/* renamed from: X.SRu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56691SRu extends AbstractC56862SZg {
    public int A00;
    public String A01;
    public boolean A02;

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC56862SZg) {
                C56691SRu c56691SRu = (C56691SRu) ((AbstractC56862SZg) obj);
                if (!this.A01.equals(c56691SRu.A01) || this.A02 != c56691SRu.A02 || this.A00 != c56691SRu.A00) {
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
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MLKitLoggingOptions{libraryName=");
        sbA0k.append(this.A01);
        sbA0k.append(", enableFirelog=");
        sbA0k.append(this.A02);
        sbA0k.append(", firelogEventType=");
        sbA0k.append(this.A00);
        return C18O.A0n(sbA0k);
    }
}
