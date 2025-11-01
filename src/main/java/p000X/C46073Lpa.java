package p000X;

import java.util.Set;

/* renamed from: X.Lpa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46073Lpa extends C0JW {
    public long A00;
    public C46074Lpb A01;
    public Set A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46073Lpa) {
                C46073Lpa c46073Lpa = (C46073Lpa) obj;
                if (!C24750yX.areEqual(this.A01, c46073Lpa.A01) || !C24750yX.areEqual(this.A02, c46073Lpa.A02) || this.A00 != c46073Lpa.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, C18N.A06(this.A01)) + C18O.A00(this.A00);
    }
}
