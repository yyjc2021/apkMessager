package p000X;

import com.google.common.base.Preconditions;

/* renamed from: X.1pH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40231pH {
    public C40231pH A00;
    public final AbstractC40221pF A01;
    public final /* synthetic */ C40211pE A02;

    public C40231pH(final C40211pE this$0, AbstractC40221pF ordering) {
        this.A02 = this$0;
        this.A01 = ordering;
    }

    public static int A00(C40231pH c40231pH, int i, int i2) {
        C40211pE c40211pE = c40231pH.A02;
        int i3 = c40211pE.A01;
        if (i >= i3) {
            return -1;
        }
        Preconditions.checkState(C18O.A1T(i));
        int iMin = Math.min(i, i3 - i2) + i2;
        for (int i4 = i + 1; i4 < iMin; i4++) {
            if (c40231pH.A01.compare(C40211pE.A01(c40211pE, i4), C40211pE.A01(c40211pE, i)) < 0) {
                i = i4;
            }
        }
        return i;
    }

    public static int A01(C40231pH c40231pH, Object obj, int i) {
        int i2;
        Object[] objArr;
        int i3;
        if (i == 0) {
            objArr = c40231pH.A02.A02;
            i2 = 0;
        } else {
            i2 = (i - 1) / 2;
            C40211pE c40211pE = c40231pH.A02;
            Object objA01 = C40211pE.A01(c40211pE, i2);
            if (i2 != 0 && (i3 = (((i2 - 1) / 2) * 2) + 2) != i2 && (i3 * 2) + 1 >= c40211pE.A01) {
                Object objA012 = C40211pE.A01(c40211pE, i3);
                if (c40231pH.A01.compare(objA012, objA01) < 0) {
                    i2 = i3;
                    objA01 = objA012;
                }
            }
            int iCompare = c40231pH.A01.compare(objA01, obj);
            objArr = c40211pE.A02;
            if (iCompare >= 0) {
                objArr[i] = obj;
                return i;
            }
            objArr[i] = objA01;
        }
        objArr[i2] = obj;
        return i2;
    }

    public int A02(Object index, int x) {
        while (x > 2) {
            int i = (((x - 1) / 2) - 1) / 2;
            C40211pE c40211pE = this.A02;
            Object objA01 = C40211pE.A01(c40211pE, i);
            if (this.A01.compare(objA01, index) <= 0) {
                break;
            }
            c40211pE.A02[x] = objA01;
            x = i;
        }
        this.A02.A02[x] = index;
        return x;
    }
}
