package p000X;

import android.os.StatFs;
import java.io.File;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.MhG, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47385MhG {
    public static final void A00(File file, String str, Map map) {
        if (file == null || !file.exists()) {
            return;
        }
        StatFs statFs = new StatFs(file.getPath());
        long availableBytes = statFs.getAvailableBytes();
        long freeBytes = statFs.getFreeBytes();
        long totalBytes = statFs.getTotalBytes();
        O0F o0f = new O0F();
        o0f.A00 = availableBytes;
        o0f.A01 = freeBytes;
        o0f.A02 = totalBytes;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(str, o0f);
    }
}
