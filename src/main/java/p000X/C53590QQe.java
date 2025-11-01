package p000X;

import com.facebook.wearable.airshield.security.Hash;

/* renamed from: X.QQe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53590QQe {
    public Hash A01 = null;
    public Hash A00 = null;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53590QQe) {
                C53590QQe c53590QQe = (C53590QQe) obj;
                if (!C24750yX.areEqual(this.A01, c53590QQe.A01) || !C24750yX.areEqual(this.A00, c53590QQe.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A01) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PendingEncryptionValues(txChallenge=");
        sbA0k.append(this.A01);
        sbA0k.append(", rxChallenge=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
