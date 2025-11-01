package p000X;

import java.util.Arrays;

/* renamed from: X.0gk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16260gk {
    public String A00;
    public byte[] A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C16260gk) {
                C16260gk c16260gk = (C16260gk) obj;
                if (!C24750yX.areEqual(this.A00, c16260gk.A00) || !C24750yX.areEqual(this.A01, c16260gk.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00.hashCode() * 31) + Arrays.hashCode(this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A0y("BackupDataFeatureEntry(feature=", this.A00, ", backupData=", Arrays.toString(this.A01), ')');
    }
}
