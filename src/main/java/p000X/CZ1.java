package p000X;

/* loaded from: classes6.dex */
public final class CZ1 {
    public Integer A00;
    public Long A01;
    public Long A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZ1) {
                CZ1 cz1 = (CZ1) obj;
                if (!C24750yX.areEqual(this.A02, cz1.A02) || !C24750yX.areEqual(this.A01, cz1.A01) || !C24750yX.areEqual(this.A00, cz1.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AnonymousClass001.A00(this.A02) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BackupClientStateInfo(ebDeviceId=");
        sbA0k.append(this.A02);
        sbA0k.append(", backupId=");
        sbA0k.append(this.A01);
        sbA0k.append(", encryptionVersion=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
