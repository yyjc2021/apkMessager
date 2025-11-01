package p000X;

import android.os.Build;
import android.os.Handler;
import com.facebook.common.hiddenapis2.ApiExemption;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedList;

/* renamed from: X.4fi */
/* loaded from: classes4.dex */
public abstract class AbstractC96574fi {
    public static Object A00;
    public static LinkedList A01;
    public static Handler A02;
    public static Field A03;
    public static Field A04;
    public static final C0M4 A05 = new C056602h(new C187288rW(1));

    public static Handler A00() {
        AnonymousClass066.A07(A04(), "Check RefQueuedWork.isSupported() first");
        Handler handler = A02;
        handler.getClass();
        return handler;
    }

    public static /* synthetic */ Boolean A01() throws NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            if (ApiExemption.removeRestriction_DO_NOT_USE() && !AnonymousClass001.A1U(C274519k.A00().A01.get())) {
                Class<?> cls = Class.forName("android.app.QueuedWork");
                Field declaredField = cls.getDeclaredField("sHandler");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(null);
                A02 = handler;
                if (handler == null) {
                    Method declaredMethod = cls.getDeclaredMethod("getHandler", null);
                    declaredMethod.setAccessible(true);
                    Handler handler2 = (Handler) declaredMethod.invoke(null, null);
                    A02 = handler2;
                    if (handler2 == null) {
                        C274519k.A00().A01("RefQueuedWork.NullField_sHandle").report();
                        return false;
                    }
                }
                A00 = AnonymousClass001.A0r(cls, "sLock").get(null);
                Field declaredField2 = cls.getDeclaredField("sWork");
                A04 = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("sFinishers");
                A03 = declaredField3;
                declaredField3.setAccessible(true);
                return true;
            }
            return false;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e) {
            InterfaceC09250Jq interfaceC09250JqA01 = C274519k.A00().A01("RefQueuedWork");
            interfaceC09250JqA01.A8a("sdk_int", Build.VERSION.SDK_INT);
            interfaceC09250JqA01.CxF(e);
            interfaceC09250JqA01.report();
            return false;
        }
    }

    public static LinkedList A02() {
        if (!A04()) {
            throw AnonymousClass001.A0P("Check RefQueuedWork.isSupported() first");
        }
        Field field = A04;
        field.getClass();
        return (LinkedList) field.get(null);
    }

    public static void A03(LinkedList linkedList, LinkedList linkedList2) {
        if (!A04()) {
            throw AnonymousClass001.A0P("Check RefQueuedWork.isSupported() first");
        }
        Object obj = A00;
        obj.getClass();
        synchronized (obj) {
            Field field = A04;
            field.getClass();
            field.set(null, linkedList);
            Field field2 = A03;
            field2.getClass();
            field2.set(null, linkedList2);
            A01 = linkedList;
        }
    }

    public static boolean A04() {
        return ((Boolean) A05.get()).booleanValue();
    }
}
