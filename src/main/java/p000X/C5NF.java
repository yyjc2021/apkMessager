package p000X;

import android.graphics.PointF;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.5NF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5NF implements InterfaceC161937hv {
    public static final C5NF A00 = new C5NF();
    public static final C111905Mh A01 = C111905Mh.A01("c", "v", "i", MDq.__redex_internal_original_name);

    @Override // p000X.InterfaceC161937hv
    public /* bridge */ /* synthetic */ Object CgR(C7BF c7bf, float f) throws EOFException {
        if (c7bf.A0E() == C0RG.A00) {
            c7bf.A0I();
        }
        c7bf.A0J();
        ArrayList arrayListA03 = null;
        ArrayList arrayListA032 = null;
        ArrayList arrayListA033 = null;
        boolean zA0R = false;
        while (c7bf.A0Q()) {
            int iA0D = c7bf.A0D(A01);
            if (iA0D == 0) {
                zA0R = c7bf.A0R();
            } else if (iA0D == 1) {
                arrayListA03 = AbstractC112055Mw.A03(c7bf, f);
            } else if (iA0D == 2) {
                arrayListA032 = AbstractC112055Mw.A03(c7bf, f);
            } else if (iA0D != 3) {
                c7bf.A0M();
                c7bf.A0N();
            } else {
                arrayListA033 = AbstractC112055Mw.A03(c7bf, f);
            }
        }
        c7bf.A0L();
        if (c7bf.A0E() == C0RG.A01) {
            c7bf.A0K();
        }
        if (arrayListA03 == null || arrayListA032 == null || arrayListA033 == null) {
            throw AnonymousClass001.A0L("Shape data was missing information.");
        }
        if (arrayListA03.isEmpty()) {
            return new C5NH(new PointF(), Collections.emptyList(), false);
        }
        int size = arrayListA03.size();
        PointF pointF = (PointF) arrayListA03.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = (PointF) arrayListA03.get(i);
            int i2 = i - 1;
            PointF pointF3 = (PointF) arrayListA03.get(i2);
            PointF pointF4 = (PointF) arrayListA033.get(i2);
            PointF pointF5 = (PointF) arrayListA032.get(i);
            PointF pointF6 = C5NB.A00;
            arrayList.add(new C5NG(new PointF(pointF3.x + pointF4.x, pointF3.y + pointF4.y), new PointF(pointF2.x + pointF5.x, pointF2.y + pointF5.y), pointF2));
        }
        if (zA0R) {
            PointF pointF7 = (PointF) arrayListA03.get(0);
            PointF pointF8 = (PointF) arrayListA03.get(size - 1);
            PointF pointF9 = (PointF) arrayListA033.get(size - 1);
            PointF pointF10 = (PointF) arrayListA032.get(0);
            PointF pointF11 = C5NB.A00;
            arrayList.add(new C5NG(new PointF(pointF8.x + pointF9.x, pointF8.y + pointF9.y), new PointF(pointF7.x + pointF10.x, pointF7.y + pointF10.y), pointF7));
        }
        return new C5NH(pointF, arrayList, zA0R);
    }
}
