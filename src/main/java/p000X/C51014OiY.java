package p000X;

import androidx.media3.common.util.Util;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.OiY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51014OiY extends C116825eJ {
    public static final Pattern A00 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
    public static final Pattern A01 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    public static final Pattern A02 = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public static C51014OiY A00(C50951OhX c50951OhX, File file, long j) {
        String strA0w;
        long length = j;
        File file2 = file;
        String name = file2.getName();
        if (!name.endsWith(".v3.exo")) {
            String name2 = file2.getName();
            Matcher matcher = A01.matcher(name2);
            if (matcher.matches()) {
                strA0w = Util.A0L(AbstractC50863Ofy.A0w(matcher, 1));
            } else {
                matcher = A00.matcher(name2);
                if (!matcher.matches()) {
                    return null;
                }
                strA0w = AbstractC50863Ofy.A0w(matcher, 1);
            }
            if (strA0w == null) {
                return null;
            }
            File parentFile = file2.getParentFile();
            AbstractC116205dI.A02(parentFile);
            int i = c50951OhX.A00(strA0w).A01;
            long jA0O = AbstractC50864Ofz.A0O(matcher, 2);
            long jA0O2 = AbstractC50864Ofz.A0O(matcher, 3);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(i);
            sbA0k.append(".");
            sbA0k.append(jA0O);
            sbA0k.append(".");
            sbA0k.append(jA0O2);
            File fileA0F = AnonymousClass001.A0F(parentFile, AnonymousClass001.A0e(".v3.exo", sbA0k));
            if (!file2.renameTo(fileA0F)) {
                return null;
            }
            name = fileA0F.getName();
            file2 = fileA0F;
        }
        Matcher matcher2 = A02.matcher(name);
        if (!matcher2.matches()) {
            return null;
        }
        String strGroup = matcher2.group(1);
        if (strGroup != null) {
            String str = (String) c50951OhX.A01.get(Integer.parseInt(strGroup));
            if (str == null) {
                return null;
            }
            if (j == -1) {
                length = file2.length();
            }
            if (length == 0) {
                return null;
            }
            strGroup = matcher2.group(2);
            if (strGroup != null) {
                long j2 = Long.parseLong(strGroup);
                strGroup = matcher2.group(3);
                if (strGroup != null) {
                    return new C51014OiY(file2, str, j2, length, Long.parseLong(strGroup));
                }
            }
        }
        AbstractC116205dI.A01(strGroup);
        throw C0RU.createAndThrow();
    }
}
