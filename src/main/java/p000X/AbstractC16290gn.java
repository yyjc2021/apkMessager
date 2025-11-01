package p000X;

import android.os.Binder;
import android.os.Build;
import android.os.IInterface;
import com.facebook.common.binderhooker.BinderHook;
import com.facebook.common.binderhooker.NativeBinderHooker;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.0gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC16290gn {
    public static final C09990Nr A00 = C09990Nr.A00("BinderHooker");
    public static final boolean A01 = AbstractC16300go.A00;

    public static boolean A01(Class cls, Set set) {
        if (cls != null && !Object.class.equals(cls)) {
            if (IInterface.class.equals(cls)) {
                return true;
            }
            boolean zA01 = A01(cls.getSuperclass(), set);
            Class<?>[] interfaces = cls.getInterfaces();
            int i = 0;
            while (true) {
                if (i >= interfaces.length) {
                    if (zA01) {
                        break;
                    }
                } else {
                    if (zA01) {
                        break;
                    }
                    zA01 |= A01(interfaces[i], set);
                    i++;
                }
            }
            if (cls.isInterface()) {
                set.add(cls);
            }
        }
        return false;
    }

    public static C16280gm A00(Binder binder, BinderHook binderHook) {
        boolean z;
        if (binderHook == null) {
            throw AnonymousClass001.A0L("neither binder nor binder hook can be null");
        }
        if (!A01) {
            A00.A08("Cannot hook a binder since Android %d is not currently supported", AnonymousClass001.A1Z(Build.VERSION.SDK_INT));
            return null;
        }
        Class<?> cls = binder.getClass();
        Class<?> cls2 = binderHook.getClass();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A01(cls, hashSetA0x);
        hashSetA0x.toString();
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        A01(cls2, hashSetA0x2);
        hashSetA0x2.toString();
        HashSet hashSet = new HashSet(hashSetA0x.size());
        Iterator it = hashSetA0x.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!hashSetA0x2.contains(next)) {
                hashSet.add(next);
            }
        }
        if (hashSet.size() > 0) {
            z = true;
            hashSet.size();
            hashSet.toString();
        } else {
            z = false;
            hashSetA0x.toString();
        }
        binderHook.setShouldTransparentlyConvert(z);
        long jHookBinder = NativeBinderHooker.hookBinder(binder, binderHook);
        if (jHookBinder == 0) {
            return null;
        }
        C16280gm c16280gm = new C16280gm();
        c16280gm.A00 = jHookBinder;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c16280gm;
    }
}
