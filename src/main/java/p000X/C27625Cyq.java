package p000X;

/* renamed from: X.Cyq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27625Cyq {
    public final String A00;
    public final boolean A01;

    public C27625Cyq(boolean z, String str) {
        this.A01 = z;
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C27625Cyq) {
                C27625Cyq c27625Cyq = (C27625Cyq) obj;
                if (this.A01 != c27625Cyq.A01 || !C24750yX.areEqual(this.A00, c27625Cyq.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A01) + C18P.A05(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IsMetaOwnedBackupResponse(isMetaOwnedBackup=");
        sbA0k.append(this.A01);
        sbA0k.append(", recoveryCode=");
        return AbstractC22360AkL.A0t(this.A00, sbA0k);
    }
}
