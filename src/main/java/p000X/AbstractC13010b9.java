package p000X;

import android.system.Os;
import android.system.OsConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0b9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC13010b9 {
    public final long A00 = 1000 / Os.sysconf(OsConstants._SC_CLK_TCK);

    public static void A01(StringBuilder sb, long j, long j2) {
        long j3 = (j * 1000) / j2;
        long j4 = j3 / 10;
        sb.append(j4);
        if (j4 < 10) {
            long j5 = j3 - (j4 * 10);
            if (j5 != 0) {
                sb.append('.');
                sb.append(j5);
            }
        }
    }

    public static String A00(File file) throws IOException {
        BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(file);
        try {
            return bufferedReaderA0E.readLine();
        } finally {
            bufferedReaderA0E.close();
        }
    }
}
