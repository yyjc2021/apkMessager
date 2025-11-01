package p000X;

import com.facebook.litho.ComponentsSystrace;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.D8t, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27836D8t {
    public static final AtomicInteger A09 = new AtomicInteger();
    public int A00;
    public final C41681s6 A04;
    public final CHc A05 = new CHc(this);
    public final CHd A06 = new CHd(this);
    public final ArrayList A07 = AnonymousClass001.A0t();
    public final int A03 = 4;
    public final boolean A08 = true;
    public int A02 = -1;
    public int A01 = -1;

    public static final void A00(C27836D8t c27836D8t) {
        if (c27836D8t.A02 == -1 || c27836D8t.A01 == -1) {
            return;
        }
        int i = c27836D8t.A00;
        int i2 = c27836D8t.A03;
        int iMax = Math.max(0, i - i2);
        ArrayList arrayList = c27836D8t.A07;
        int iMin = Math.min(arrayList.size() - 1, i + i2);
        if (iMax > iMin) {
            return;
        }
        while (true) {
            ((C27598CyK) arrayList.get(iMax)).A01();
            if (iMax == iMin) {
                return;
            } else {
                iMax++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(C2Q6 c2q6, int i) {
        boolean z;
        AbstractC42311tU.A00();
        try {
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A01("LithoViewPagerAdapter.updateItemAt");
            }
            ArrayList arrayList = this.A07;
            Object obj = arrayList.get(i);
            C24750yX.A0C(obj);
            C27598CyK c27598CyK = (C27598CyK) obj;
            if (!c27598CyK.A02) {
                z = C24750yX.areEqual(c2q6, c27598CyK.A01) ? false : true;
            }
            c27598CyK.A02 = z;
            c27598CyK.A01 = c2q6;
            if (this.A02 != -1 && this.A01 != -1) {
                int i2 = this.A00;
                int i3 = this.A03;
                if (i >= Math.max(0, i2 - i3) && i <= Math.min(arrayList.size() - 1, i2 + i3)) {
                    c27598CyK.A01();
                }
            }
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A00();
            }
        } catch (Throwable th) {
            C18P.A0u();
            throw th;
        }
    }
}
