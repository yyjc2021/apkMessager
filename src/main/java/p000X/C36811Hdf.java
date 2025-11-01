package p000X;

/* renamed from: X.Hdf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36811Hdf extends AbstractC40087J0b {
    public final Object A00;
    public final String A01;

    public C36811Hdf(String str, Object obj) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(obj, 2);
        this.A01 = str;
        this.A00 = obj;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36811Hdf) {
                C36811Hdf c36811Hdf = (C36811Hdf) obj;
                if (!C24750yX.areEqual(this.A01, c36811Hdf.A01) || !C24750yX.areEqual(this.A00, c36811Hdf.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SnapshotUpdate(dataModuleType=");
        sbA0k.append(this.A01);
        sbA0k.append(", snapshot=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
