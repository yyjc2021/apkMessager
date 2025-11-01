package p000X;

import android.os.Bundle;

/* renamed from: X.Lq2, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46093Lq2 extends C0JW {
    public static final C48454N5u A04 = new C48454N5u();
    public Bundle A00;
    public Class A01;
    public boolean A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (!(obj instanceof C46093Lq2)) {
            return false;
        }
        C46093Lq2 c46093Lq2 = (C46093Lq2) obj;
        if (C24750yX.areEqual(this.A01, c46093Lq2.A01) && this.A03 == c46093Lq2.A03 && this.A02 == c46093Lq2.A02) {
            return C48454N5u.A00(this.A00, c46093Lq2.A00, A04);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A06(this.A01), this.A03), this.A02) + AnonymousClass001.A00(this.A00);
    }
}
