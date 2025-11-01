package p000X;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: X.1TD */
/* loaded from: classes2.dex */
public abstract class C1TD {
    public static int A00(long value) {
        int i = (int) value;
        boolean z = ((long) i) == value;
        if (z) {
            return i;
        }
        Preconditions.checkArgument(z, "Out of range: %s", value);
        throw C0RU.createAndThrow();
    }

    public static int A01(long value) {
        if (value > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (value < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) value;
    }

    public static int A02(byte[] bytes) {
        int length = bytes.length;
        Preconditions.checkArgument(C18O.A1U(length, 4), "array too small: %s < %s", length, 4);
        return (bytes[0] << 24) | ((bytes[1] & 255) << 16) | ((bytes[2] & 255) << 8) | (bytes[3] & 255);
    }

    public static Integer A03(String string) {
        Long lA01 = C2L7.A01(string);
        if (lA01 == null) {
            return null;
        }
        long jLongValue = lA01.longValue();
        int iIntValue = lA01.intValue();
        if (jLongValue == iIntValue) {
            return Integer.valueOf(iIntValue);
        }
        return null;
    }

    public static int[] A04(Collection collection) {
        if (collection instanceof C96594fk) {
            C96594fk c96594fk = (C96594fk) collection;
            return Arrays.copyOfRange(c96594fk.array, c96594fk.start, c96594fk.end);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            if (obj == null) {
                Preconditions.checkNotNull(obj);
                throw C0RU.createAndThrow();
            }
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static int[] A05(int[]... arrays) {
        long length = 0;
        for (int[] iArr : arrays) {
            length += iArr.length;
        }
        int i = (int) length;
        Preconditions.checkArgument(AnonymousClass001.A1O((length > i ? 1 : (length == i ? 0 : -1))), "the total number of elements (%s) in the arrays must fit in an int", length);
        int[] iArr2 = new int[i];
        int length2 = 0;
        for (int[] iArr3 : arrays) {
            System.arraycopy(iArr3, 0, iArr2, length2, iArr3.length);
            length2 += iArr3.length;
        }
        return iArr2;
    }
}
