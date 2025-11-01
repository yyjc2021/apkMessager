package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

/* renamed from: X.0rA */
/* loaded from: classes.dex */
public abstract class AbstractServiceC21140rA extends C0T4 {
    public static void A01(Context context, Intent intent, Class cls) {
        A02(context, intent, cls, 1);
    }

    public abstract void A07(Intent intent);

    public static void A02(final Context context, final Intent intent, final Class cls, final int i) {
        try {
            ComponentName componentName = new ComponentName(context, (Class<?>) cls);
            C24750yX.A0G(context, 0);
            PackageManager packageManager = context.getPackageManager();
            if ((Build.VERSION.SDK_INT >= 33 ? packageManager.getServiceInfo(componentName, PackageManager.ComponentInfoFlags.of(0L)) : packageManager.getServiceInfo(componentName, 0)) == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            C0T3.A00(context, intent, cls, cls.getName().hashCode());
        } catch (PackageManager.NameNotFoundException unused) {
            if (i != 5) {
                AnonymousClass001.A09().postDelayed(new Runnable() { // from class: X.0rB
                    public static final String __redex_internal_original_name = "PublicBaseJobIntentServiceWithSwitchOff$1";

                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractServiceC21140rA.A02(context, intent, cls, i + 1);
                    }
                }, 15000L);
            }
        }
    }

    @Override // p000X.C0T3
    public final void A05(Intent intent) {
        if (C07950Cz.A03().A04(this, intent, this)) {
            A07(intent);
        }
    }
}
