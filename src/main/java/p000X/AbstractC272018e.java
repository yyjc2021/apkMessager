package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.18e */
/* loaded from: classes2.dex */
public abstract class AbstractC272018e {
    public static final ThreadLocal A00 = new ThreadLocal() { // from class: X.18g
        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return new C272318h();
        }
    };

    public static Context A00() {
        InterfaceC76673fl interfaceC76673flA00;
        C272318h c272318h = (C272318h) A00.get();
        return (c272318h == null || (interfaceC76673flA00 = c272318h.A00()) == null) ? FbInjector.A00() : interfaceC76673flA00.At9();
    }

    public static InterfaceC76673fl A01(InterfaceC76673fl interfaceC76673fl) {
        InterfaceC76673fl interfaceC76673flA00;
        if (interfaceC76673fl != null) {
            return interfaceC76673fl;
        }
        C272318h c272318h = (C272318h) A00.get();
        return (c272318h == null || (interfaceC76673flA00 = c272318h.A00()) == null) ? C272518j.A01() : interfaceC76673flA00;
    }

    public static C271918d A02(int i) {
        return new C271918d(i);
    }

    public static C271918d A03(Context context, int i) {
        return new C271918d(context, i);
    }

    public static C9XQ A04(InterfaceC76673fl interfaceC76673fl, int i) {
        int iIntValue = ((A0M) C17L.A03(i, FbInjector.get(FbInjector.A00()).BC1(), null)).A00.intValue();
        C271918d c271918d = iIntValue != -1 ? interfaceC76673fl != null ? new C271918d(interfaceC76673fl, iIntValue) : C271918d.A00(iIntValue) : null;
        C9XQ c9xq = new C9XQ();
        c9xq.mLazyInjection = c271918d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9xq;
    }

    public static Object A05(int i) {
        return A08(null, C272518j.A01(), i);
    }

    @NeverInline
    public static Object A06(int i) {
        return A08(null, null, i);
    }

    public static Object A07(Context context, int i) {
        return A08(context, null, i);
    }

    public static Object A08(Context context, InterfaceC76673fl interfaceC76673fl, int i) throws Throwable {
        C272318h c272318hARv;
        InterfaceC76673fl interfaceC76673fl2 = (InterfaceC76673fl) (context != null ? FbInjector.get(context) : A01(interfaceC76673fl));
        A0F(interfaceC76673fl2);
        try {
            c272318hARv = interfaceC76673fl2.ARv();
            try {
                Object objA03 = C17L.A03(i, interfaceC76673fl2.BC1(), null);
                if (objA03 == null) {
                    C1BR.A00.add(Integer.valueOf(i));
                }
                A0D();
                c272318hARv.A01();
                return objA03;
            } catch (Throwable th) {
                th = th;
                A0D();
                c272318hARv.A01();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c272318hARv = null;
        }
    }

    public static Object A09(InterfaceC76673fl interfaceC76673fl, int i) {
        return A08(null, interfaceC76673fl, i);
    }

    public static Set A0A(int i) {
        return (Set) A08(null, C272518j.A01(), i);
    }

    public static Set A0B(Context context, int i) {
        return (Set) A08(context, null, i);
    }

    public static Set A0C(InterfaceC76673fl interfaceC76673fl, int i) {
        return (Set) A08(null, interfaceC76673fl, i);
    }

    public static void A0D() {
        try {
            ((C272318h) A00.get()).A01();
        } catch (IllegalStateException e) {
            AbstractC056702i.A00();
            throw e;
        }
    }

    @NeverInline
    public static void A0E(int i) {
        new C271918d((InterfaceC76673fl) null, i);
    }

    public static void A0F(C45U c45u) {
        C272318h c272318h = (C272318h) A00.get();
        c272318h.A00.add(c45u.BBz());
    }

    public static boolean A0G(C0M4 c0m4) {
        if (c0m4 == null) {
            return false;
        }
        if (c0m4 instanceof InterfaceC76683fm) {
            return ((InterfaceC76683fm) c0m4).BaP();
        }
        return true;
    }
}
