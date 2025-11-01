package p000X;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AVo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21668AVo implements InvocationHandler {
    public Function1 A00;
    public InterfaceC09800Mt A01;

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(Object obj, Method method, Object[] objArr) {
        boolean z;
        boolean zA0Q = C24750yX.A0Q(0, obj, method);
        if (!C24750yX.areEqual(method.getName(), "accept") || objArr == null) {
            z = false;
        } else {
            z = true;
            if (objArr.length != zA0Q) {
            }
        }
        if (z) {
            InterfaceC09800Mt interfaceC09800Mt = this.A01;
            Object obj2 = objArr != null ? objArr[0] : null;
            AbstractC21400ra.A00(obj2, interfaceC09800Mt);
            C24750yX.A0G(obj2, 0);
            this.A00.invoke(obj2);
            return C0Es.A00;
        }
        if (C24750yX.areEqual(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == zA0Q) {
            return Boolean.valueOf(obj == objArr[0]);
        }
        if (C24750yX.areEqual(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
            return Integer.valueOf(this.A00.hashCode());
        }
        if (C24750yX.areEqual(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
            return this.A00.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Unexpected method call object:");
        sbA0k.append(obj);
        sbA0k.append(", method: ");
        sbA0k.append(method);
        throw AnonymousClass001.A0q(AnonymousClass001.A0Z(objArr, ", args: ", sbA0k));
    }
}
