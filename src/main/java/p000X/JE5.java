package p000X;

import android.os.Build;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JE5 {
    public static final J2B A00() {
        String[] strArr = Build.VERSION.SDK_INT >= 33 ? new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"} : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
        J2B j2b = new J2B();
        j2b.A00 = strArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j2b;
    }
}
