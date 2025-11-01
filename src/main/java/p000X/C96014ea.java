package p000X;

import android.os.Build;
import com.facebook.common.hiddenapis2.ApiExemption;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.4ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96014ea extends AbstractC23570vN {
    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "XiaomiScoutEventFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (Build.VERSION.SDK_INT >= 29) {
            if (!Arrays.asList("xiaomi", "redmi", "poco").contains(Build.BRAND.toLowerCase(Locale.US)) || AbstractC93734aB.A0T(this) == null) {
                return;
            }
            AbstractC93764aE.A0g();
            if (C18N.A1X(C1CO.A08(), 36316787468807852L)) {
                ApiExemption.removeRestriction_DO_NOT_USE();
                try {
                    Class<?> cls = Class.forName("miui.mqsas.sdk.MQSEventManagerDelegate");
                    Method declaredMethod = cls.getDeclaredMethod("getInstance", null);
                    declaredMethod.setAccessible(true);
                    Field fieldA0r = AnonymousClass001.A0r(cls, "mService");
                    Object objInvoke = declaredMethod.invoke(null, null);
                    if (objInvoke != null) {
                        Class<?> type = fieldA0r.getType();
                        ClassLoader classLoaderA0Q = C18O.A0Q(this);
                        Class[] clsArr = {type};
                        C96734fz c96734fz = new C96734fz();
                        c96734fz.A00 = objInvoke;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        fieldA0r.set(objInvoke, Proxy.newProxyInstance(classLoaderA0Q, clsArr, c96734fz));
                    }
                } catch (Throwable th) {
                    A08(th);
                }
            }
        }
    }
}
