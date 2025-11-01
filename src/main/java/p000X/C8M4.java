package p000X;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Process;

/* renamed from: X.8M4, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8M4 {
    public static int A00(Context context, String str) {
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) == -1) {
            return -1;
        }
        String strPermissionToOp = AppOpsManager.permissionToOp(str);
        if (strPermissionToOp != null) {
            return ((Process.myUid() != iMyUid || !C0FU.A00(context.getPackageName(), packageName)) ? ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName) : C8M5.A00(context, strPermissionToOp, iMyUid)) != 0 ? -2 : 0;
        }
        return 0;
    }
}
