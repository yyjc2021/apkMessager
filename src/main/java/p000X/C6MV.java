package p000X;

import android.util.Pair;
import androidx.media3.common.Timeline;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.6MV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6MV extends Timeline {
    public final int A00;
    public final int A01;
    public final int A02;
    public final InterfaceC161787hg A03;
    public final HashMap A04;
    public final int[] A05;
    public final int[] A06;
    public final Timeline[] A07;
    public final Object[] A08;

    public C6MV(InterfaceC161787hg interfaceC161787hg, Collection collection) {
        int iA02 = 0;
        this.A03 = interfaceC161787hg;
        this.A00 = ((C132626Lp) interfaceC161787hg).A02.length;
        int size = collection.size();
        this.A05 = new int[size];
        this.A06 = new int[size];
        this.A07 = new Timeline[size];
        this.A08 = new Object[size];
        this.A04 = new HashMap();
        Iterator it = collection.iterator();
        int iA01 = 0;
        int i = 0;
        while (it.hasNext()) {
            InterfaceC163377kM interfaceC163377kM = (InterfaceC163377kM) it.next();
            Timeline[] timelineArr = this.A07;
            timelineArr[i] = interfaceC163377kM.BJm();
            this.A06[i] = iA02;
            this.A05[i] = iA01;
            Timeline timeline = timelineArr[i];
            iA02 += timeline.A02();
            iA01 += timeline.A01();
            Object[] objArr = this.A08;
            objArr[i] = interfaceC163377kM.BLh();
            this.A04.put(objArr[i], Integer.valueOf(i));
            i++;
        }
        this.A02 = iA02;
        this.A01 = iA01;
    }

    public static int A00(C6MV c6mv, int i, boolean z) {
        if (!z) {
            if (i < c6mv.A00 - 1) {
                return i + 1;
            }
            return -1;
        }
        C132626Lp c132626Lp = (C132626Lp) c6mv.A03;
        int i2 = c132626Lp.A01[i] + 1;
        int[] iArr = c132626Lp.A02;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final C6LS A0E(C6LS c6ls, int i, boolean z) {
        int[] iArr = this.A05;
        int i2 = i + 1;
        int iBinarySearch = Arrays.binarySearch(iArr, i2);
        if (iBinarySearch >= 0) {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (iArr[iBinarySearch] == i2);
        } else {
            iBinarySearch = -(iBinarySearch + 2);
        }
        int i3 = this.A06[iBinarySearch];
        this.A07[iBinarySearch].A0E(c6ls, i - iArr[iBinarySearch], z);
        c6ls.A00 += i3;
        if (z) {
            Object obj = this.A08[iBinarySearch];
            Object obj2 = c6ls.A05;
            if (obj2 == null) {
                AbstractC116205dI.A01(obj2);
                throw C0RU.createAndThrow();
            }
            c6ls.A05 = Pair.create(obj, obj2);
        }
        return c6ls;
    }

    @Override // androidx.media3.common.Timeline
    public final C6LW A0F(C6LW c6lw, int i, long j) {
        int[] iArr = this.A06;
        int i2 = i + 1;
        int iBinarySearch = Arrays.binarySearch(iArr, i2);
        if (iBinarySearch >= 0) {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (iArr[iBinarySearch] == i2);
        } else {
            iBinarySearch = -(iBinarySearch + 2);
        }
        int i3 = iArr[iBinarySearch];
        int i4 = this.A05[iBinarySearch];
        this.A07[iBinarySearch].A0F(c6lw, i - i3, j);
        Object objCreate = this.A08[iBinarySearch];
        if (!C6LW.A0G.equals(c6lw.A0C)) {
            objCreate = Pair.create(objCreate, c6lw.A0C);
        }
        c6lw.A0C = objCreate;
        c6lw.A00 += i4;
        c6lw.A01 += i4;
        return c6lw;
    }
}
