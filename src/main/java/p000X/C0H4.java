package p000X;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Process;

/* renamed from: X.0H4 */
/* loaded from: classes.dex */
public abstract class C0H4 {
    public static C0H5 A00(BroadcastReceiver broadcastReceiver, Context context) {
        String sentFromPackage;
        if (Build.VERSION.SDK_INT < 34 || (sentFromPackage = broadcastReceiver.getSentFromPackage()) == null) {
            return null;
        }
        return C0H5.A02(context, sentFromPackage, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0H5 A01(Context context, Intent intent, AnonymousClass119 anonymousClass119, int i, long j) {
        String callingPackage;
        if (intent != null) {
            C0H5 c0h5A01 = AbstractC07730Ca.A01(context, intent, anonymousClass119, i);
            if (c0h5A01 != null) {
                if ((j & 32) == 0 && Binder.getCallingPid() != Process.myPid()) {
                    int callingUid = Binder.getCallingUid();
                    int i2 = c0h5A01.A00;
                    if (callingUid != i2) {
                        String strA0q = AbstractC10760Rg.A0q("Uid ", " from PI not equal to uid ", " from binder data", i2, Binder.getCallingUid());
                        if (anonymousClass119 != null && !strA0q.isEmpty()) {
                            anonymousClass119.CqO(strA0q);
                        }
                    }
                }
                return c0h5A01;
            }
            if (!intent.hasExtra("CI_SKIP_CALLER_FROM_ACTIVITY")) {
            }
        } else if (context instanceof Activity) {
            Activity activity = (Activity) context;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 != 33 && ((callingPackage = activity.getCallingPackage()) != null || (i3 >= 34 && (j & 64) != 0 && (callingPackage = activity.getLaunchedFromPackage()) != null))) {
                return C0H5.A02(context, callingPackage, true);
            }
        }
        if ((j & 128) != 0 || Binder.getCallingPid() != Process.myPid()) {
            return C0H5.A01(context, Binder.getCallingUid(), true);
        }
        if (anonymousClass119 != null && !"This method must be called on behalf of an IPC transaction from binder thread.".isEmpty()) {
            anonymousClass119.CqO("This method must be called on behalf of an IPC transaction from binder thread.");
        }
        if (anonymousClass119 != null && !"AppIdentity not found for caller".isEmpty()) {
            anonymousClass119.CqO("AppIdentity not found for caller");
        }
        return null;
    }
}
