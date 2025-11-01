package p000X;

/* renamed from: X.3Km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC70323Km {
    public static final long[] A00 = {86400000, 3600000, 60000, 1000};
    public static final String[] A01 = {"d", "h", "m", MDp.__redex_internal_original_name, "ms"};

    public static String A00(long j) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        long[] jArr = A00;
        int i = 0;
        while (i < 4) {
            long j2 = j / jArr[i];
            if (j2 > 0) {
                if (sbA0k.length() > 0) {
                    sbA0k.append(' ');
                }
                sbA0k.append(j2);
                sbA0k.append(A01[i]);
                j %= jArr[i];
            }
            i++;
        }
        if (sbA0k.length() <= 0) {
            sbA0k.append(j);
            sbA0k.append(A01[i]);
        } else if (j > 0) {
            sbA0k.append(' ');
            sbA0k.append(j);
            sbA0k.append(A01[i]);
        }
        return sbA0k.toString();
    }
}
