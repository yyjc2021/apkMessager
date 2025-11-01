package p000X;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Deprecated;

/* renamed from: X.04q */
/* loaded from: classes.dex */
public abstract class C04q {
    public static final Object[] A00 = new Object[0];

    /* JADX WARN: Removed duplicated region for block: B:120:0x006b  */
    @Deprecated(message = "This function will be made internal in a future release")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object[] A01(Collection collection, Object[] objArr) throws NegativeArraySizeException {
        Object[] objArrCopyOf;
        int i = 0;
        if (objArr == null) {
            throw new NullPointerException();
        }
        int size = collection.size();
        int i2 = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    if (objNewInstance == null) {
                        C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        throw C0RU.createAndThrow();
                    }
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    i++;
                    objArrCopyOf[i2] = it.next();
                    int length = objArrCopyOf.length;
                    boolean zHasNext = it.hasNext();
                    if (i >= length) {
                        if (!zHasNext) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i * 3) + 1) >>> 1;
                        if (i3 <= i) {
                            i3 = 2147483645;
                            if (i >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!zHasNext) {
                        if (objArrCopyOf != objArr) {
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i);
                            C24750yX.A0C(objArrCopyOf2);
                            return objArrCopyOf2;
                        }
                    }
                    i2 = i;
                }
            } else if (objArr.length > 0) {
            }
            objArr[i] = null;
        }
        return objArr;
    }

    @Deprecated(message = "This function will be made internal in a future release")
    public static final Object[] A00(Collection collection) {
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArrCopyOf = new Object[size];
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    int length = objArrCopyOf.length;
                    boolean zHasNext = it.hasNext();
                    if (i2 >= length) {
                        if (!zHasNext) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!zHasNext) {
                        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i2);
                        C24750yX.A0C(objArrCopyOf2);
                        return objArrCopyOf2;
                    }
                    i = i2;
                }
            }
        }
        return A00;
    }
}
