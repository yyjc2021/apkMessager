package p000X;

import android.os.Process;
import com.facebook.common.threadutils.ThreadUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.34G, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C34G extends C48K {
    public int A00;
    public List A01;
    public Set A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.C48K
    public int A02() {
        return 5;
    }

    @Override // p000X.C48K
    public void A05() {
        Integer[] numArr;
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            int iA08 = C18P.A08(it);
            int i = ThreadUtils.instance.maxAffinityMask;
            if (i != 0) {
                ThreadUtils.nativeSetThreadAffinityMask(iA08, i);
            }
        }
        Set set = this.A02;
        synchronized (set) {
            if (set.isEmpty()) {
                numArr = null;
            } else {
                numArr = (Integer[]) set.toArray(new Integer[set.size()]);
                set.clear();
            }
        }
        if (numArr != null) {
            for (Integer num : numArr) {
                int iIntValue = num.intValue();
                int i2 = ThreadUtils.instance.maxAffinityMask;
                if (i2 != 0) {
                    ThreadUtils.nativeSetThreadAffinityMask(iIntValue, i2);
                }
            }
        }
    }

    @Override // p000X.C48K
    public boolean A06() {
        int iA00;
        List list = this.A01;
        if (list.isEmpty()) {
            if (this.A03) {
                C18N.A1S(this.A01, Process.myPid());
            }
            if (this.A04 && (iA00 = AbstractC103494sh.A00()) >= 0) {
                C18N.A1S(this.A01, iA00);
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iA08 = C18P.A08(it);
            int i = this.A00 & ThreadUtils.instance.maxAffinityMask;
            if (i != 0) {
                ThreadUtils.nativeSetThreadAffinityMask(iA08, i);
            }
        }
        return true;
    }
}
