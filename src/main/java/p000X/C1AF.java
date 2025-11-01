package p000X;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.1AF, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1AF {
    public static void A00(Object[] array, int length) {
        for (int i = 0; i < length; i++) {
            if (array[i] == null) {
                throw AnonymousClass001.A0R(AbstractC10760Rg.A0V("at index ", i));
            }
        }
    }

    public static Object[] A01(Collection c, Object[] array) {
        int size = c.size();
        int length = array.length;
        if (length < size) {
            if (length != 0) {
                array = Arrays.copyOf(array, 0);
            }
            array = Arrays.copyOf(array, size);
        }
        Iterator it = c.iterator();
        int i = 0;
        while (it.hasNext()) {
            array[i] = it.next();
            i++;
        }
        if (array.length > size) {
            array[size] = null;
        }
        return array;
    }

    public static Object[] A02(Object[] objArr, Object[] objArr2) {
        int length = objArr.length;
        int length2 = objArr2.length;
        Object[] objArr3 = (Object[]) Array.newInstance((Class<?>) String.class, length + length2);
        System.arraycopy(objArr, 0, objArr3, 0, length);
        System.arraycopy(objArr2, 0, objArr3, length, length2);
        return objArr3;
    }
}
