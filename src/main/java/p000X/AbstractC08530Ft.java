package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.WeakHashMap;

/* renamed from: X.0Ft */
/* loaded from: classes.dex */
public abstract class AbstractC08530Ft {
    public static void A05(BroadcastReceiver broadcastReceiver, Context context, IntentFilter intentFilter, Handler handler, int i) {
        int i2 = i & 4;
        if ((i & 2) == 0) {
            if (i2 == 0) {
                throw AnonymousClass001.A0L("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
            }
        } else if (i2 != 0) {
            throw AnonymousClass001.A0L("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        if (Build.VERSION.SDK_INT >= 33) {
            C0TD.A00(broadcastReceiver, context, intentFilter, handler, i);
        } else if (i2 != 0) {
            context.registerReceiver(broadcastReceiver, intentFilter, A04(context), handler);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, null, handler, 0);
        }
    }

    public static int A00(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : C55322dd.A00(context).A02() ? 0 : -1;
        }
        throw AnonymousClass001.A0R("permission must be non-null");
    }

    public static C09460Kw A03(Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            return C09460Kw.A00(AbstractC41154Jd4.A00(context));
        }
        Object objA00 = AbstractC68753Cy.A00(context);
        if (objA00 == null) {
            return C09460Kw.A01;
        }
        LocaleList localeListA00 = JBK.A00(objA00);
        C09460Kw c09460Kw = C09460Kw.A01;
        return new C09460Kw(new C09730Mi(localeListA00));
    }

    public static Context A01(Context context) {
        C09460Kw c09460KwA03 = A03(context);
        if (Build.VERSION.SDK_INT <= 32) {
            LocaleList localeList = ((C09730Mi) c09460KwA03.A00).A00;
            if (!localeList.isEmpty()) {
                Configuration configuration = new Configuration(context.getResources().getConfiguration());
                configuration.setLocales(localeList);
                return context.createConfigurationContext(configuration);
            }
        }
        return context;
    }

    public static ColorStateList A02(Context context, int i) {
        WeakHashMap weakHashMap;
        ColorStateList colorStateList;
        C0TL c0tl;
        Resources.Theme theme;
        Resources resources = context.getResources();
        Resources.Theme theme2 = context.getTheme();
        C0NK c0nk = new C0NK(theme2, resources);
        Object obj = C0NA.A00;
        synchronized (obj) {
            weakHashMap = C0NA.A02;
            SparseArray sparseArray = (SparseArray) weakHashMap.get(c0nk);
            if (sparseArray == null || sparseArray.size() <= 0 || (c0tl = (C0TL) sparseArray.get(i)) == null) {
                colorStateList = null;
            } else if (!c0tl.A02.equals(c0nk.A01.getConfiguration()) || (!((theme = c0nk.A00) == null && c0tl.A00 == 0) && (theme == null || c0tl.A00 != theme.hashCode()))) {
                sparseArray.remove(i);
                colorStateList = null;
            } else {
                colorStateList = c0tl.A01;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ColorStateList colorStateListA00 = C0NA.A00(theme2, resources, i);
        if (colorStateListA00 == null) {
            return resources.getColorStateList(i, theme2);
        }
        synchronized (obj) {
            SparseArray sparseArray2 = (SparseArray) weakHashMap.get(c0nk);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                weakHashMap.put(c0nk, sparseArray2);
            }
            sparseArray2.append(i, new C0TL(colorStateListA00, c0nk.A01.getConfiguration(), theme2));
        }
        return colorStateListA00;
    }

    public static String A04(Context context) {
        String strA0Z = AbstractC10760Rg.A0Z(context.getPackageName(), ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION");
        if (C8M4.A00(context, strA0Z) == 0) {
            return strA0Z;
        }
        throw AnonymousClass001.A0T(AbstractC10760Rg.A0k("Permission ", strA0Z, " is required by your application to receive broadcasts, please add it to your manifest"));
    }
}
