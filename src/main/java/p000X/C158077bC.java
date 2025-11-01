package p000X;

import com.facebook.proxygen.LigerSamplePolicy;
import java.util.List;
import java.util.Map;

/* renamed from: X.7bC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158077bC {
    public static final C158077bC A00 = new C158077bC();

    public static final long A00(Map map, int i, int i2) throws NumberFormatException {
        if (i == 400 || i == 401 || i == 403) {
            return -9223372036854775807L;
        }
        if (i == 404) {
            String strA01 = A01("x-fb-one-variant", map);
            if (strA01 != null && AbstractC18130li.A0V(strA01, "-RE", false)) {
                return -9223372036854775807L;
            }
        } else {
            if (i == 410 || i == 416) {
                return -9223372036854775807L;
            }
            if (i != 429) {
                if (i == 502) {
                    return -9223372036854775807L;
                }
                if (i == 503) {
                    String strA012 = A01(AbstractC50862Ofx.A00(60), map);
                    int i3 = -1;
                    if (strA012 != null) {
                        try {
                            i3 = Integer.parseInt(strA012);
                        } catch (NumberFormatException unused) {
                        }
                        if (i3 >= 0) {
                            long j = i3;
                            if (j != -1) {
                                return Math.min(j * 1000, 60000L);
                            }
                        }
                    }
                }
            } else if (i2 == 1) {
                return 1000L;
            }
        }
        if (i2 <= 0) {
            i2 = 1;
        }
        return (int) Math.min(((i2 - 1) * 1000) + 500, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
    }

    public static final String A01(String str, Map map) {
        List list;
        if (map == null || (list = (List) map.get(str)) == null || list.isEmpty()) {
            return null;
        }
        return (String) C18N.A0p(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A02(Map map, int i) {
        int i2;
        int i3;
        if (i > 0) {
            String strA01 = A01("x-fb-one", map);
            if (strA01 != null) {
                try {
                    i3 = Integer.parseInt(strA01);
                } catch (NumberFormatException unused) {
                }
                if (i3 <= i) {
                    return true;
                }
            } else {
                i3 = Integer.MAX_VALUE;
                if (i3 <= i) {
                }
            }
        }
        if ("".length() == 0) {
            return false;
        }
        String strA012 = A01("x-fb-one", map);
        if (strA012 != null) {
            try {
                i2 = Integer.parseInt(strA012);
            } catch (NumberFormatException unused2) {
            }
        } else {
            i2 = Integer.MAX_VALUE;
        }
        return i2 <= Integer.parseInt("");
    }
}
