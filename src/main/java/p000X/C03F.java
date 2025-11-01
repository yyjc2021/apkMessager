package p000X;

import android.os.SystemClock;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.03F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C03F implements InvocationHandler {
    public final Object A00;
    public final Object A01;
    public final String A02;

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        List list = AbstractC057302p.A00;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C03V c03vAdB = ((C0LE) it.next()).AdB(this, this.A02, method, objArr);
                if (c03vAdB != null) {
                    return c03vAdB.A00;
                }
            }
        }
        return A01(method, objArr);
    }

    public C03F(Class cls, Object obj, String str, boolean z) {
        this.A02 = str;
        this.A01 = obj;
        this.A00 = Proxy.newProxyInstance(C03F.class.getClassLoader(), new Class[]{cls}, this);
        if (z) {
            AbstractC057302p.A02.add(str);
        }
    }

    public C03V A00(Method method, Object[] objArr) {
        Object objValueOf;
        try {
            return new C03V(A01(method, objArr));
        } catch (Throwable unused) {
            int i = 0;
            if (method.getReturnType() == Boolean.TYPE) {
                objValueOf = false;
            } else {
                if (method.getReturnType() == Integer.TYPE) {
                    i = -1;
                } else if (method.getReturnType() != Long.TYPE) {
                    objValueOf = null;
                }
                objValueOf = Integer.valueOf(i);
            }
            return new C03V(objValueOf);
        }
    }

    public Object A01(Method method, Object[] objArr) throws Throwable {
        try {
            SystemClock.elapsedRealtime();
            Object objInvoke = method.invoke(this.A01, objArr);
            SystemClock.elapsedRealtime();
            List list = AbstractC057302p.A00;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((C0LE) it.next()).C3t(objInvoke, this.A02, method, objArr);
                }
            }
            return objInvoke;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause() != null ? e.getCause() : e.getTargetException();
            if (cause != null) {
                throw cause;
            }
            throw e;
        }
    }
}
