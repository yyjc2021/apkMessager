package p000X;

import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.95v, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C95v {
    @Deprecated
    public static long A00(String str) {
        String str2;
        int iLastIndexOf;
        long j = -1;
        if (str != null) {
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length == 3 && (iLastIndexOf = (str2 = strArrSplit[2]).lastIndexOf(46)) >= 0) {
                try {
                    j = Integer.parseInt(str2.substring(0, iLastIndexOf));
                    return j;
                } catch (NumberFormatException unused) {
                    C18960nH.A02(C95v.class, "Invalid fileName does not contain duration.");
                    return j;
                }
            }
            C18960nH.A02(C95v.class, "Invalid fileName does not contain duration.");
        }
        return -1L;
    }

    public static String A01(long j) {
        int iRound = Math.round(j / 1000.0f);
        return StringFormatUtil.formatStrLocaleSafe("%d:%02d", Integer.valueOf(iRound / 60), Integer.valueOf(iRound % 60));
    }
}
