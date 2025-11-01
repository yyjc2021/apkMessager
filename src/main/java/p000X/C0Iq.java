package p000X;

import android.util.SparseIntArray;
import java.util.Arrays;

/* renamed from: X.0Iq, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Iq extends AbstractC14600ds {
    public final SparseIntArray[] timeInStateS;

    public static boolean A01(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2) {
        if (sparseIntArray != sparseIntArray2) {
            int size = sparseIntArray.size();
            if (size == sparseIntArray2.size()) {
                for (int i = 0; i < size; i++) {
                    if (sparseIntArray.keyAt(i) == sparseIntArray2.keyAt(i) && sparseIntArray.valueAt(i) == sparseIntArray2.valueAt(i)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0Iq c0Iq = (C0Iq) obj;
                int length = this.timeInStateS.length;
                if (length == c0Iq.timeInStateS.length) {
                    for (int i = 0; i < length; i++) {
                        if (A01(this.timeInStateS[i], c0Iq.timeInStateS[i])) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = 0;
        int iKeyAt = 0;
        while (true) {
            SparseIntArray[] sparseIntArrayArr = this.timeInStateS;
            if (i >= sparseIntArrayArr.length) {
                return iKeyAt;
            }
            SparseIntArray sparseIntArray = sparseIntArrayArr[i];
            int size = sparseIntArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                iKeyAt += sparseIntArray.keyAt(i2) ^ sparseIntArray.valueAt(i2);
            }
            i++;
        }
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0Iq c0Iq = (C0Iq) abstractC14600ds;
        C0Iq c0Iq2 = (C0Iq) abstractC14600ds2;
        if (c0Iq2 == null) {
            c0Iq2 = new C0Iq();
        }
        int i = 0;
        if (c0Iq == null) {
            while (true) {
                SparseIntArray[] sparseIntArrayArr = c0Iq2.timeInStateS;
                if (i >= sparseIntArrayArr.length) {
                    break;
                }
                A00(this.timeInStateS[i], sparseIntArrayArr[i]);
                i++;
            }
        } else {
            while (true) {
                SparseIntArray[] sparseIntArrayArr2 = this.timeInStateS;
                if (i >= sparseIntArrayArr2.length) {
                    break;
                }
                SparseIntArray sparseIntArray = sparseIntArrayArr2[i];
                SparseIntArray sparseIntArray2 = c0Iq.timeInStateS[i];
                SparseIntArray sparseIntArray3 = c0Iq2.timeInStateS[i];
                int size = sparseIntArray.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        int iKeyAt = sparseIntArray.keyAt(i2);
                        int iValueAt = sparseIntArray.valueAt(i2) - sparseIntArray2.get(iKeyAt, 0);
                        if (iValueAt < 0) {
                            A00(sparseIntArray, sparseIntArray3);
                            break;
                        }
                        sparseIntArray3.put(iKeyAt, iValueAt);
                        i2++;
                    }
                }
                i++;
            }
        }
        return c0Iq2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0Iq c0Iq = (C0Iq) abstractC14600ds;
        C0Iq c0Iq2 = (C0Iq) abstractC14600ds2;
        if (c0Iq2 == null) {
            c0Iq2 = new C0Iq();
        }
        int i = 0;
        if (c0Iq == null) {
            while (true) {
                SparseIntArray[] sparseIntArrayArr = c0Iq2.timeInStateS;
                if (i >= sparseIntArrayArr.length) {
                    break;
                }
                A00(this.timeInStateS[i], sparseIntArrayArr[i]);
                i++;
            }
        } else {
            while (true) {
                SparseIntArray[] sparseIntArrayArr2 = this.timeInStateS;
                if (i >= sparseIntArrayArr2.length) {
                    break;
                }
                SparseIntArray sparseIntArray = sparseIntArrayArr2[i];
                SparseIntArray sparseIntArray2 = c0Iq.timeInStateS[i];
                SparseIntArray sparseIntArray3 = c0Iq2.timeInStateS[i];
                for (int i2 = 0; i2 < sparseIntArray.size(); i2++) {
                    int iKeyAt = sparseIntArray.keyAt(i2);
                    sparseIntArray3.put(iKeyAt, sparseIntArray.valueAt(i2) + sparseIntArray2.get(iKeyAt, 0));
                }
                for (int i3 = 0; i3 < sparseIntArray2.size(); i3++) {
                    int iKeyAt2 = sparseIntArray2.keyAt(i3);
                    if (sparseIntArray.indexOfKey(iKeyAt2) < 0) {
                        sparseIntArray3.put(iKeyAt2, sparseIntArray2.valueAt(i3));
                    }
                }
                i++;
            }
        }
        return c0Iq2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ void A0A(AbstractC14600ds abstractC14600ds) {
        C0Iq c0Iq = (C0Iq) abstractC14600ds;
        int i = 0;
        while (true) {
            SparseIntArray[] sparseIntArrayArr = this.timeInStateS;
            if (i >= sparseIntArrayArr.length) {
                return;
            }
            A00(c0Iq.timeInStateS[i], sparseIntArrayArr[i]);
            i++;
        }
    }

    public String toString() {
        return AbstractC10760Rg.A0a("CpuFrequencyMetrics{timeInStateS=", Arrays.toString(this.timeInStateS), '}');
    }

    public C0Iq() {
        int i = AbstractC14710e3.A00;
        this.timeInStateS = new SparseIntArray[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.timeInStateS[i2] = new SparseIntArray(0);
        }
    }

    public static void A00(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2) {
        sparseIntArray2.clear();
        for (int i = 0; i < sparseIntArray.size(); i++) {
            sparseIntArray2.append(sparseIntArray.keyAt(i), sparseIntArray.valueAt(i));
        }
    }
}
