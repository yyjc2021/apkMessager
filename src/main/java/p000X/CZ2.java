package p000X;

/* loaded from: classes6.dex */
public final class CZ2 {
    public Number A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZ2) {
                CZ2 cz2 = (CZ2) obj;
                if (!C24750yX.areEqual(this.A02, cz2.A02) || !C24750yX.areEqual(this.A01, cz2.A01) || !C24750yX.areEqual(this.A00, cz2.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, ((C18P.A05(this.A02) * 31) + AbstractC93734aB.A04(this.A01)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ValidateRecoveryCodeResponse(virtualDeviceId=");
        sbA0k.append(this.A02);
        sbA0k.append(", blobDecryptionKey=");
        sbA0k.append(this.A01);
        sbA0k.append(", status=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
