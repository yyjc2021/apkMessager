package p000X;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: X.1qH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC40721qH {
    public static final WeakHashMap A00 = new WeakHashMap();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030 A[PHI: r1
      0x0030: PHI (r1v5 boolean) = (r1v0 boolean), (r1v0 boolean), (r1v7 boolean) binds: [B:27:0x0051, B:12:0x0022, B:15:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(Context context) throws ClassNotFoundException {
        int i;
        Display defaultDisplay;
        if (context == null || (i = Build.VERSION.SDK_INT) < 30) {
            return false;
        }
        WeakHashMap weakHashMap = A00;
        Boolean boolValueOf = (Boolean) weakHashMap.get(context);
        if (boolValueOf == null) {
            boolean z = false;
            Activity activityA00 = C0A0.A00(context);
            if (activityA00 != null) {
                boolean booleanExtra = true;
                if (i < 31) {
                    WindowManager windowManager = activityA00.getWindowManager();
                    if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null && defaultDisplay.getDisplayId() != 0) {
                        if (!(activityA00 instanceof HMH)) {
                            Class<?> cls = null;
                            ActivityManager activityManager = (ActivityManager) activityA00.getSystemService("activity");
                            if (activityManager != null) {
                                int taskId = activityA00.getTaskId();
                                Iterator<ActivityManager.AppTask> it = activityManager.getAppTasks().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    ActivityManager.RecentTaskInfo taskInfo = it.next().getTaskInfo();
                                    C24750yX.A0F(taskInfo);
                                    if (taskInfo.taskId == taskId) {
                                        ComponentName componentName = taskInfo.baseActivity;
                                        if (componentName != null) {
                                            try {
                                                cls = Class.forName(componentName.getClassName());
                                            } catch (ClassNotFoundException unused) {
                                            }
                                            if (cls != null && HMH.class.isAssignableFrom(cls)) {
                                                z = true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (activityA00.isLaunchedFromBubble()) {
                    z = booleanExtra;
                } else {
                    Intent intent = activityA00.getIntent();
                    if (intent != null) {
                        booleanExtra = intent.getBooleanExtra("EXTRA_IS_LAUNCHED_FROM_BUBBLE", false);
                        z = booleanExtra;
                    }
                }
            }
            boolValueOf = Boolean.valueOf(z);
            weakHashMap.put(context, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }
}
