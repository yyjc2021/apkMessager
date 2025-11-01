package com.facebook.common.activitythreadhook;

import android.os.Binder;
import com.facebook.common.binderhooker.BinderHook;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C09990Nr;
import p000X.C17100jd;
import p000X.C17130jg;
import p000X.C17140ji;
import p000X.C17630kk;
import p000X.C17790l1;
import p000X.C17820l4;
import p000X.EnumC17120jf;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public class IApplicationThreadFactory {
    public static Class A01;
    public static boolean A02;
    public static final C09990Nr A03 = C09990Nr.A00("IApplicationThreadFactory");
    public static final Object A04 = AnonymousClass001.A0S();
    public static volatile IApplicationThreadFactory A05;
    public final C17140ji A00;

    public static IApplicationThreadFactory A00(C17140ji c17140ji) {
        IApplicationThreadFactory iApplicationThreadFactory = A05;
        if (iApplicationThreadFactory != null) {
            return iApplicationThreadFactory;
        }
        synchronized (A04) {
            if (A05 != null) {
                return A05;
            }
            A05 = new IApplicationThreadFactory(c17140ji);
            return A05;
        }
    }

    public static Class A01(C17140ji c17140ji) throws ClassNotFoundException {
        EnumC17120jf enumC17120jf = EnumC17120jf.A00;
        Class clsA0K = c17140ji.A0K(enumC17120jf, "com.facebook.common.activitythreadhook.IApplicationThreadBinderHookWrapper");
        if (clsA0K == null) {
            String strA03 = A03();
            if ("com.facebook.common.activitythreadhook".equals(strA03) || (clsA0K = c17140ji.A0K(enumC17120jf, AbstractC10760Rg.A0k(strA03, ".", "IApplicationThreadBinderHookWrapper"))) == null) {
                return null;
            }
        }
        return clsA0K;
    }

    public static Class A02(C17140ji c17140ji) throws ClassNotFoundException {
        boolean z = A02;
        Class cls = A01;
        if (z) {
            return cls;
        }
        Class clsA01 = A01(c17140ji);
        A01 = clsA01;
        A02 = true;
        return clsA01;
    }

    public static String A03() {
        String name = IApplicationThreadFactory.class.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            return name.substring(0, iLastIndexOf);
        }
        throw AnonymousClass001.A0T(String.format("Cannot deduce package name from name %s", name));
    }

    public BinderHook A04(Binder binder, BinderHook binderHook) throws Exception {
        C09990Nr c09990Nr = A03;
        binderHook.getInterfaceDescriptor();
        Class<?> cls = binderHook.getClass();
        Class clsA02 = A02(this.A00);
        if (clsA02 == null) {
            c09990Nr.A08("Failled to construct an AppThreadWrapper %s for binder hook %s.", "IApplicationThreadBinderHookWrapper", binderHook.getInterfaceDescriptor());
            return null;
        }
        try {
            C17130jg c17130jg = new C17130jg();
            c17130jg.A00 = BinderHook.class;
            c17130jg.A01 = binderHook;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C17130jg c17130jg2 = new C17130jg();
            c17130jg2.A00 = Binder.class;
            c17130jg2.A01 = binder;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object objA05 = C17140ji.A05(clsA02, c17130jg, c17130jg2);
            if (objA05 == null) {
                throw new C17100jd(String.format("Could not construct cls %s because we got a null instance..", clsA02));
            }
            String name = BinderHook.class.getName();
            Class<?> cls2 = objA05.getClass();
            try {
                if (!BinderHook.class.isAssignableFrom(cls2)) {
                    throw new ClassCastException(String.format("Class %s is not assignable from %s. Cls Id: %s", name, cls2.getName(), clsA02));
                }
                BinderHook binderHook2 = (BinderHook) objA05;
                boolean zA1S = AnonymousClass001.A1S(binderHook2);
                Object[] objArr = {binderHook2 == null ? "<UNDEFINED CLASS>" : AnonymousClass001.A0Y(binderHook2)};
                C17820l4 c17820l4 = C17630kk.A05;
                C17820l4 c17820l42 = C17790l1.A02;
                C17820l4.A02(C17630kk.A05, 103, Boolean.valueOf(zA1S), null, c17820l42.A03 != null ? C17820l4.A01(c17820l42, "(cls: %s)", objArr, 0, 0) : C17820l4.A02(c17820l42, "(cls: %s)", objArr));
                binderHook.getInterfaceDescriptor();
                return binderHook2;
            } catch (ClassCastException e) {
                throw new C17100jd(String.format("Could not construct cls %s because %s is not a base class.", clsA02, name), e);
            }
        } catch (C17100jd e2) {
            c09990Nr.A0B(e2, "Cannot construct AppThread wrapper %s for binder hook %s (cls: %s).", clsA02, binderHook.getInterfaceDescriptor(), cls);
            return null;
        }
    }

    public IApplicationThreadFactory(C17140ji c17140ji) {
        this.A00 = c17140ji;
    }
}
