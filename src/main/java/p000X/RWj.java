package p000X;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* loaded from: classes10.dex */
public final class RWj implements PrivilegedExceptionAction {
    @Override // java.security.PrivilegedExceptionAction
    public final /* bridge */ /* synthetic */ Object run() throws SecurityException {
        Field[] declaredFields = Unsafe.class.getDeclaredFields();
        int length = declaredFields.length;
        for (int i = 0; i < length; i++) {
            Object objA10 = AbstractC50864Ofz.A10(declaredFields, i);
            if (Unsafe.class.isInstance(objA10)) {
                return Unsafe.class.cast(objA10);
            }
        }
        return null;
    }
}
