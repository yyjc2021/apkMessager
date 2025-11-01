package p000X;

import com.facebook.media.attachment.Kaleidoscope;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.MBw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46505MBw extends AbstractC50297OKs implements Set {
    public transient MBq A00;

    public static int A02(int i) {
        int iHighestOneBit;
        int iMax = Math.max(i, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (iHighestOneBit * 0.7d < iMax);
        } else {
            iHighestOneBit = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
            if (iMax >= 1073741824) {
                throw AnonymousClass001.A0L("collection too large");
            }
        }
        return iHighestOneBit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractC46505MBw A03(Object[] objArr, int i) {
        Object objA0f;
        MBs mBs;
        MBs mBs2;
        if (i == 0) {
            return MBt.A05;
        }
        if (i != 1) {
            int iA02 = A02(i);
            Object[] objArr2 = new Object[iA02];
            int i2 = iA02 - 1;
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                Object obj = objArr[i5];
                if (obj == null) {
                    throw AnonymousClass001.A0R(AbstractC10760Rg.A0V("at index ", i5));
                }
                int iHashCode = obj.hashCode();
                int iA00 = AbstractC44813L6s.A00(iHashCode);
                while (true) {
                    int i6 = iA00 & i2;
                    Object obj2 = objArr2[i6];
                    if (obj2 == null) {
                        objArr[i4] = obj;
                        objArr2[i6] = obj;
                        i3 += iHashCode;
                        i4++;
                        break;
                    }
                    if (!obj2.equals(obj)) {
                        iA00++;
                    }
                }
            }
            Arrays.fill(objArr, i4, i, (Object) null);
            if (i4 != 1) {
                if (A02(i4) < iA02 / 2) {
                    return A03(objArr, i4);
                }
                if (i4 <= 0) {
                    objArr = Arrays.copyOf(objArr, i4);
                }
                MBt mBt = new MBt();
                mBt.A03 = objArr;
                mBt.A00 = i3;
                mBt.A04 = objArr2;
                mBt.A01 = i2;
                mBt.A02 = i4;
                mBs = mBt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mBs;
            }
            objA0f = AbstractC44810L6p.A0f(objArr, 0);
            mBs2 = new MBs();
        } else {
            objA0f = AbstractC44810L6p.A0f(objArr, 0);
            mBs2 = new MBs();
        }
        mBs2.A00 = objA0f;
        mBs = mBs2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mBs;
    }

    public MBq A09() {
        Object[] array;
        int length;
        MBq mBn;
        if (this instanceof MBs) {
            return MBq.A01(((MBs) this).A00);
        }
        if (this instanceof MBv) {
            return ((MBv) this).A01;
        }
        MBq mBq = this.A00;
        if (mBq != null) {
            return mBq;
        }
        if (this instanceof MBt) {
            MBt mBt = (MBt) this;
            array = mBt.A03;
            length = mBt.A02;
        } else {
            if (this instanceof MBu) {
                mBn = new MBn((MBu) this);
                this.A00 = mBn;
                return mBn;
            }
            array = toArray();
            length = array.length;
        }
        MC3 mc3 = MBq.A00;
        mBn = length == 0 ? MBp.A02 : new MBp(array, length);
        this.A00 = mBn;
        return mBn;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj != this) {
            if ((!(obj instanceof AbstractC46505MBw) || !(this instanceof MBt) || !(((AbstractC46505MBw) obj) instanceof MBt) || hashCode() == obj.hashCode()) && (obj instanceof Set)) {
                Set set = (Set) obj;
                try {
                    if (size() == set.size()) {
                        if (!containsAll(set)) {
                        }
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator it = iterator();
        int iA03 = 0;
        while (it.hasNext()) {
            iA03 += AnonymousClass001.A03(it.next());
        }
        return iA03;
    }
}
