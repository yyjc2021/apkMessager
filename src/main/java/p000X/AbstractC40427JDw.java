package p000X;

import android.os.Build;
import redex.C$StoreFenceHelper;

/* renamed from: X.JDw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40427JDw {
    public static final J28 A00() {
        String[] strArr = Build.VERSION.SDK_INT >= 33 ? new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"} : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
        J28 j28 = new J28();
        j28.A00 = strArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j28;
    }
}
