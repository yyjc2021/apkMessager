package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;

/* renamed from: X.1SA, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1SA {
    public static long A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 2L;
            case 2:
                return 4L;
            case 3:
                return 8L;
            case 4:
                return 16L;
            case 5:
                return 32L;
            case 6:
                return 64L;
            case 7:
                return 128L;
            case 8:
                return 256L;
            case 9:
                return 512L;
            case 10:
                return OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
            case 11:
                return OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_NEEDED;
            case 12:
                return 8388608L;
            case 13:
                return 1073741824L;
            default:
                return 1L;
        }
    }
}
