package p000X;

import android.content.Context;
import com.facebook.analytics2.logger.interfaces.DefaultHandlerThreadFactory;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* renamed from: X.1Mc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30081Mc {
    public static C30081Mc A09;
    public final Context A07;
    public final ArrayList A03 = new ArrayList();
    public final ArrayList A08 = new ArrayList();
    public final ArrayList A05 = new ArrayList();
    public final ArrayList A04 = new ArrayList();
    public final ArrayList A06 = new ArrayList();
    public final ArrayList A01 = new ArrayList();
    public final ArrayList A00 = new ArrayList();
    public final ArrayList A02 = new ArrayList();

    public C30081Mc(Context context) {
        this.A07 = context;
    }

    public static synchronized C30081Mc A00(Context context) {
        C30081Mc c30081Mc;
        c30081Mc = A09;
        if (c30081Mc == null) {
            c30081Mc = new C30081Mc(context.getApplicationContext());
            A09 = c30081Mc;
        }
        return c30081Mc;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.1Mc) */
    public static synchronized Object A01(C30081Mc c30081Mc, String str, ArrayList arrayList) {
        Object objA03;
        synchronized (c30081Mc) {
            try {
                objA03 = c30081Mc.A03(Class.forName(str), arrayList);
            } catch (ClassNotFoundException e) {
                C18960nH.A0M("ContextConstructorHelper", "Cannot find class: %s", e, str);
                return null;
            }
        }
        return objA03;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.1Mc) */
    public static synchronized Object A02(C30081Mc c30081Mc, String str, ArrayList arrayList) {
        synchronized (c30081Mc) {
            try {
                try {
                    try {
                        try {
                            try {
                                return c30081Mc.A03(Class.forName(str), arrayList);
                            } catch (NoSuchMethodException e) {
                                C18960nH.A0S("ContextConstructorHelper", e, "NoSuchMethodException");
                                return null;
                            } catch (InvocationTargetException e2) {
                                C18960nH.A0S("ContextConstructorHelper", e2, "InvocationTargetException");
                                return null;
                            }
                        } catch (ClassCastException e3) {
                            C18960nH.A0M("ContextConstructorHelper", "ClassCastException, existingInstances size: %d, className: %s", e3, Integer.valueOf(arrayList.size()), str);
                            return null;
                        }
                    } catch (IllegalAccessException e4) {
                        C18960nH.A0S("ContextConstructorHelper", e4, "IllegalAccessException");
                        return null;
                    }
                } catch (InstantiationException e5) {
                    C18960nH.A0S("ContextConstructorHelper", e5, "InstantiationException");
                    return null;
                }
            } catch (ClassNotFoundException e6) {
                C18960nH.A0K("ContextConstructorHelper", "Cannot find class: %s", e6, str);
                return null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        r1 = r5.getConstructor(android.content.Context.class).newInstance(r4.A07);
        r6.add(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized Object A03(Class cls, ArrayList arrayList) {
        Object objNewInstance;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            objNewInstance = arrayList.get(i);
            if (objNewInstance.getClass().equals(cls)) {
                break;
            }
            i++;
        }
        return objNewInstance;
    }

    public C4GN A04(String str) {
        C4GN c4gn = (C4GN) A02(this, str, this.A08);
        if (c4gn != null) {
            return c4gn;
        }
        DefaultHandlerThreadFactory defaultHandlerThreadFactory = new DefaultHandlerThreadFactory();
        C18960nH.A0G("ContextConstructorHelper", "Unable to create instance for HandlerThreadFactory");
        return defaultHandlerThreadFactory;
    }
}
