package p000X;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;

/* renamed from: X.8M5, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8M5 {
    public static int A00(Context context, String str, int i) {
        if (Build.VERSION.SDK_INT < 29) {
            return ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(str, "com.facebook.orca");
        }
        AppOpsManager appOpsManagerA01 = C8M6.A01(context);
        int iA00 = C8M6.A00(appOpsManagerA01, str, "com.facebook.orca", Binder.getCallingUid());
        return iA00 == 0 ? C8M6.A00(appOpsManagerA01, str, C8M6.A02(context), i) : iA00;
    }
}
