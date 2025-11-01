package p000X;

import java.lang.reflect.Array;

/* renamed from: X.1n4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39201n4 {
    public PLc A00 = null;
    public PLd A01 = null;
    public PLi A06 = null;
    public PLg A04 = null;
    public PLh A05 = null;
    public PLf A03 = null;
    public PLe A02 = null;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.3JT] */
    public static C3JT A00(final Object obj) {
        final int length = Array.getLength(obj);
        final Class<?> cls = obj.getClass();
        return new Object() { // from class: X.3JT
            public boolean equals(Object obj2) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
                if (obj2 != this) {
                    if (C38991mN.A0M(cls, obj2)) {
                        int length2 = Array.getLength(obj2);
                        int i = length;
                        if (length2 == i) {
                            for (int i2 = 0; i2 < i; i2++) {
                                Object obj3 = Array.get(obj, i2);
                                Object obj4 = Array.get(obj2, i2);
                                if (obj3 == obj4 || obj3 == null || obj3.equals(obj4)) {
                                }
                            }
                        }
                    }
                    return false;
                }
                return true;
            }
        };
    }

    public static Object[] A01(Object obj, Object[] objArr) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (objArr[i] == obj) {
                if (i == 0) {
                    return objArr;
                }
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), length);
                System.arraycopy(objArr, 0, objArr2, 1, i);
                objArr2[0] = obj;
                int i2 = i + 1;
                int i3 = length - i2;
                if (i3 > 0) {
                    System.arraycopy(objArr, i2, objArr2, i2, i3);
                }
                return objArr2;
            }
        }
        Object[] objArr3 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), length + 1);
        if (length > 0) {
            System.arraycopy(objArr, 0, objArr3, 1, length);
        }
        objArr3[0] = obj;
        return objArr3;
    }
}
