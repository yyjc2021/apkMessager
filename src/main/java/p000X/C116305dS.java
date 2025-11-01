package p000X;

import java.io.File;
import java.util.regex.Matcher;

/* renamed from: X.5dS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116305dS {
    public final synchronized long A00(long j, String str) {
        long length;
        File[] fileArrListFiles;
        File fileA00 = AbstractC116315dT.A00(C0RG.A00, str);
        synchronized (C116325dU.class) {
            if (!fileA00.exists() || (fileArrListFiles = fileA00.listFiles()) == null) {
                length = 0;
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                length = 0;
                for (File file : fileArrListFiles) {
                    if (file.length() > 0) {
                        Matcher matcher = AbstractC139636gD.A00.matcher(file.getName());
                        if (matcher.matches()) {
                            File fileA002 = AbstractC139636gD.A00(file.getParentFile(), matcher.group(1), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)), false);
                            file.renameTo(fileA002);
                            file = fileA002;
                        }
                        Matcher matcher2 = AbstractC139636gD.A01.matcher(file.getName());
                        long j2 = 0;
                        if (matcher2.matches()) {
                            try {
                                j2 = Long.parseLong(matcher2.group(3));
                            } catch (NumberFormatException unused) {
                            }
                        }
                        if (jCurrentTimeMillis - j2 > j) {
                            length += file.length();
                            file.delete();
                        }
                    }
                }
            }
        }
        return length;
    }
}
