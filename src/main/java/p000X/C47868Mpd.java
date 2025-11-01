package p000X;

import android.content.Context;
import java.io.File;

/* renamed from: X.Mpd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47868Mpd {
    public Context A00;

    public static long A00(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long jA00 = 0;
        if (fileArrListFiles == null) {
            return 0L;
        }
        for (File file2 : fileArrListFiles) {
            jA00 += A00(file2);
        }
        return jA00;
    }
}
