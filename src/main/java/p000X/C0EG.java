package p000X;

import java.util.List;

/* renamed from: X.0EG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0EG {
    public final List A00;
    public final boolean A01;
    public final boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0EG) {
                C0EG c0eg = (C0EG) obj;
                if (!C24750yX.areEqual(this.A00, c0eg.A00) || this.A01 != c0eg.A01 || this.A02 != c0eg.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A00.hashCode() * 31) + (this.A01 ? 1231 : 1237)) * 31) + (this.A02 ? 1231 : 1237);
    }

    public C0EG(List list, boolean z, boolean z2) {
        this.A00 = list;
        this.A01 = z;
        this.A02 = z2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SigningInfoCompat(signatures=");
        sbA0k.append(this.A00);
        sbA0k.append(", hasMultipleSigners=");
        sbA0k.append(this.A01);
        sbA0k.append(", hasPastSigningCertificates=");
        sbA0k.append(this.A02);
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
