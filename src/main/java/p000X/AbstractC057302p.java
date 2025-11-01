package p000X;

import android.app.ActivityClient;
import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.common.hiddenapis2.ApiExemption;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.02p */
/* loaded from: classes.dex */
public abstract class AbstractC057302p {
    public static final List A00 = new CopyOnWriteArrayList();
    public static final Set A02 = new HashSet();
    public static final Map A01 = new HashMap();

    public static void A00(Context context, String str) {
        Map map = A01;
        if (map.isEmpty()) {
            C057402q c057402q = new C17170jr() { // from class: X.02q
                @Override // p000X.C17170jr
                public void A01(Context context2, C058002x c058002x) throws IllegalAccessException, IllegalArgumentException {
                    Class clsA01;
                    Field fieldA03;
                    Class clsA012;
                    if (!ApiExemption.removeRestriction_DO_NOT_USE()) {
                        C18960nH.A0F("ActivityManagerInterceptorConfig", "Hidden apis are not accessible");
                        return;
                    }
                    Field fieldA032 = c058002x.A03(ActivityManager.class, "IActivityManagerSingleton");
                    Object obj = null;
                    if (fieldA032 != null) {
                        try {
                            obj = fieldA032.get(null);
                        } catch (Exception unused) {
                        }
                        if (obj == null || (clsA01 = c058002x.A01("android.util.Singleton")) == null || (fieldA03 = c058002x.A03(clsA01, "mInstance")) == null) {
                            return;
                        }
                        try {
                            Object obj2 = fieldA03.get(obj);
                            if (obj2 == null || (clsA012 = c058002x.A01("android.app.IActivityManager")) == null) {
                                return;
                            }
                            fieldA03.set(obj, new C03F(clsA012, obj2, this.A02, true).A00);
                        } catch (Exception unused2) {
                        }
                    }
                }
            };
            map.put(c057402q.A02, c057402q);
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                C17170jr c17170jr = new C17170jr() { // from class: X.02r
                    @Override // p000X.C17170jr
                    public void A01(Context context2, C058002x c058002x) throws IllegalAccessException, IllegalArgumentException {
                        Field fieldA03;
                        Class clsA01;
                        Field fieldA032;
                        Object obj;
                        Class clsA012;
                        Class clsA013 = c058002x.A01("android.app.ActivityTaskManager");
                        if (clsA013 == null || (fieldA03 = c058002x.A03(clsA013, "IActivityTaskManagerSingleton")) == null) {
                            return;
                        }
                        try {
                            Object obj2 = fieldA03.get(null);
                            if (obj2 == null || (clsA01 = c058002x.A01("android.util.Singleton")) == null || (fieldA032 = c058002x.A03(clsA01, "mInstance")) == null || (obj = fieldA032.get(obj2)) == null || (clsA012 = c058002x.A01("android.app.IActivityTaskManager")) == null) {
                                return;
                            }
                            fieldA032.set(obj2, new C03F(clsA012, obj, this.A02, true).A00);
                        } catch (Exception unused) {
                        }
                    }
                };
                map.put(c17170jr.A02, c17170jr);
                if (i >= 31) {
                    C17170jr c17170jr2 = new C17170jr() { // from class: X.02s
                        @Override // p000X.C17170jr
                        public void A01(Context context2, C058002x c058002x) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                            Class clsA01;
                            Field fieldA03;
                            Object obj;
                            Class clsA012;
                            Method methodA04 = c058002x.A04(ActivityClient.class, "getActivityClientController", null);
                            if (methodA04 != null) {
                                try {
                                    methodA04.invoke(null, null);
                                } catch (Exception unused) {
                                }
                                Field fieldA032 = c058002x.A03(ActivityClient.class, "INTERFACE_SINGLETON");
                                if (fieldA032 != null) {
                                    try {
                                        Object obj2 = fieldA032.get(null);
                                        if (obj2 == null || (clsA01 = c058002x.A01("android.util.Singleton")) == null || (fieldA03 = c058002x.A03(clsA01, "mInstance")) == null || (obj = fieldA03.get(obj2)) == null || (clsA012 = c058002x.A01("android.app.IActivityClientController")) == null) {
                                            return;
                                        }
                                        fieldA03.set(obj2, new C03F(clsA012, obj, this.A02, true).A00);
                                    } catch (Exception unused2) {
                                    }
                                }
                            }
                        }
                    };
                    map.put(c17170jr2.A02, c17170jr2);
                }
            }
            C057702t c057702t = new C17170jr() { // from class: X.02t
                @Override // p000X.C17170jr
                public void A01(Context context2, C058002x c058002x) throws IllegalAccessException, IllegalArgumentException {
                    Field fieldA03;
                    Class clsA01;
                    Object obj;
                    Class clsA012 = c058002x.A01("android.view.WindowManagerGlobal");
                    if (clsA012 == null || (fieldA03 = c058002x.A03(clsA012, "sWindowManagerService")) == null) {
                        return;
                    }
                    try {
                        Object obj2 = fieldA03.get(null);
                        if (obj2 == null || (clsA01 = c058002x.A01("android.view.IWindowManager")) == null || (obj = new C03F(clsA01, obj2, this.A02, true).A00) == null) {
                            return;
                        }
                        fieldA03.set(null, obj);
                    } catch (Exception unused) {
                    }
                }
            };
            map.put(c057702t.A02, c057702t);
            C057802v c057802v = new C17170jr() { // from class: X.02v
                @Override // p000X.C17170jr
                public void A01(Context context2, C058002x c058002x) throws IllegalAccessException, IllegalArgumentException {
                    Field fieldA03;
                    Field fieldA032;
                    Object obj;
                    Class clsA01;
                    Class clsA012 = c058002x.A01("android.hardware.display.DisplayManagerGlobal");
                    if (clsA012 == null || (fieldA03 = c058002x.A03(clsA012, "sInstance")) == null) {
                        return;
                    }
                    try {
                        Object obj2 = fieldA03.get(null);
                        if (obj2 == null || (fieldA032 = c058002x.A03(clsA012, "mDm")) == null || (obj = fieldA032.get(obj2)) == null || (clsA01 = c058002x.A01("android.hardware.display.IDisplayManager")) == null) {
                            return;
                        }
                        fieldA032.set(obj2, new C03F(clsA01, obj, this.A02, true).A00);
                    } catch (Exception unused) {
                    }
                }
            };
            map.put(c057802v.A02, c057802v);
            C057902w c057902w = new C17170jr() { // from class: X.02w
                @Override // p000X.C17170jr
                public void A01(Context context2, C058002x c058002x) throws IllegalAccessException, IllegalArgumentException {
                    ActivityThread activityThreadCurrentActivityThread;
                    Field fieldA03;
                    Field fieldA032;
                    Class clsA01;
                    PackageManager packageManager = context2.getPackageManager();
                    if (packageManager == null || (activityThreadCurrentActivityThread = ActivityThread.currentActivityThread()) == null || (fieldA03 = c058002x.A03(activityThreadCurrentActivityThread.getClass(), "sPackageManager")) == null || (fieldA032 = c058002x.A03(packageManager.getClass(), "mPM")) == null) {
                        return;
                    }
                    try {
                        Object obj = fieldA032.get(packageManager);
                        if (obj == null || (clsA01 = c058002x.A01("android.content.pm.IPackageManager")) == null) {
                            return;
                        }
                        Object obj2 = new C03F(clsA01, obj, this.A02, true).A00;
                        if (obj2 != null) {
                            try {
                                fieldA03.set(null, obj2);
                            } catch (Exception unused) {
                            }
                        }
                        fieldA032.set(packageManager, obj2);
                    } catch (Exception unused2) {
                    }
                }
            };
            map.put(c057902w.A02, c057902w);
            A03("connectivity", "mService", "android.net.IConnectivityManager");
            A03("alarm", "mService", "android.app.IAlarmManager");
            A03("power", "mService", "android.os.IPowerManager");
            A03("location", "mService", "android.location.ILocationManager");
            A03("wifi", "mService", "android.net.wifi.IWifiManager");
            A03("accessibility", "mService", "android.view.accessibility.IAccessibilityManager");
            A03("storage", "mStorageManager", "android.os.storage.IStorageManager");
            A03("storagestats", "mService", "android.app.usage.IStorageStatsManager");
            A03("account", "mService", "android.accounts.IAccountManager");
            A03("clipboard", "mService", "android.content.IClipboard");
            map.put("notification", new C17170jr("notification", "sService", "android.app.INotificationManager", "getService"));
            map.put("audio", new C17170jr("audio", "sService", "android.media.IAudioService", "getService"));
            A03("appops", "mService", "com.android.internal.app.IAppOpsService");
            A03("batterymanager", "mBatteryStats", "com.android.internal.app.IBatteryStats");
            A03("jobscheduler", "mBinder", "android.app.job.IJobScheduler");
            A03("user", "mService", "android.os.IUserManager");
        }
        try {
            if (map.containsKey(str)) {
                C17170jr c17170jr3 = (C17170jr) map.get(str);
                if (A02.contains(c17170jr3.A02)) {
                    return;
                }
                c17170jr3.A01(context, C058002x.A00());
            }
        } catch (Error | Exception unused) {
        }
    }

    public static void A01(C0LE c0le) {
        List list = A00;
        if (list.contains(c0le)) {
            return;
        }
        list.add(c0le);
    }

    public static void A03(String str, String str2, String str3) {
        C17170jr c17170jr = new C17170jr(str, str2, str3);
        A01.put(c17170jr.A02, c17170jr);
    }

    @NeverInline
    public static void A02(String str) {
        Application application = ActivityThread.currentActivityThread().getApplication();
        if (application != null) {
            A00(application, str);
        }
    }
}
