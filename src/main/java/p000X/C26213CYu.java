package p000X;

/* renamed from: X.CYu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26213CYu {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C26213CYu) {
                C26213CYu c26213CYu = (C26213CYu) obj;
                if (!C24750yX.areEqual(this.A01, c26213CYu.A01) || !C24750yX.areEqual(this.A00, c26213CYu.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        return AbstractC10760Rg.A0y("NaiveParseRecoveryCodeResponse(virtualDeviceId=", this.A01, ", blobDecryptionKey=", this.A00, ')');
    }
}
