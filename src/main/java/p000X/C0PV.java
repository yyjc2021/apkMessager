package p000X;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.rti.push.service.FbnsServiceDelegate;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0PV */
/* loaded from: classes.dex */
public abstract class C0PV {
    public static void A01(Context context, C072109v c072109v, String str, String str2, boolean z) {
        if (TextUtils.isEmpty("256002347743983")) {
            throw AnonymousClass001.A0L("Missing appId");
        }
        if (context.getPackageName().equals(str)) {
            ComponentName componentName = new ComponentName(context, str2);
            context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            componentName.getShortClassName();
        }
        Intent intentA08 = AnonymousClass001.A08("com.facebook.rti.fbns.intent.REGISTER");
        intentA08.setComponent(new ComponentName(str, str2));
        intentA08.putExtra("pkg_name", context.getPackageName());
        intentA08.putExtra("appid", "256002347743983");
        if (z) {
            intentA08.putExtra("local_generation", true);
        }
        intentA08.putExtra("push_renew_trigger", XplatRemoteAsset.UNKNOWN);
        AbstractC072209w.A00(intentA08, c072109v);
    }

    public static void A02(Context context, C0Q1 c0q1, String str, String str2, String str3, String str4, boolean z) {
        if (z && context.getPackageName().equals(str3)) {
            ComponentName componentName = new ComponentName(context, str);
            context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            componentName.getShortClassName();
        }
        ComponentName componentName2 = new ComponentName(str3, str);
        Intent intentA08 = AnonymousClass001.A08(str4);
        intentA08.setComponent(componentName2);
        if (str2 != null) {
            intentA08.putExtra("caller", str2);
        }
        if (c0q1 != null) {
            String str5 = c0q1.A03;
            if (str5 != null) {
                intentA08.putExtra("caller", str5);
            }
            long j = c0q1.A00;
            if (j != 0) {
                intentA08.putExtra("EXPIRED_SESSION", j);
            }
            Boolean bool = c0q1.A01;
            if (bool != null) {
                intentA08.putExtra("EXPLICIT_DELIVERY_ACK", bool);
            }
            Integer num = c0q1.A02;
            if (num != null) {
                intentA08.putExtra("DELIVERY_RETRY_INTERVAL", num);
            }
        }
        C072009u c072009u = C072009u.A00;
        if (context != null) {
            AbstractC072209w.A00(intentA08, new C072109v(context, null, c072009u, null));
        } else {
            C11M.A01(context);
            throw C0RU.createAndThrow();
        }
    }

    public static void A00(Context context) throws SecurityException {
        String strA05 = FbnsServiceDelegate.A05(context.getPackageName());
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, strA05));
            if (componentEnabledSetting == 1 || componentEnabledSetting == 0) {
                String packageName = context.getPackageName();
                C071709r c071709r = C071709r.A02;
                try {
                    List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) c071709r.A02(context, ActivityManager.class, "activity")).getRunningServices(Integer.MAX_VALUE);
                    if (runningServices != null) {
                        Iterator<ActivityManager.RunningServiceInfo> it = runningServices.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ActivityManager.RunningServiceInfo next = it.next();
                            String className = next.service.getClassName();
                            String packageName2 = next.service.getPackageName();
                            if (strA05.equals(className) && packageName.equals(packageName2)) {
                                if (next.started) {
                                    Intent intentA08 = AnonymousClass001.A08("Orca.STOP");
                                    intentA08.setComponent(new ComponentName(context.getPackageName(), strA05));
                                    AbstractC072209w.A00(intentA08, new C072109v(context, null, C072009u.A00, null));
                                }
                            }
                        }
                    }
                } catch (NullPointerException e) {
                    C18960nH.A0Q("RtiGracefulSystemMethodHelper", e, "Failed to getRunningServices");
                    C0NH c0nh = c071709r.A01;
                    if (c0nh != null) {
                        c0nh.softReport("RtiGracefulSystemMethodHelper", "getRunningServices", e);
                    }
                }
                ComponentName componentName = new ComponentName(context, strA05);
                context.getPackageManager().setComponentEnabledSetting(componentName, 2, 1);
                componentName.getShortClassName();
            }
        } catch (Exception unused) {
        }
    }
}
