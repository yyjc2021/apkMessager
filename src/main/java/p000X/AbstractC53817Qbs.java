package p000X;

import java.util.regex.Pattern;

/* renamed from: X.Qbs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53817Qbs {
    public static final Pattern A00 = Pattern.compile("^NOTE([ \t].*)?$");

    public static float A00(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw AbstractC50863Ofy.A0k("Percentages must end with %");
    }

    public static long A01(String str) {
        String[] strArrSplit = str.split("\\.", 2);
        long j = 0;
        for (String str2 : AbstractC50863Ofy.A1b(strArrSplit[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrSplit.length == 2) {
            String strA0z = AbstractC50865Og0.A0z(strArrSplit, 1);
            if (strA0z.length() != 3) {
                throw AbstractC10760Rg.A04("Expected 3 decimal places, got: ", strA0z);
            }
            j2 += Long.parseLong(strA0z);
        }
        return j2 * 1000;
    }
}
