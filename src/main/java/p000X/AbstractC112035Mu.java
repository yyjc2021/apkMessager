package p000X;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.5Mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC112035Mu {
    public static C111905Mh A00 = C111905Mh.A01("k");

    public static ArrayList A00(C111875Me c111875Me, InterfaceC161937hv interfaceC161937hv, C7BF c7bf, float f, boolean z) throws EOFException {
        ArrayList arrayList = new ArrayList();
        if (c7bf.A0E() == C0RG.A0j) {
            c111875Me.A02("Lottie doesn't support expressions.");
            return arrayList;
        }
        c7bf.A0J();
        while (c7bf.A0Q()) {
            if (c7bf.A0D(A00) != 0) {
                c7bf.A0N();
            } else if (c7bf.A0E() == C0RG.A00) {
                c7bf.A0I();
                if (c7bf.A0E() == C0RG.A0u) {
                    C111905Mh c111905Mh = AbstractC112045Mv.A00;
                    arrayList.add(new C112065Mx(interfaceC161937hv.CgR(c7bf, f)));
                } else {
                    while (c7bf.A0Q()) {
                        arrayList.add(AbstractC112045Mv.A01(c111875Me, interfaceC161937hv, c7bf, f, true, z));
                    }
                }
                c7bf.A0K();
            } else {
                C111905Mh c111905Mh2 = AbstractC112045Mv.A00;
                arrayList.add(new C112065Mx(interfaceC161937hv.CgR(c7bf, f)));
            }
        }
        c7bf.A0L();
        A01(arrayList);
        return arrayList;
    }

    public static void A01(List list) {
        int size = list.size();
        for (int i = 0; i < size - 1; i++) {
            C112065Mx c112065Mx = (C112065Mx) list.get(i);
            C112065Mx c112065Mx2 = (C112065Mx) list.get(i + 1);
            c112065Mx.A06 = Float.valueOf(c112065Mx2.A0A);
            if (c112065Mx.A07 == null && c112065Mx2.A0E != null) {
                c112065Mx.A07 = c112065Mx2.A0E;
                if (c112065Mx instanceof C5N3) {
                    ((C5N3) c112065Mx).A03();
                }
            }
        }
        C112065Mx c112065Mx3 = (C112065Mx) list.get(size - 1);
        if ((c112065Mx3.A0E == null || c112065Mx3.A07 == null) && list.size() > 1) {
            list.remove(c112065Mx3);
        }
    }
}
