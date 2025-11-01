package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.2wu */
/* loaded from: classes2.dex */
public final class C64972wu {
    public static volatile EK0 A03;
    public static volatile Integer A04;
    public final EK0 A00;
    public final Integer A01;
    public final Set A02;

    @NeverInline
    public C64972wu(EK0 ek0, Integer num, Set set) {
        this.A00 = ek0;
        this.A01 = num;
        this.A02 = Collections.unmodifiableSet(set);
    }

    private Integer A01() {
        if (this.A02.contains("activeNowLoaderState")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = C0RG.A00;
                }
            }
        }
        return A04;
    }

    public EK0 A00() {
        if (this.A02.contains("activeNowLoaderResult")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    EK0 ek0 = EK0.A02;
                    C24750yX.A0D(ek0);
                    A03 = ek0;
                }
            }
        }
        return A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C64972wu) {
                C64972wu c64972wu = (C64972wu) obj;
                if (!C24750yX.areEqual(A00(), c64972wu.A00()) || A01() != c64972wu.A01()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = C2N6.A03(A00());
        Integer numA01 = A01();
        return (iA03 * 31) + (numA01 == null ? -1 : numA01.intValue());
    }
}
