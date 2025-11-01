package p000X;

/* renamed from: X.CYr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26210CYr {
    public Long A00;
    public Long A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C26210CYr) {
                C26210CYr c26210CYr = (C26210CYr) obj;
                if (!C24750yX.areEqual(this.A00, c26210CYr.A00) || !C24750yX.areEqual(this.A01, c26210CYr.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BackupMetadata(creationTimeMillis=");
        sbA0k.append(this.A00);
        sbA0k.append(", lastSyncTimeMillis=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
