package p000X;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0V8 */
/* loaded from: classes.dex */
public abstract class C0V8 {
    public final C070309c A00;
    public final AnonymousClass119 A01;
    public final Integer A02;

    public abstract Intent A0A(BroadcastReceiver broadcastReceiver, Context context, Intent intent);

    public abstract Intent A0B(Context context, Intent intent, String str);

    public abstract Intent A0C(Context context, Intent intent, String str);

    public abstract C0QS A0D();

    public abstract List A0G(Context context, Intent intent, String str);

    public abstract boolean A0K();

    public abstract boolean A0L(Context context, C07740Cb c07740Cb);

    public static String A04(Intent intent) {
        if (intent == null) {
            return StrictModeDI.empty;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("intent(");
        sbA0k.append("action = ");
        sbA0k.append(intent.getAction());
        sbA0k.append(", data= ");
        sbA0k.append(intent.getData());
        sbA0k.append(", type= ");
        sbA0k.append(intent.getType());
        if (intent.getComponent() != null) {
            sbA0k.append(", component = ");
            sbA0k.append(intent.getComponent());
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            sbA0k.append(", extras = [");
            Iterator itA0z = AnonymousClass001.A0z(extras);
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                sbA0k.append(strA0h);
                sbA0k.append(" = ");
                sbA0k.append(extras.get(strA0h));
                AnonymousClass001.A1G(sbA0k);
            }
            sbA0k.append("]");
        }
        return AnonymousClass001.A0e(")", sbA0k);
    }

    public static void A08(Intent intent, PackageItemInfo packageItemInfo) {
        intent.setComponent(new ComponentName(packageItemInfo.packageName, packageItemInfo.name));
    }

    public List A0F(Context context, Intent intent) {
        return A07(context, intent, 268435456);
    }

    public boolean A0H() {
        Integer num;
        C070309c c070309c = this.A00;
        synchronized (c070309c) {
            num = c070309c.A00;
        }
        return num == C0RG.A0N;
    }

    public boolean A0I() {
        Integer num;
        C070309c c070309c = this.A00;
        synchronized (c070309c) {
            num = c070309c.A00;
        }
        return num == C0RG.A00;
    }

    public C0V8(C070309c c070309c, AnonymousClass119 anonymousClass119, Integer num) {
        this.A00 = c070309c;
        this.A01 = anonymousClass119;
        this.A02 = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Intent A03(List list) {
        Intent[] intentArr = new Intent[AnonymousClass001.A05(list)];
        int i = 0;
        while (i < AnonymousClass001.A05(list)) {
            int i2 = i + 1;
            intentArr[i] = list.get(i2);
            i = i2;
        }
        Intent intentCreateChooser = Intent.createChooser((Intent) list.get(0), "Choose an app to launch.");
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
        return intentCreateChooser;
    }

    public static ArrayList A05(Intent intent, List list) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PackageItemInfo packageItemInfo = (PackageItemInfo) it.next();
            Intent intent2 = new Intent(intent);
            A08(intent2, packageItemInfo);
            intent2.setPackage(packageItemInfo.packageName);
            arrayListA0u.add(intent2);
        }
        return arrayListA0u;
    }

    @NeverInline
    public static List A06(Context context, Intent intent, int i) {
        List listA03 = AbstractC08370Ex.A03(context, intent, i);
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        Iterator it = listA03.iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
            if (activityInfo != null && ((ComponentInfo) activityInfo).applicationInfo != null) {
                arrayListA0u.add(activityInfo);
            }
        }
        return arrayListA0u;
    }

    public static List A07(Context context, Intent intent, int i) {
        boolean zA0V = C24750yX.A0V(context, intent);
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryIntentServices = Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentServices(intent, PackageManager.ResolveInfoFlags.of(i)) : packageManager.queryIntentServices(intent, i);
        if (listQueryIntentServices == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(zA0V ? 1 : 0);
        Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().serviceInfo;
            if (serviceInfo != null && ((ComponentInfo) serviceInfo).applicationInfo != null) {
                arrayListA0u.add(serviceInfo);
            }
        }
        return arrayListA0u;
    }

    public static boolean A09(Context context, Intent intent) {
        String packageName;
        ComponentName component = intent.getComponent();
        if ((component == null || (packageName = component.getPackageName()) == null) && (packageName = intent.getPackage()) == null) {
            return false;
        }
        if (context != null) {
            return packageName.equals(context.getPackageName());
        }
        throw AnonymousClass001.A0L("context is null, did your Fragment destroy activity already?");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    public ArrayList A0E(Context context, Intent intent) {
        ArrayList arrayListA0t;
        ?? A1R;
        String str = intent.getPackage();
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            if (!TextUtils.isEmpty(packageName)) {
                str = packageName;
            }
        }
        try {
            if (TextUtils.isEmpty(str)) {
                C24750yX.A0G(context, 0);
                PackageManager packageManager = context.getPackageManager();
                List<PackageInfo> installedPackages = Build.VERSION.SDK_INT >= 33 ? packageManager.getInstalledPackages(PackageManager.PackageInfoFlags.of(134217728L)) : packageManager.getInstalledPackages(134217728);
                C24750yX.A0F(installedPackages);
                A1R = AnonymousClass177.A1R(installedPackages);
                for (PackageInfo packageInfo : installedPackages) {
                    C24750yX.A0F(packageInfo);
                    A1R.add(new C07740Cb(packageInfo));
                }
            } else {
                C24750yX.A0I(context, str);
                A1R = Collections.singletonList(AbstractC08370Ex.A02(context, str, 134217728));
            }
            arrayListA0t = AnonymousClass001.A0u(A1R.size());
            for (C07740Cb c07740Cb : A1R) {
                if (A0L(context, c07740Cb)) {
                    arrayListA0t.add(c07740Cb);
                }
            }
        } catch (PackageManager.NameNotFoundException | RuntimeException e) {
            this.A01.CqP("BaseIntentScope", "Error querying PackageManager.", e);
            arrayListA0t = AnonymousClass001.A0t();
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(arrayListA0t.size());
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            C07740Cb c07740Cb2 = (C07740Cb) it.next();
            Intent intent2 = new Intent(intent);
            intent2.setPackage(c07740Cb2.A02);
            arrayListA0u.add(intent2);
        }
        return arrayListA0u;
    }

    public boolean A0J() {
        Integer num;
        if (A0I()) {
            return true;
        }
        C070309c c070309c = this.A00;
        synchronized (c070309c) {
            num = c070309c.A00;
        }
        return num == C0RG.A01;
    }

    public C0V8(C070309c c070309c, AnonymousClass119 anonymousClass119) {
        this(c070309c, anonymousClass119, C0RG.A01);
    }
}
