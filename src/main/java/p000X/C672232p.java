package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.32p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C672232p extends C0JW {
    public Exception A00;
    public final int A01;
    public final EnumC60882pR A02;
    public final String A03;
    public final String A04;
    public final Set A05;

    @NeverInline
    public C672232p(EnumC60882pR enumC60882pR, String str, String str2, Set set, int i) {
        C18P.A1I(enumC60882pR, set);
        this.A02 = enumC60882pR;
        this.A05 = set;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C672232p) {
                C672232p c672232p = (C672232p) obj;
                if (this.A02 != c672232p.A02 || !C24750yX.areEqual(this.A05, c672232p.A05) || !C24750yX.areEqual(this.A03, c672232p.A03) || !C24750yX.areEqual(this.A04, c672232p.A04) || this.A01 != c672232p.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (AnonymousClass002.A03(this.A05, C18N.A06(this.A02)) + C18P.A05(this.A03)) * 31;
        String str = this.A04;
        return ((iA03 + (str != null ? str.hashCode() : 0)) * 31) + this.A01;
    }
}
