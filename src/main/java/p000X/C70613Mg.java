package p000X;

import android.app.Activity;
import android.app.ActivityThread;
import android.os.Build;
import com.facebook.common.hiddenapis2.ApiExemption;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Mg */
/* loaded from: classes2.dex */
public final class C70613Mg {
    public static Field A00;
    public static Field A01;
    public static C3Ap A02;
    public static C70613Mg A03;
    public static final boolean A05 = C18O.A1U(Build.VERSION.SDK_INT, 30);
    public static final C0M4 A04 = new C056602h(new L70(4));

    public static Activity A00() {
        ActivityThread activityThreadCurrentActivityThread = ActivityThread.currentActivityThread();
        if (activityThreadCurrentActivityThread != null) {
            try {
                Field declaredField = ActivityThread.class.getDeclaredField("mActivities");
                declaredField.setAccessible(true);
                Map map = (Map) declaredField.get(activityThreadCurrentActivityThread);
                if (map != null && !map.isEmpty()) {
                    Iterator itA0u = C18O.A0u(map);
                    while (itA0u.hasNext()) {
                        Object next = itA0u.next();
                        if (next != null) {
                            C3Ap c3Ap = A02;
                            if (c3Ap == null) {
                                c3Ap = new C3Ap();
                                Class<?> cls = next.getClass();
                                Field declaredField2 = cls.getDeclaredField("paused");
                                c3Ap.A01 = declaredField2;
                                declaredField2.setAccessible(true);
                                Field declaredField3 = cls.getDeclaredField("activity");
                                c3Ap.A00 = declaredField3;
                                declaredField3.setAccessible(true);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                A02 = c3Ap;
                            }
                            if (!c3Ap.A01.getBoolean(next)) {
                                return (Activity) A02.A00.get(next);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                InterfaceC09250Jq interfaceC09250JqA01 = C274519k.A00().A01("RefActivityThread.getCurrentActivity");
                interfaceC09250JqA01.CxF(th);
                interfaceC09250JqA01.report();
                return null;
            }
        }
        return null;
    }

    public static C70613Mg A01() {
        AnonymousClass066.A07(AnonymousClass001.A1U(A04.get()), "Check isSupported() before call get() or use getOrNull() instead");
        C70613Mg c70613Mg = A03;
        if (c70613Mg != null) {
            return c70613Mg;
        }
        C70613Mg c70613Mg2 = new C70613Mg();
        A03 = c70613Mg2;
        return c70613Mg2;
    }

    public static /* synthetic */ Boolean A02() {
        Field declaredField;
        try {
            if (ApiExemption.removeRestriction_DO_NOT_USE() && !AnonymousClass001.A1U(C274519k.A00().A01.get())) {
                ActivityThread activityThreadCurrentActivityThread = ActivityThread.currentActivityThread();
                if (Build.VERSION.SDK_INT < 29) {
                    Field declaredField2 = ActivityThread.class.getDeclaredField(AnonymousClass000.A00(247));
                    A00 = declaredField2;
                    declaredField2.setAccessible(true);
                    Object obj = A00.get(activityThreadCurrentActivityThread);
                    if (obj != null) {
                        declaredField = obj.getClass().getDeclaredField("mLastProcessState");
                        A01 = declaredField;
                    }
                    return true;
                }
                declaredField = ActivityThread.class.getDeclaredField("mLastProcessState");
                A01 = declaredField;
                declaredField.setAccessible(true);
                return true;
            }
            return false;
        } catch (Throwable th) {
            InterfaceC09250Jq interfaceC09250JqA01 = C274519k.A00().A01("RefActivityThread.ensureInit");
            interfaceC09250JqA01.CxF(th);
            interfaceC09250JqA01.report();
            return false;
        }
    }

    public boolean A03() {
        int i = -1;
        if (A01 != null) {
            try {
                ActivityThread activityThreadCurrentActivityThread = ActivityThread.currentActivityThread();
                if (Build.VERSION.SDK_INT >= 29) {
                    i = A01.getInt(activityThreadCurrentActivityThread);
                } else {
                    Field field = A00;
                    if (field != null) {
                        i = A01.getInt(field.get(activityThreadCurrentActivityThread));
                    }
                }
            } catch (Throwable th) {
                InterfaceC09250Jq interfaceC09250JqA01 = C274519k.A00().A01("RefActivityThread.readCurrentProcesState");
                interfaceC09250JqA01.CxF(th);
                interfaceC09250JqA01.report();
            }
        }
        int i2 = 2;
        if (A05) {
            if (i == 2) {
                return true;
            }
            i2 = 3;
        }
        return i == i2;
    }
}
