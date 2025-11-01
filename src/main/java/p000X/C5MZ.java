package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;

/* renamed from: X.5MZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5MZ {
    public static long A00;
    public static C111835Ma A01;

    public static C111835Ma A00() {
        synchronized (C5MZ.class) {
            C111835Ma c111835Ma = A01;
            if (c111835Ma == null) {
                return new C111835Ma();
            }
            A01 = c111835Ma.A02;
            c111835Ma.A02 = null;
            A00 -= OdexSchemeArtXdex.STATE_PGO_ATTEMPTED;
            return c111835Ma;
        }
    }

    public static void A01(C5MX c5mx, C111835Ma c111835Ma) {
        c5mx.A01 = c111835Ma.A00();
        A02(c111835Ma);
    }

    public static void A02(C111835Ma c111835Ma) {
        if (c111835Ma.A02 != null || c111835Ma.A03 != null) {
            throw new IllegalArgumentException();
        }
        if (c111835Ma.A05) {
            return;
        }
        synchronized (C5MZ.class) {
            long j = A00 + OdexSchemeArtXdex.STATE_PGO_ATTEMPTED;
            if (j <= OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED) {
                A00 = j;
                c111835Ma.A02 = A01;
                c111835Ma.A00 = 0;
                c111835Ma.A01 = 0;
                A01 = c111835Ma;
            }
        }
    }
}
