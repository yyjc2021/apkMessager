package p000X;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.RWf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54997RWf implements InvocationHandler {
    public Object A00;

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Object obj2 = this.A00;
        try {
            return Class.forName(method.getDeclaringClass().getName(), true, C18O.A0Q(obj2)).getDeclaredMethod(method.getName(), method.getParameterTypes()).invoke(obj2, objArr);
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        } catch (ReflectiveOperationException e2) {
            throw C18N.A0r(AnonymousClass001.A0Z(method, "Reflection failed for method ", AnonymousClass001.A0k()), e2);
        }
    }
}
