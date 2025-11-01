package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC63742ue implements C47B {
    public static final int[] A01 = new int[0];
    public final C29591Ka A00;

    public AbstractC63742ue(C29591Ka c29591Ka) {
        this.A00 = c29591Ka;
    }

    public static int A00(int[] iArr, double d, int i) {
        int i2 = iArr[1];
        return Math.max((iArr[0] + ((int) ((i2 - r3) * d))) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, i);
    }

    public void A01(List list, int i) {
        int iA00;
        int i2;
        if (this instanceof C57562hy) {
            if (i < 0 || i > 100) {
                return;
            }
            double d = i / 100.0d;
            int i3 = i >= 50 ? SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE : 800;
            C29591Ka c29591Ka = this.A00;
            if (c29591Ka.A07) {
                int iA002 = A00(c29591Ka.A0A, d, i3);
                iA00 = A00(c29591Ka.A0C, d, i3);
                C18N.A1S(list, c29591Ka.A00);
                C18N.A1S(list, iA002 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                i2 = c29591Ka.A03;
            } else {
                iA00 = A00(c29591Ka.A0B, d, i3);
                i2 = c29591Ka.A02;
            }
            C18N.A1S(list, i2);
            C18N.A1S(list, iA00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            return;
        }
        if (!(this instanceof C57552hx)) {
            if (i < 0 || i > 100) {
                return;
            }
            double d2 = i / 100.0d;
            int i4 = 800;
            boolean z = false;
            if (i >= 50) {
                i4 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                z = true;
            }
            C29591Ka c29591Ka2 = this.A00;
            int iA003 = A00(c29591Ka2.A0B, d2, i4);
            int i5 = c29591Ka2.A02;
            int[] iArr = C3FJ.A00;
            int iMin = Math.min(i5, 8);
            int i6 = (iA003 - 1000) / 100;
            if (i6 < 0) {
                i6 = 0;
            }
            for (int i7 = 0; i7 < iMin; i7++) {
                C18N.A1S(list, iArr[i7] + i6);
            }
            C18N.A1S(list, 7681);
            if (z) {
                C18N.A1S(list, 15873);
                C18N.A1S(list, 1795);
                return;
            }
            return;
        }
        C57552hx c57552hx = (C57552hx) this;
        if (i < 0 || i > 100) {
            return;
        }
        double d3 = i / 100.0d;
        int i8 = 800;
        boolean z2 = false;
        if (i >= 50) {
            i8 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            z2 = true;
        }
        boolean z3 = C1KY.A00().A05;
        C29591Ka c29591Ka3 = ((AbstractC63742ue) c57552hx).A00;
        int iA004 = A00(c29591Ka3.A0A, d3, i8);
        int iA005 = A00(c29591Ka3.A0C, d3, i8);
        boolean z4 = c57552hx.A00;
        if (z4 && iA004 > 1100) {
            iA004 = 1100;
        }
        C18N.A1S(list, 1086324736);
        list.add(1);
        if (z2) {
            C18N.A1S(list, 1090519040);
            C18N.A1S(list, c29591Ka3.A00);
            C18N.A1S(list, 1077936128);
            list.add(1);
        }
        list.add(1082130432);
        C18N.A1S(list, iA004);
        C18N.A1S(list, 1082130688);
        C18N.A1S(list, iA005);
        if (z3) {
            C18N.A1S(list, 1082146816);
            C18N.A1S(list, d3 < 1.0d ? 1700 : 2016);
            list.add(1082130432);
            C18N.A1S(list, d3 >= 1.0d ? 2016 : 1700);
        }
        if (C1KY.A00().A05) {
            C18N.A1S(list, 1120043008);
            list.add(1);
        }
        if (c29591Ka3.A08) {
            int iA006 = A00(c29591Ka3.A0D, d3, i8);
            if (z4) {
                iA006 = iA006 <= 1100 ? iA006 : 1100;
            }
            C18N.A1S(list, 1082130944);
            C18N.A1S(list, iA006);
        }
    }

    @Override // p000X.C47B
    public int[] AcF(C1MI c1mi) {
        if (c1mi != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int i = c1mi.A01;
            int i2 = c1mi.A02;
            if (i != 2) {
                A01(arrayListA0t, i2);
            } else if (this instanceof C57552hx) {
                C18N.A1S(arrayListA0t, 1115701248);
                C18N.A1S(arrayListA0t, 1);
            }
            if (!arrayListA0t.isEmpty()) {
                int[] iArr = new int[arrayListA0t.size()];
                Iterator it = arrayListA0t.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    iArr[i3] = ((Number) it.next()).intValue();
                    i3++;
                }
                return iArr;
            }
        }
        return A01;
    }
}
