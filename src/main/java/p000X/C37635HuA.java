package p000X;

import android.net.Uri;

/* renamed from: X.HuA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37635HuA extends J0E {
    public Uri A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C37635HuA) {
                C37635HuA c37635HuA = (C37635HuA) obj;
                if (!C24750yX.areEqual(this.A00, c37635HuA.A00) || !C24750yX.areEqual(this.A01, c37635HuA.A01) || this.A04 != c37635HuA.A04 || this.A03 != c37635HuA.A03 || this.A02 != c37635HuA.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01((C18N.A06(this.A00) + C18P.A05(this.A01)) * 31, this.A04), this.A03), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PhotoDataItem(photoUri=");
        sbA0k.append(this.A00);
        sbA0k.append(", obfuscatedUri=");
        sbA0k.append(this.A01);
        sbA0k.append(", isSelected=");
        sbA0k.append(this.A04);
        sbA0k.append(", isLoading=");
        sbA0k.append(this.A03);
        sbA0k.append(", isDisabled=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
