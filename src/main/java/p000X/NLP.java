package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.ProxyInfo;
import android.util.ArrayMap;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NLP {
    public Context A00;
    public Class A01;
    public Set A02;

    public static Object A00(Object obj, Field field) throws SecurityException {
        boolean zIsAccessible = field.isAccessible();
        if (!zIsAccessible) {
            try {
                field.setAccessible(true);
            } finally {
                if (!zIsAccessible) {
                    field.setAccessible(false);
                }
            }
        }
        return field.get(obj);
    }

    private Set A01(Context context) throws NoSuchFieldException {
        return ((ArrayMap) ((ArrayMap) A00(A00(this.A00, this.A01.getField("mLoadedApk")), Class.forName("android.app.LoadedApk").getDeclaredField("mReceivers"))).get(context)).keySet();
    }

    private boolean A02(Object obj, String str, int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intent intentA08 = AnonymousClass001.A08("android.intent.action.PROXY_CHANGE");
        if (!str.equals("")) {
            intentA08.putExtra("android.intent.extra.PROXY_INFO", ProxyInfo.buildDirectProxy(str, i));
        }
        try {
            obj.getClass().getDeclaredMethod("onReceive", Context.class, Intent.class).invoke(obj, this.A00, intentA08);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public synchronized Integer A03(String str, int i) {
        C46692MLw c46692MLw;
        boolean z;
        boolean z2;
        Integer num;
        System.setProperty(C18M.A00(197), str);
        System.setProperty(C18M.A00(198), AbstractC10760Rg.A0D(i, ""));
        System.setProperty(C18M.A00(199), str);
        System.setProperty(C18M.A00(200), AbstractC10760Rg.A0D(i, ""));
        try {
            try {
                try {
                    try {
                        Iterator it = A01(this.A00).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (this.A02.contains(next.getClass().getName())) {
                                if (A02(next, str, i)) {
                                    num = C0RG.A00;
                                }
                            }
                        }
                        Iterator it2 = A01(this.A00).iterator();
                        loop1: while (true) {
                            while (it2.hasNext()) {
                                z2 = z2 || A02(it2.next(), str, i);
                            }
                        }
                        num = z2 ? C0RG.A01 : C0RG.A0C;
                    } catch (IllegalAccessException e) {
                        c46692MLw = new C46692MLw(e);
                        z = false;
                        c46692MLw.mAllowedRetries = z;
                        throw c46692MLw;
                    } catch (NullPointerException e2) {
                        if (e2.toString().contains("JWebCoreJavaBridge")) {
                            z = true;
                            c46692MLw = new C46692MLw(e2);
                            c46692MLw.mAllowedRetries = z;
                            throw c46692MLw;
                        }
                        c46692MLw = new C46692MLw(e2);
                        z = false;
                        c46692MLw.mAllowedRetries = z;
                        throw c46692MLw;
                    }
                } catch (ClassNotFoundException e3) {
                    c46692MLw = new C46692MLw(e3);
                    z = false;
                    c46692MLw.mAllowedRetries = z;
                    throw c46692MLw;
                } catch (NoSuchMethodException e4) {
                    c46692MLw = new C46692MLw(e4);
                    z = false;
                    c46692MLw.mAllowedRetries = z;
                    throw c46692MLw;
                }
            } catch (NoSuchFieldException e5) {
                c46692MLw = new C46692MLw(e5);
                z = false;
                c46692MLw.mAllowedRetries = z;
                throw c46692MLw;
            } catch (InvocationTargetException e6) {
                c46692MLw = new C46692MLw(e6);
                z = false;
                c46692MLw.mAllowedRetries = z;
                throw c46692MLw;
            }
        } catch (InstantiationException e7) {
            c46692MLw = new C46692MLw(e7);
            z = false;
            c46692MLw.mAllowedRetries = z;
            throw c46692MLw;
        }
        return num;
    }
}
