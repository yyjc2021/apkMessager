package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.GDd */
/* loaded from: classes7.dex */
public final class C34220GDd {
    public static volatile Integer A06;
    public final Long A00;
    public final String A01;
    public final String A02;
    public final boolean A03;
    public final Integer A04;
    public final Set A05;

    public C34220GDd(Integer num, Long l, String str, String str2, Set set, boolean z) {
        this.A04 = num;
        this.A01 = str;
        this.A00 = l;
        this.A03 = z;
        C2N6.A07(str2, "publicIdentityKey");
        this.A02 = str2;
        this.A05 = Collections.unmodifiableSet(set);
    }

    public Integer A00() {
        if (this.A05.contains("deviceEndpointType")) {
            return this.A04;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = C0RG.A00;
                }
            }
        }
        return A06;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C34220GDd) {
                C34220GDd c34220GDd = (C34220GDd) obj;
                if (A00() != c34220GDd.A00() || !C24750yX.areEqual(this.A01, c34220GDd.A01) || !C24750yX.areEqual(this.A00, c34220GDd.A00) || this.A03 != c34220GDd.A03 || !C24750yX.areEqual(this.A02, c34220GDd.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A02(C2N6.A04(this.A00, C2N6.A04(this.A01, AbstractC165647oU.A09(A00()) + 31)), this.A03));
    }
}
