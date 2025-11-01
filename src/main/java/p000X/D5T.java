package p000X;

/* loaded from: classes6.dex */
public final class D5T {
    public final String A00;
    public final String A01;
    public final boolean A02;

    public D5T(String str, String str2, boolean z) {
        this.A01 = str;
        this.A00 = str2;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof D5T) {
                D5T d5t = (D5T) obj;
                if (!C24750yX.areEqual(this.A01, d5t.A01) || !C24750yX.areEqual(this.A00, d5t.A00) || this.A02 != d5t.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(((C18P.A05(this.A01) * 31) + AbstractC93734aB.A04(this.A00)) * 31, this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiBotStreamingResponse(streamingId=");
        sbA0k.append(this.A01);
        sbA0k.append(", promptText=");
        sbA0k.append(this.A00);
        sbA0k.append(", isStreaming=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }

    public D5T() {
        this(null, null, false);
    }
}
