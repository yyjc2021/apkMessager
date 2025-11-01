package p000X;

/* renamed from: X.4t2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C103684t2 {
    public final int A00;
    public final int A01;
    public final String A02;

    public C103684t2(String str, int i, int i2) {
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A00 = i;
        this.A01 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C103684t2) {
                C103684t2 c103684t2 = (C103684t2) obj;
                if (!C24750yX.areEqual(this.A02, c103684t2.A02) || this.A00 != c103684t2.A00 || this.A01 != c103684t2.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A03(this.A02) + this.A00) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SystemIdInfo(workSpecId=");
        sbA0k.append(this.A02);
        sbA0k.append(", generation=");
        sbA0k.append(this.A00);
        sbA0k.append(", systemId=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
