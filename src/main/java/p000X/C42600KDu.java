package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.KDu */
/* loaded from: classes8.dex */
public final class C42600KDu implements InterfaceC21880Abz {
    public static volatile Integer A07;
    public final long A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;
    public final Set A04;
    public final boolean A05;
    public final boolean A06;

    public C42600KDu(JU0 ju0) {
        this.A05 = ju0.A05;
        this.A06 = ju0.A06;
        this.A01 = ju0.A01;
        this.A02 = ju0.A02;
        this.A00 = ju0.A00;
        String str = ju0.A03;
        C2N6.A07(str, "timeElapsedText");
        this.A03 = str;
        this.A04 = Collections.unmodifiableSet(ju0.A04);
    }

    public Integer A00() {
        if (this.A04.contains("seekBarState")) {
            return this.A02;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = C0RG.A00;
                }
            }
        }
        return A07;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42600KDu) {
                C42600KDu c42600KDu = (C42600KDu) obj;
                if (this.A05 != c42600KDu.A05 || this.A06 != c42600KDu.A06 || !C24750yX.areEqual(this.A01, c42600KDu.A01) || A00() != c42600KDu.A00() || this.A00 != c42600KDu.A00 || !C24750yX.areEqual(this.A03, c42600KDu.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A01((C2N6.A04(this.A01, C2N6.A02(C2N6.A05(this.A05), this.A06)) * 31) + AbstractC165647oU.A09(A00()), this.A00));
    }
}
