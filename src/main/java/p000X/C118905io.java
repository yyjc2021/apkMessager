package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5io */
/* loaded from: classes4.dex */
public final class C118905io {
    public static volatile C7TE A00;
    public static volatile List A01;

    public static int A00(Context context) {
        if (context != null) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getMaxShortcutCountPerActivity();
        }
        C06D.A02(context);
        throw C0RU.createAndThrow();
    }

    public static C7TE A01(Context context) {
        if (A00 == null) {
            try {
                A00 = (C7TE) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, C118905io.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
            } catch (Exception unused) {
            }
            if (A00 == null) {
                A00 = new C7C5();
            }
        }
        return A00;
    }

    public static ArrayList A02(Context context) {
        List<ShortcutInfo> dynamicShortcuts = ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getDynamicShortcuts();
        ArrayList arrayList = new ArrayList(dynamicShortcuts.size());
        Iterator<ShortcutInfo> it = dynamicShortcuts.iterator();
        while (it.hasNext()) {
            arrayList.add(new C122095oz(context, it.next()).A00());
        }
        return arrayList;
    }

    public static List A03(Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Bundle bundle;
        String string;
        if (A01 == null) {
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("androidx.core.content.pm.SHORTCUT_LISTENER");
            intent.setPackage(context.getPackageName());
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 128).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && (bundle = ((PackageItemInfo) activityInfo).metaData) != null && (string = bundle.getString("androidx.core.content.pm.shortcut_listener_impl")) != null) {
                    try {
                        Class.forName(string, false, C118905io.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
                        arrayList.add(null);
                    } catch (Exception unused) {
                    }
                }
            }
            if (A01 == null) {
                A01 = arrayList;
            }
        }
        return A01;
    }

    public static List A04(List list) {
        if (Build.VERSION.SDK_INT > 32) {
            return list;
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C122045os c122045os = (C122045os) it.next();
            if ((c122045os.A01 & 1) != 0) {
                arrayListA0v.remove(c122045os);
            }
        }
        return arrayListA0v;
    }

    public static void A05(Context context, C122045os c122045os) {
        List<C122045os> listA0t;
        if (context == null) {
            C06D.A02(context);
            throw C0RU.createAndThrow();
        }
        int i = Build.VERSION.SDK_INT;
        if (i <= 32 && (c122045os.A01 & 1) != 0) {
            Iterator it = A03(context).iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("onShortcutAdded");
            }
            return;
        }
        int iA00 = A00(context);
        if (iA00 != 0) {
            if (i <= 29) {
                A08(context, c122045os);
                ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
                if (shortcutManager.isRateLimitingActive()) {
                    return;
                }
                List<ShortcutInfo> dynamicShortcuts = shortcutManager.getDynamicShortcuts();
                if (dynamicShortcuts.size() >= iA00) {
                    int rank = -1;
                    String id = null;
                    for (ShortcutInfo shortcutInfo : dynamicShortcuts) {
                        if (shortcutInfo.getRank() > rank) {
                            id = shortcutInfo.getId();
                            rank = shortcutInfo.getRank();
                        }
                    }
                    shortcutManager.removeDynamicShortcuts(AbstractC93744aC.A0y(id));
                }
                shortcutManager.addDynamicShortcuts(Arrays.asList(c122045os.A01()));
            } else {
                ((ShortcutManager) context.getSystemService(ShortcutManager.class)).pushDynamicShortcut(c122045os.A01());
            }
            C7TE c7teA01 = A01(context);
            try {
                boolean z = c7teA01 instanceof ShortcutInfoCompatSaverImpl;
                if (z) {
                    ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) c7teA01;
                    listA0t = (List) shortcutInfoCompatSaverImpl.A05.submit(new CallableC44824L7g(shortcutInfoCompatSaverImpl, 0)).get();
                } else {
                    listA0t = AnonymousClass001.A0t();
                }
                if (listA0t.size() >= iA00) {
                    int i2 = -1;
                    String str = null;
                    for (C122045os c122045os2 : listA0t) {
                        int i3 = c122045os2.A02;
                        if (i3 > i2) {
                            str = c122045os2.A0D;
                            i2 = i3;
                        }
                    }
                    List listAsList = Arrays.asList(str);
                    if (z) {
                        ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) c7teA01;
                        ArrayList arrayListA0v = AnonymousClass001.A0v(listAsList);
                        shortcutInfoCompatSaverImpl2.A05.submit(new RunnableC122575pp(new C0I5(), shortcutInfoCompatSaverImpl2, arrayListA0v));
                    }
                }
                c7teA01.A01(Arrays.asList(c122045os));
                Iterator it2 = A03(context).iterator();
                if (it2.hasNext()) {
                    it2.next();
                    throw AnonymousClass001.A0R("onShortcutAdded");
                }
            } catch (Exception unused) {
                Iterator it3 = A03(context).iterator();
                if (it3.hasNext()) {
                    it3.next();
                    throw AnonymousClass001.A0R("onShortcutAdded");
                }
            } catch (Throwable th) {
                Iterator it4 = A03(context).iterator();
                if (it4.hasNext()) {
                    it4.next();
                    throw AnonymousClass001.A0R("onShortcutAdded");
                }
                A06(context, c122045os.A0D);
                throw th;
            }
            A06(context, c122045os.A0D);
        }
    }

    public static void A06(Context context, String str) {
        if (str == null) {
            C06D.A02(str);
            throw C0RU.createAndThrow();
        }
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).reportShortcutUsed(str);
        Iterator it = A03(context).iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onShortcutUsageReported");
        }
    }

    public static void A07(Context context, List list) {
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeDynamicShortcuts(list);
        C7TE c7teA01 = A01(context);
        if (c7teA01 instanceof ShortcutInfoCompatSaverImpl) {
            ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) c7teA01;
            ArrayList arrayListA0v = AnonymousClass001.A0v(list);
            shortcutInfoCompatSaverImpl.A05.submit(new RunnableC122575pp(new C0I5(), shortcutInfoCompatSaverImpl, arrayListA0v));
        }
        Iterator it = A03(context).iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onShortcutRemoved");
        }
    }

    public static boolean A08(Context context, C122045os c122045os) {
        Bitmap bitmapDecodeStream;
        IconCompat iconCompatA01;
        IconCompat iconCompat = c122045os.A09;
        if (iconCompat != null) {
            int i = iconCompat.A02;
            if (i != 6 && i != 4) {
                return true;
            }
            InputStream inputStreamA06 = iconCompat.A06(context);
            if (inputStreamA06 != null && (bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamA06)) != null) {
                if (i == 6) {
                    iconCompatA01 = new IconCompat(5);
                    iconCompatA01.A06 = bitmapDecodeStream;
                } else {
                    iconCompatA01 = IconCompat.A01(bitmapDecodeStream);
                }
                c122045os.A09 = iconCompatA01;
                return true;
            }
        }
        return false;
    }

    public static boolean A09(Context context, List list) {
        int i = Build.VERSION.SDK_INT;
        if (i <= 32) {
            list = A04(list);
            if (i <= 29) {
                Iterator it = AnonymousClass001.A0v(list).iterator();
                while (it.hasNext()) {
                    C122045os c122045os = (C122045os) it.next();
                    if (!A08(context, c122045os)) {
                        list.remove(c122045os);
                    }
                }
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayListA0t.add(((C122045os) it2.next()).A01());
        }
        if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).addDynamicShortcuts(arrayListA0t)) {
            return false;
        }
        A01(context).A01(list);
        Iterator it3 = A03(context).iterator();
        if (!it3.hasNext()) {
            return true;
        }
        it3.next();
        throw AnonymousClass001.A0R("onShortcutAdded");
    }
}
