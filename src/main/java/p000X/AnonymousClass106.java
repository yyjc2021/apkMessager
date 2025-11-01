package p000X;

import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.106, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass106 implements Comparable {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                AnonymousClass106 anonymousClass106 = (AnonymousClass106) obj;
                String str = this.A02;
                String str2 = anonymousClass106.A02;
                if (str != null ? str.equals(str2) : str2 == null) {
                    if (C24750yX.areEqual(this.A03, anonymousClass106.A03) && C24750yX.areEqual(this.A01, anonymousClass106.A01)) {
                        String str3 = this.A00;
                        String str4 = anonymousClass106.A00;
                        if (str3 == null) {
                            if (str4 == null) {
                            }
                        } else if (str3.equals(str4)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        AnonymousClass106 anonymousClass106 = (AnonymousClass106) obj;
        C24750yX.A0G(anonymousClass106, 0);
        int iCompareTo = this.A03.compareTo(anonymousClass106.A03);
        return iCompareTo == 0 ? this.A01.compareTo(anonymousClass106.A01) : iCompareTo;
    }

    public int hashCode() {
        String str = this.A02;
        int iA04 = AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A03, (str != null ? str.hashCode() : 0) * 31));
        String str2 = this.A00;
        return iA04 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = String.format(Locale.US, "[name: %s, hash: %s, id: %s, downloadUri: %s]", Arrays.copyOf(new Object[]{this.A03, this.A01, this.A02, this.A00}, 4));
        C24750yX.A0C(str);
        return str;
    }
}
