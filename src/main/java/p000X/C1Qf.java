package p000X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1Qf, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1Qf {
    public final C0Js A00;
    public final C1Qe A01;
    public final Map A02 = new HashMap();
    public volatile long A03;

    public C1Qf(C0Js c0Js, C1Qe c1Qe) {
        this.A01 = c1Qe;
        this.A00 = c0Js;
    }

    public synchronized ArrayList A00() {
        ArrayList arrayListA0u;
        Map map = this.A02;
        arrayListA0u = AnonymousClass001.A0u(map.size());
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            C94254b4 c94254b4 = (C94254b4) itA0u.next();
            long[] jArr = c94254b4.A02;
            String[] strArr = new String[jArr.length];
            String[] strArr2 = c94254b4.A04;
            String[] strArr3 = new String[strArr2.length];
            long[] jArr2 = c94254b4.A03;
            String[] strArr4 = new String[jArr2.length];
            double[] dArr = c94254b4.A01;
            String[] strArr5 = new String[dArr.length];
            String[] strArr6 = c94254b4.A05;
            String[] strArr7 = new String[strArr6.length];
            C1Qe c1Qe = this.A01;
            int i = 0;
            int i2 = 0;
            for (C44H c44h : c1Qe.A03) {
                if (c44h instanceof C48F) {
                    int i3 = i + 1;
                    strArr[i] = c44h.getName();
                    i = i3;
                } else {
                    if (!(c44h instanceof C1Qd)) {
                        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Unsupported Dimension: ", AnonymousClass001.A0Y(c44h)));
                    }
                    strArr3[i2] = c44h.getName();
                    i2++;
                }
            }
            int i4 = 0;
            int i5 = 0;
            for (C45W c45w : c1Qe.A02) {
                if (c45w.A00().intValue() != 0) {
                    strArr5[i5] = c45w.A01();
                    i5++;
                } else {
                    strArr4[i4] = c45w.A01();
                    i4++;
                }
            }
            arrayListA0u.add(new C5PZ(dArr, jArr, jArr2, strArr, strArr3, strArr2, strArr4, strArr5, strArr7, strArr6, c94254b4.A00));
        }
        return arrayListA0u;
    }
}
