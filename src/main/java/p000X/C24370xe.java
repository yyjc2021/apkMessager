package p000X;

import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.facebook.nobreak.CrashLoop$LastState;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

/* renamed from: X.0xe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C24370xe {
    public static final C0PM A00 = new C0PM();
    public static final String[] A01 = {"crash_log", "insta_crash_log", "crash_lock", "remedy_log", "app_was_disabled", "ACRA-INSTALLATION", "is_employee", "app_state_logs", "reverb_db.*"};

    @Deprecated(message = "")
    public static C24560y9 A00(Context context, C24370xe c24370xe, int i, int i2) {
        C24560y9 c24560y9;
        boolean z = true;
        if (C0y3.A07) {
            C24750yX.A0C(String.format("Handling crash level %d, previous %d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(i), i2), 2)));
        }
        if (i <= i2) {
            c24560y9 = new C24560y9();
            c24560y9.A01 = false;
            c24560y9.A00 = false;
        } else {
            if (new File(context.getApplicationInfo().dataDir, "flags/is_employee").exists()) {
                try {
                    c24370xe.A05(context, c24370xe.A04(), i);
                } catch (Throwable th) {
                    Log.w("CrashLoopRemedy", "non-fatal error showing notification", th);
                }
            }
            C0y1.A01(context);
            if (i == 1) {
                C0PM c0pm = A00;
                File cacheDir = context.getCacheDir();
                if (cacheDir != null) {
                    c0pm.A00(cacheDir, new String[0]);
                }
            } else if (i == 2) {
                A02(context, c24370xe, new String[0]);
            } else if (i != 3) {
                Log.w("CrashLoopRemedy", AbstractC10760Rg.A0V("unknown remedy level ", i));
                c24560y9 = new C24560y9();
                c24560y9.A01 = false;
                c24560y9.A00 = false;
            } else {
                File file = new File(context.getApplicationInfo().dataDir, "app_was_disabled");
                try {
                    file.createNewFile();
                    if (!file.exists()) {
                        throw AnonymousClass001.A0T("could not disable crash loop: could not create signal file");
                    }
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        C24750yX.A0C(packageManager);
                        ComponentName componentName = new ComponentName(context, (Class<?>) CrashLoop$LastState.class);
                        try {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            AbstractC10770Rh.A00(context, packageManager, arrayListA0t);
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            Iterator it = arrayListA0t.iterator();
                            while (it.hasNext()) {
                                PackageItemInfo packageItemInfo = (PackageItemInfo) it.next();
                                arrayListA0t2.add(new ComponentName(packageItemInfo.packageName, packageItemInfo.name));
                            }
                            Iterator it2 = arrayListA0t2.iterator();
                            while (it2.hasNext()) {
                                ComponentName componentName2 = (ComponentName) it2.next();
                                componentName2.getClassName();
                                packageManager.setComponentEnabledSetting(componentName2, 2, 1);
                            }
                            packageManager.setComponentEnabledSetting(componentName, 2, 1);
                        } catch (PackageManager.NameNotFoundException e) {
                            throw AnonymousClass001.A0U(e);
                        }
                    } catch (RuntimeException e2) {
                        Log.e("CrashLoopRemedy", "unable to disable app entry points", e2);
                    }
                    c24560y9 = new C24560y9();
                    c24560y9.A01 = true;
                    c24560y9.A00 = z;
                } catch (IOException e3) {
                    throw AnonymousClass001.A0U(e3);
                }
            }
            z = false;
            c24560y9 = new C24560y9();
            c24560y9.A01 = true;
            c24560y9.A00 = z;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24560y9;
    }

    public static final void A02(Context context, C24370xe c24370xe, String[] strArr) {
        C24750yX.A0G(strArr, 1);
        String str = context.getApplicationInfo().dataDir;
        C0PM c0pm = A00;
        File fileA0G = AnonymousClass001.A0G(str);
        String[] strArrA06 = c24370xe.A06();
        C24750yX.A0G(strArrA06, 0);
        int length = strArrA06.length;
        int length2 = strArr.length;
        Object[] objArrCopyOf = Arrays.copyOf(strArrA06, length + length2);
        C24750yX.A0C(objArrCopyOf);
        String[] strArr2 = (String[]) objArrCopyOf;
        System.arraycopy(strArr, 0, strArr2, length, length2);
        c0pm.A00(fileA0G, strArr2);
    }

    public static final void A01(Notification.Builder builder, String str) {
        builder.setStyle(new Notification.BigTextStyle().bigText(str));
    }

    @Deprecated(message = "")
    public C24560y9 A03(Context context, int i, int i2) {
        if (C0y3.A07) {
            C24750yX.A0C(String.format("Handling INSTA crash level %d, previous %d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(i), i2), 2)));
        }
        return A00(context, this, i, i2);
    }

    public String A04() {
        return "Default Crash Loop Remedy";
    }

    public void A05(Context context, String str, int i) {
        String str2;
        Locale locale = Locale.US;
        if (i == 1) {
            str2 = "cleared caches";
        } else if (i == 2) {
            str2 = "cleared data and logged out";
        } else if (i != 3) {
            str2 = String.format(locale, "??? %s", Arrays.copyOf(AnonymousClass001.A1Z(i), 1));
            C24750yX.A0C(str2);
        } else {
            str2 = "disabled auto-start";
        }
        String str3 = String.format(locale, "[employee only] %s using class %s in process %s.", Arrays.copyOf(new Object[]{str2, str, C17890lF.A00().A00}, 3));
        C24750yX.A0C(str3);
        Notification.Builder smallIcon = new Notification.Builder(context).setWhen(System.currentTimeMillis()).setContentTitle("[fb] crash mitigation applied").setContentText(str3).setSmallIcon(R.drawable.ic_delete);
        C24750yX.A0C(smallIcon);
        smallIcon.setShowWhen(true);
        A01(smallIcon, str3);
        Notification notification = smallIcon.getNotification();
        Object systemService = context.getSystemService("notification");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(1, notification);
    }

    public String[] A06() {
        return A01;
    }
}
