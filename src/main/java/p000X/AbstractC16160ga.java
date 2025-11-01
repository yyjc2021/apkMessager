package p000X;

import com.facebook.common.build.BuildConstants;
import com.facebook.common.dextricks.DexOptimization;

/* renamed from: X.0ga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC16160ga {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A00() {
        String str;
        C17890lF c17890lFA00 = C17890lF.A00();
        C24750yX.A0C(c17890lFA00);
        int i = 0;
        if (c17890lFA00.A05() || c17890lFA00.A00 == null) {
            return 0;
        }
        if (C17890lF.A02()) {
            return 1;
        }
        String strA04 = c17890lFA00.A04();
        if (strA04 != null) {
            switch (strA04.hashCode()) {
                case -1632134997:
                    str = "pretosproc";
                    if (strA04.equals(str)) {
                        return 1;
                    }
                    break;
                case -1010127155:
                    if (strA04.equals(DexOptimization.PROCESS_NAME)) {
                        return 4;
                    }
                    break;
                case -963958668:
                    str = "fdidsync";
                    if (strA04.equals(str)) {
                    }
                    break;
                case -908507208:
                    str = "google_playstore_overlay";
                    if (strA04.equals(str)) {
                    }
                    break;
                case 3033574:
                    str = "bsod";
                    if (strA04.equals(str)) {
                    }
                    break;
                case 753619285:
                    if (strA04.equals("vr_orca_push")) {
                        return 5;
                    }
                    break;
            }
        }
        String[] strArr = BuildConstants.A00;
        C24750yX.A0D(strArr);
        while (!C24750yX.areEqual(strArr[i], strA04)) {
            i++;
            if (i >= 12) {
                return 2;
            }
        }
        return 3;
    }
}
