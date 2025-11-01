package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.4T7 */
/* loaded from: classes3.dex */
public final class C4T7 {
    public static int A05;
    public int A00;
    public int A01;
    public int A02;
    public ArrayList A03;
    public ArrayList A04;

    public int A00(C84333w0 c84333w0, int i) {
        int iA00;
        C84293vw c84293vw;
        ArrayList arrayList = this.A04;
        if (arrayList.size() == 0) {
            return 0;
        }
        C84273vu c84273vu = (C84273vu) ((C91044Mv) arrayList.get(0)).A0h;
        c84333w0.A0B();
        c84273vu.A0L(c84333w0, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((C91044Mv) arrayList.get(i2)).A0L(c84333w0, false);
        }
        if (i == 0) {
            if (c84273vu.A00 > 0) {
                C4NZ.A00(c84333w0, c84273vu, arrayList, 0);
            }
        } else if (c84273vu.A05 > 0) {
            C4NZ.A00(c84333w0, c84273vu, arrayList, 1);
        }
        try {
            c84333w0.A0A();
        } catch (Exception e) {
            System.err.println(AbstractC10760Rg.A0k(e.toString(), "\n", Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "\n   at").replace("]", "")));
        }
        this.A03 = AnonymousClass001.A0t();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Object obj = arrayList.get(i3);
            C4SX c4sx = new C4SX();
            c4sx.A00 = new WeakReference(obj);
            this.A03.add(c4sx);
        }
        if (i == 0) {
            iA00 = C84333w0.A00(c84273vu.A0e);
            c84293vw = c84273vu.A0f;
        } else {
            iA00 = C84333w0.A00(c84273vu.A0g);
            c84293vw = c84273vu.A0a;
        }
        int iA002 = C84333w0.A00(c84293vw);
        c84333w0.A0B();
        return iA002 - iA00;
    }

    public void A01(C4T7 c4t7, int i) {
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            C91044Mv c91044Mv = (C91044Mv) it.next();
            ArrayList arrayList = c4t7.A04;
            if (!arrayList.contains(c91044Mv)) {
                arrayList.add(c91044Mv);
            }
            int i2 = c4t7.A00;
            if (i == 0) {
                c91044Mv.A07 = i2;
            } else {
                c91044Mv.A0X = i2;
            }
        }
        this.A01 = c4t7.A00;
    }

    public void A02(ArrayList arrayList) {
        int size = this.A04.size();
        if (this.A01 == -1 || size <= 0) {
            if (size == 0) {
                arrayList.remove(this);
            }
        } else {
            for (int i = 0; i < arrayList.size(); i++) {
                C4T7 c4t7 = (C4T7) arrayList.get(i);
                if (this.A01 == c4t7.A00) {
                    A01(c4t7, this.A02);
                }
            }
        }
    }

    public String toString() {
        int i = this.A02;
        String strA0G = AbstractC10760Rg.A0G(this.A00, i == 0 ? "Horizontal" : i == 1 ? "Vertical" : "Both", " [", "] <");
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            strA0G = AbstractC10760Rg.A0k(strA0G, " ", ((C91044Mv) it.next()).A0n);
        }
        return AbstractC10760Rg.A0Z(strA0G, " >");
    }
}
