package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.9HT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HT extends C0JW {
    public Map A00;
    public final String A01;
    public final List A02;
    public final boolean A03;
    public final boolean A04;

    public C9HT(String str, List list, boolean z, boolean z2) {
        this.A04 = z;
        this.A03 = z2;
        this.A01 = str;
        this.A02 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HT) {
                C9HT c9ht = (C9HT) obj;
                if (this.A04 != c9ht.A04 || this.A03 != c9ht.A03 || !C24750yX.areEqual(this.A01, c9ht.A01) || !C24750yX.areEqual(this.A02, c9ht.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, (AbstractC56782gY.A01(AbstractC93734aB.A06(this.A04), this.A03) + C18P.A05(this.A01)) * 31);
    }
}
