package p000X;

import androidx.media3.common.util.Util;
import java.io.File;
import java.util.regex.Pattern;

/* renamed from: X.6gD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC139636gD {
    public static Pattern A00 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$");
    public static final Pattern A01 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$");

    public static File A00(File file, String str, long j, long j2, boolean z) {
        if (!z) {
            int length = str.length();
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (Util.A0Q(str.charAt(i3))) {
                    i2++;
                }
            }
            if (i2 != 0) {
                StringBuilder sbA0l = AnonymousClass001.A0l((i2 * 2) + length);
                while (i2 > 0) {
                    int i4 = i + 1;
                    char cCharAt = str.charAt(i);
                    if (Util.A0Q(cCharAt)) {
                        sbA0l.append('%');
                        sbA0l.append(Integer.toHexString(cCharAt));
                        i2--;
                    } else {
                        sbA0l.append(cCharAt);
                    }
                    i = i4;
                }
                if (i < length) {
                    sbA0l.append((CharSequence) str, i, length);
                }
                str = sbA0l.toString();
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".");
        sb.append(j);
        sb.append(".");
        sb.append(j2);
        sb.append(".v2.exo");
        return new File(file, sb.toString());
    }
}
