package p000X;

import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class GRK {
    public final C273418w A00 = C273318u.A00(148056);

    public static final int A00(EnumC183418kA enumC183418kA) {
        int iOrdinal = enumC183418kA.ordinal();
        if (iOrdinal == 0) {
            return 44;
        }
        if (iOrdinal == 1) {
            return 51;
        }
        if (iOrdinal == 2) {
            return 233;
        }
        throw C18N.A16();
    }

    public static final long A01(GRK grk) {
        return TimeUnit.MILLISECONDS.toSeconds(C18N.A0B(C273418w.A09(grk.A00), 36602205217888404L));
    }

    public static void A02(C62112rg c62112rg, GRK grk) {
        c62112rg.A6X("time_limit", Long.valueOf(A01(grk)));
    }
}
