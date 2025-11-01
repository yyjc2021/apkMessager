package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Handler;
import java.util.List;

/* renamed from: X.09r */
/* loaded from: classes.dex */
public final class C071709r {
    public static final C071709r A02 = new C071709r(null);
    public C071809s A00 = C071809s.A01;
    public final C0NH A01;

    public boolean A08(BroadcastReceiver broadcastReceiver, Context context, IntentFilter intentFilter, Handler handler, Boolean bool) throws Throwable {
        C0NH c0nh;
        String str;
        try {
            C03Z.A01(broadcastReceiver, context, intentFilter, handler, null, bool.booleanValue());
            return true;
        } catch (IllegalArgumentException | SecurityException e) {
            e = e;
            C18960nH.A0Q("RtiGracefulSystemMethodHelper", e, "Failed to registerReceiver");
            c0nh = this.A01;
            if (c0nh == null) {
                return false;
            }
            str = "registerReceiver";
            c0nh.softReport("RtiGracefulSystemMethodHelper", str, e);
            return false;
        } catch (RuntimeException e2) {
            e = e2;
            if (!AnonymousClass001.A1X(e)) {
                throw e;
            }
            c0nh = this.A01;
            if (c0nh == null) {
                return false;
            }
            str = "registerReceiver DeadObjectException";
            c0nh.softReport("RtiGracefulSystemMethodHelper", str, e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0098 A[Catch: IllegalArgumentException -> 0x009b, RuntimeException -> 0x00c4, NameNotFoundException -> 0x00db, TRY_LEAVE, TryCatch #2 {IllegalArgumentException -> 0x009b, blocks: (B:99:0x006d, B:102:0x0075, B:103:0x0078, B:105:0x0081, B:106:0x0089, B:108:0x0090, B:109:0x0098), top: B:135:0x006d, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x009e A[Catch: RuntimeException -> 0x00c4, NameNotFoundException -> 0x00db, TryCatch #4 {NameNotFoundException -> 0x00db, RuntimeException -> 0x00c4, blocks: (B:72:0x0007, B:74:0x0013, B:76:0x0017, B:78:0x001b, B:80:0x001f, B:82:0x0023, B:84:0x0032, B:86:0x003a, B:87:0x0045, B:112:0x00a1, B:114:0x00ab, B:116:0x00b3, B:117:0x00b5, B:118:0x00b8, B:120:0x00c0, B:91:0x0052, B:93:0x005b, B:94:0x0060, B:96:0x0066, B:113:0x00a7, B:98:0x0069, B:99:0x006d, B:102:0x0075, B:103:0x0078, B:105:0x0081, B:106:0x0089, B:108:0x0090, B:109:0x0098, B:110:0x009b, B:111:0x009e), top: B:137:0x0007, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00b3 A[Catch: RuntimeException -> 0x00c4, NameNotFoundException -> 0x00db, TryCatch #4 {NameNotFoundException -> 0x00db, RuntimeException -> 0x00c4, blocks: (B:72:0x0007, B:74:0x0013, B:76:0x0017, B:78:0x001b, B:80:0x001f, B:82:0x0023, B:84:0x0032, B:86:0x003a, B:87:0x0045, B:112:0x00a1, B:114:0x00ab, B:116:0x00b3, B:117:0x00b5, B:118:0x00b8, B:120:0x00c0, B:91:0x0052, B:93:0x005b, B:94:0x0060, B:96:0x0066, B:113:0x00a7, B:98:0x0069, B:99:0x006d, B:102:0x0075, B:103:0x0078, B:105:0x0081, B:106:0x0089, B:108:0x0090, B:109:0x0098, B:110:0x009b, B:111:0x009e), top: B:137:0x0007, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00b8 A[Catch: RuntimeException -> 0x00c4, NameNotFoundException -> 0x00db, TryCatch #4 {NameNotFoundException -> 0x00db, RuntimeException -> 0x00c4, blocks: (B:72:0x0007, B:74:0x0013, B:76:0x0017, B:78:0x001b, B:80:0x001f, B:82:0x0023, B:84:0x0032, B:86:0x003a, B:87:0x0045, B:112:0x00a1, B:114:0x00ab, B:116:0x00b3, B:117:0x00b5, B:118:0x00b8, B:120:0x00c0, B:91:0x0052, B:93:0x005b, B:94:0x0060, B:96:0x0066, B:113:0x00a7, B:98:0x0069, B:99:0x006d, B:102:0x0075, B:103:0x0078, B:105:0x0081, B:106:0x0089, B:108:0x0090, B:109:0x0098, B:110:0x009b, B:111:0x009e), top: B:137:0x0007, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0DN A01(Context context, String str, int i) throws PackageManager.NameNotFoundException {
        Integer num;
        ApplicationInfo applicationInfo;
        Boolean boolValueOf;
        List<ResolveInfo> listQueryBroadcastReceivers;
        C0DN c0dn = new C0DN(str);
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, i);
            c0dn.A01 = packageInfo;
            if (packageInfo != null && packageInfo.applicationInfo != null) {
                PackageInfo packageInfo2 = c0dn.A01;
                if (packageInfo2 == null || (applicationInfo = packageInfo2.applicationInfo) == null) {
                    num = C0RG.A00;
                } else if (applicationInfo.enabled) {
                    String str2 = packageInfo2.packageName;
                    C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
                    boolean z = true;
                    if (c07890Cs.A06.equals(str2) || c07890Cs.A05.equals(str2)) {
                        boolValueOf = Boolean.valueOf(z);
                        if (Boolean.TRUE.equals(boolValueOf)) {
                            num = C0RG.A0Y;
                        } else if (Boolean.FALSE.equals(boolValueOf)) {
                            num = C0RG.A0N;
                        }
                    } else {
                        try {
                            listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(new Intent("com.facebook.rti.fbns.intent.RECEIVE").setPackage(str2), 0);
                        } catch (RuntimeException e) {
                            C18960nH.A0Q("RtiGracefulSystemMethodHelper", e, "Failed to queryBroadcastReceivers");
                            C0NH c0nh = this.A01;
                            if (c0nh != null) {
                                c0nh.softReport("RtiGracefulSystemMethodHelper", "queryBroadcastReceivers", e);
                            }
                            if (!AnonymousClass001.A1X(e)) {
                                throw e;
                            }
                        }
                        if (listQueryBroadcastReceivers != null) {
                            z = !listQueryBroadcastReceivers.isEmpty();
                            boolValueOf = Boolean.valueOf(z);
                            if (Boolean.TRUE.equals(boolValueOf)) {
                            }
                        }
                        boolValueOf = null;
                        if (Boolean.TRUE.equals(boolValueOf)) {
                        }
                    }
                } else {
                    PackageManager packageManager = context.getPackageManager();
                    try {
                        if (this.A00.A00 == null) {
                            num = C0RG.A0C;
                        } else if (packageManager == null) {
                            num = C0RG.A00;
                        } else {
                            String str3 = c0dn.A00;
                            if (packageManager.getApplicationEnabledSetting(str3) == 3 || packageManager.getApplicationEnabledSetting(str3) == 4) {
                                this.A00.A00();
                                num = C0RG.A0C;
                            }
                        }
                    } catch (IllegalArgumentException unused) {
                        num = C0RG.A0C;
                    }
                }
                c0dn.A02 = num;
                return c0dn;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            c0dn.A02 = C0RG.A01;
            return c0dn;
        } catch (RuntimeException e2) {
            C18960nH.A0Q("RtiGracefulSystemMethodHelper", e2, "Failed to getPackageInfo");
            C0NH c0nh2 = this.A01;
            if (c0nh2 != null) {
                c0nh2.softReport("RtiGracefulSystemMethodHelper", "getPackageInfo", e2);
            }
            if (!AnonymousClass001.A1X(e2)) {
                throw e2;
            }
        }
        return c0dn;
    }

    public void A03(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent) {
        try {
            alarmManager.setAndAllowWhileIdle(i, j, pendingIntent);
        } catch (SecurityException e) {
            C18960nH.A0Q("RtiGracefulSystemMethodHelper", e, "Failed to setAndAllowWhileIdle");
            if (this.A01 != null) {
                this.A01.softReport("RtiGracefulSystemMethodHelper", e);
            }
        } catch (RuntimeException e2) {
            if (!(e2.getCause() instanceof DeadObjectException)) {
                throw e2;
            }
            C0NH c0nh = this.A01;
            if (c0nh != null) {
                c0nh.softReport("RtiGracefulSystemMethodHelper", "setAndAllowWhileIdle DeadObjectException", e2);
            }
        }
    }

    public void A04(AlarmManager alarmManager, PendingIntent pendingIntent) throws Throwable {
        C0NH c0nh;
        String str;
        try {
            alarmManager.cancel(pendingIntent);
        } catch (SecurityException e) {
            e = e;
            c0nh = this.A01;
            if (c0nh != null) {
                str = "cancelAlarm";
                c0nh.softReport("RtiGracefulSystemMethodHelper", str, e);
            }
        } catch (RuntimeException e2) {
            e = e2;
            if (!AnonymousClass001.A1X(e)) {
                throw e;
            }
            c0nh = this.A01;
            if (c0nh != null) {
                str = "cancelAlarm DeadObjectException";
                c0nh.softReport("RtiGracefulSystemMethodHelper", str, e);
            }
        }
    }

    public void A05(ComponentName componentName, Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(componentName.getPackageName(), 516);
            int i = 0;
            if (packageInfo != null) {
                while (true) {
                    ServiceInfo[] serviceInfoArr = packageInfo.services;
                    if (serviceInfoArr == null || i >= serviceInfoArr.length) {
                        break;
                    }
                    String className = componentName.getClassName();
                    String str = ((PackageItemInfo) packageInfo.services[i]).name;
                    if (className == null) {
                        if (str == null) {
                            return;
                        }
                    } else if (className.equals(str)) {
                        return;
                    }
                    i++;
                }
            }
            C0NH c0nh = this.A01;
            if (c0nh != null) {
                c0nh.DBI("RtiGracefulSystemMethodHelper", "verifyServiceExistsInManifest service not found");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (RuntimeException e) {
            if (!AnonymousClass001.A1X(e)) {
                throw e;
            }
            C0NH c0nh2 = this.A01;
            if (c0nh2 != null) {
                c0nh2.softReport("RtiGracefulSystemMethodHelper", "verifyServiceExistsInManifest DeadObjectException", e);
            }
        }
    }

    public void A06(Context context, AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent) {
        try {
            if (A00(alarmManager, context)) {
                if (Build.VERSION.SDK_INT >= 23) {
                    alarmManager.setExactAndAllowWhileIdle(i, j, pendingIntent);
                } else {
                    alarmManager.setExact(i, j, pendingIntent);
                }
            } else if (Build.VERSION.SDK_INT >= 23) {
                alarmManager.setAndAllowWhileIdle(i, j, pendingIntent);
            } else {
                alarmManager.set(i, j, pendingIntent);
            }
        } catch (IllegalStateException e) {
            C0NH c0nh = this.A01;
            if (c0nh != null) {
                c0nh.softReport("RtiGracefulSystemMethodHelper", "set alarm IllegalStateException", e);
            }
        } catch (NullPointerException e2) {
            C0NH c0nh2 = this.A01;
            if (c0nh2 != null) {
                c0nh2.softReport("RtiGracefulSystemMethodHelper", "set alarm NullPointerException", e2);
            }
        } catch (SecurityException e3) {
            C18960nH.A0Q("RtiGracefulSystemMethodHelper", e3, "Failed to set alarm");
            C0NH c0nh3 = this.A01;
            if (c0nh3 != null) {
                c0nh3.softReport("RtiGracefulSystemMethodHelper", e3);
            }
        } catch (RuntimeException e4) {
            if (!(e4.getCause() instanceof DeadObjectException)) {
                throw e4;
            }
            C0NH c0nh4 = this.A01;
            if (c0nh4 != null) {
                c0nh4.softReport("RtiGracefulSystemMethodHelper", "set alarm DeadObjectException", e4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A07(BroadcastReceiver broadcastReceiver, Context context) {
        C0NH c0nh;
        try {
            context.unregisterReceiver(broadcastReceiver);
            return true;
        } catch (IllegalArgumentException e) {
            e = e;
            C18960nH.A0R("RtiGracefulSystemMethodHelper", e, "failed to unregisterReceiver");
            c0nh = this.A01;
            if (c0nh != null) {
                return false;
            }
            c0nh.softReport("RtiGracefulSystemMethodHelper", "unregisterReceiver", e);
            return false;
        } catch (SecurityException e2) {
            e = e2;
            C18960nH.A0Q("RtiGracefulSystemMethodHelper", e, "Failed to unregisterReceiver");
            c0nh = this.A01;
            if (c0nh != null) {
            }
        } catch (RuntimeException e3) {
            if (!AnonymousClass001.A1X(e3)) {
                throw e3;
            }
            C0NH c0nh2 = this.A01;
            if (c0nh2 == null) {
                return false;
            }
            c0nh2.softReport("RtiGracefulSystemMethodHelper", "unregisterReceiver DeadObjectException", e3);
            return false;
        }
    }

    public C071709r(C0NH c0nh) {
        this.A01 = c0nh;
    }

    public static boolean A00(AlarmManager alarmManager, Context context) {
        return C0NY.A00(alarmManager, context);
    }

    public Object A02(Context context, Class cls, String str) {
        try {
            Object systemService = context.getSystemService(str);
            if (systemService == null) {
                return null;
            }
            if (cls.isInstance(systemService)) {
                return systemService;
            }
            return null;
        } catch (Exception e) {
            C0NH c0nh = this.A01;
            if (c0nh == null) {
                return null;
            }
            c0nh.softReport("RtiGracefulSystemMethodHelper", AbstractC10760Rg.A0Z("exception in getting system service ", cls.getName()), e);
            return null;
        }
    }
}
