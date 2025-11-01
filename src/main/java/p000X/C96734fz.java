package p000X;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: X.4fz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96734fz implements InvocationHandler {
    public Object A00;

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        if (method.getName().startsWith("report") && method.getReturnType() == Void.TYPE) {
            return null;
        }
        return method.invoke(this.A00, objArr);
    }
}
