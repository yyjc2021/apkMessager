package p000X;

import android.util.SparseArray;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Jth, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC42008Jth {
    public static final Object A01 = AnonymousClass001.A0S();
    public static final Object A02 = AnonymousClass001.A0S();
    public static final AtomicInteger A04 = AbstractC36437HSs.A16();
    public static final SparseArray A00 = AbstractC36435HSq.A0f();
    public static final List A03 = AnonymousClass001.A0t();

    public static final int A00(Object obj) {
        int iIncrementAndGet = A04.incrementAndGet();
        synchronized (A01) {
            A00.append(iIncrementAndGet, obj);
        }
        return iIncrementAndGet;
    }

    public static final Object A01(int i) {
        Object obj;
        synchronized (A01) {
            SparseArray sparseArray = A00;
            obj = null;
            if (sparseArray.indexOfKey(i) >= 0) {
                Object obj2 = sparseArray.get(i);
                if (obj2 != null) {
                    obj = obj2;
                }
            }
        }
        return obj;
    }

    public static final Object A02(Class cls, Integer num) {
        Object objCast;
        if (num == null) {
            return null;
        }
        try {
            synchronized (A01) {
                SparseArray sparseArray = A00;
                int iIntValue = num.intValue();
                objCast = sparseArray.indexOfKey(iIntValue) < 0 ? null : cls.cast(sparseArray.get(iIntValue));
            }
            return objCast;
        } catch (ClassCastException e) {
            AbstractC36971HgL.A00(null, "BloksDataStorage", "Casting error when retrieving data", e);
            return null;
        }
    }

    public static final Object A03(Class cls, Integer num) {
        if (num == null) {
            return null;
        }
        try {
            synchronized (A01) {
                SparseArray sparseArray = A00;
                int iIntValue = num.intValue();
                if (sparseArray.indexOfKey(iIntValue) < 0) {
                    return null;
                }
                Object objCast = cls.cast(sparseArray.get(iIntValue));
                sparseArray.delete(iIntValue);
                return objCast;
            }
        } catch (ClassCastException e) {
            AbstractC36971HgL.A00(null, "BloksDataStorage", "Casting error when retrieving data", e);
            return null;
        }
    }

    public static final void A04(Integer num) {
        if (num != null) {
            synchronized (A01) {
                A00.delete(num.intValue());
            }
        }
    }
}
