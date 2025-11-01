package p000X;

import android.os.Build;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class QIP {
    public static final boolean A02;
    public UUID A00;
    public byte[] A01;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    static {
        boolean z;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            z = "AFTM".equals(str) || "AFTB".equals(str);
        }
        A02 = z;
    }
}
