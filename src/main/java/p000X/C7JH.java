package p000X;

import java.util.List;

/* renamed from: X.7JH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JH extends C0JW {
    public int A00;
    public int A01;
    public List A02;
    public List A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7JH) {
                C7JH c7jh = (C7JH) obj;
                if (!C24750yX.areEqual(this.A02, c7jh.A02) || !C24750yX.areEqual(this.A03, c7jh.A03) || this.A04 != c7jh.A04 || this.A05 != c7jh.A05 || this.A00 != c7jh.A00 || this.A01 != c7jh.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A03, C18N.A06(this.A02)), this.A04), this.A05) + this.A00) * 31) + this.A01;
    }
}
