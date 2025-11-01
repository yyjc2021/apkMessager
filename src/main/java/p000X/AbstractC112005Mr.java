package p000X;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import java.io.EOFException;
import java.util.List;

/* renamed from: X.5Mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC112005Mr {
    public static final C111905Mh A01 = C111905Mh.A01("a", MDo.__redex_internal_original_name, MDp.__redex_internal_original_name, "rz", "r", MDq.__redex_internal_original_name, "so", "eo", "sk", "sa");
    public static final C111905Mh A00 = C111905Mh.A01("k");

    /* JADX WARN: Removed duplicated region for block: B:62:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5N9 A00(C111875Me c111875Me, C7BF c7bf) throws EOFException {
        boolean z = false;
        if (c7bf.A0E() == C0RG.A0C) {
            z = true;
            c7bf.A0J();
        }
        C5N0 c5n0A01 = null;
        C5N4 c5n4A00 = null;
        InterfaceC164097lZ interfaceC164097lZA01 = null;
        C5N7 c5n7 = null;
        C5N0 c5n0A012 = null;
        C5N0 c5n0A013 = null;
        C112075My c112075MyA02 = null;
        C5N0 c5n0A014 = null;
        C5N0 c5n0A015 = null;
        while (c7bf.A0Q()) {
            switch (c7bf.A0D(A01)) {
                case 0:
                    c7bf.A0J();
                    while (c7bf.A0Q()) {
                        if (c7bf.A0D(A00) != 0) {
                            c7bf.A0M();
                            c7bf.A0N();
                        } else {
                            c5n4A00 = C5N1.A00(c111875Me, c7bf);
                        }
                    }
                    c7bf.A0L();
                    continue;
                case 1:
                    interfaceC164097lZA01 = C5N1.A01(c111875Me, c7bf);
                    continue;
                case 2:
                    c5n7 = new C5N7(AbstractC112035Mu.A00(c111875Me, C5N5.A00, c7bf, 1.0f, false));
                    continue;
                case 3:
                    c111875Me.A02("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    c112075MyA02 = AbstractC112015Ms.A02(c111875Me, c7bf);
                    continue;
                case 6:
                    c5n0A014 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                    continue;
                case 7:
                    c5n0A015 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                    continue;
                case 8:
                    c5n0A012 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                    continue;
                case 9:
                    c5n0A013 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                    continue;
                default:
                    c7bf.A0M();
                    c7bf.A0N();
                    continue;
            }
            c5n0A01 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
            List list = c5n0A01.A00;
            if (list.isEmpty()) {
                Float fValueOf = Float.valueOf(0.0f);
                list.add(new C112065Mx((Interpolator) null, c111875Me, Float.valueOf(c111875Me.A00), fValueOf, fValueOf, 0.0f));
            } else if (((C112065Mx) list.get(0)).A0E == null) {
                Float fValueOf2 = Float.valueOf(0.0f);
                list.set(0, new C112065Mx((Interpolator) null, c111875Me, Float.valueOf(c111875Me.A00), fValueOf2, fValueOf2, 0.0f));
            }
        }
        if (z) {
            c7bf.A0L();
        }
        if (c5n4A00 == null || (c5n4A00.BbT() && ((PointF) ((C112065Mx) c5n4A00.A00.get(0)).A0E).equals(0.0f, 0.0f))) {
            c5n4A00 = null;
        }
        if (interfaceC164097lZA01 == null || (!(interfaceC164097lZA01 instanceof C5N8) && interfaceC164097lZA01.BbT() && ((PointF) ((C112065Mx) interfaceC164097lZA01.Av9().get(0)).A0E).equals(0.0f, 0.0f))) {
            interfaceC164097lZA01 = null;
        }
        if (c5n0A01 == null || (c5n0A01.BbT() && ((Number) ((C112065Mx) c5n0A01.A00.get(0)).A0E).floatValue() == 0.0f)) {
            c5n0A01 = null;
        }
        if (c5n7 == null) {
            c5n7 = null;
        } else if (c5n7.BbT()) {
            C5N6 c5n6 = (C5N6) ((C112065Mx) c5n7.A00.get(0)).A0E;
            if (c5n6.A00 == 1.0f && c5n6.A01 == 1.0f) {
            }
        }
        if (c5n0A012 == null || (c5n0A012.BbT() && C18N.A00(((C112065Mx) c5n0A012.A00.get(0)).A0E) == 0.0f)) {
            c5n0A012 = null;
        }
        if (c5n0A013 == null || (c5n0A013.BbT() && C18N.A00(((C112065Mx) c5n0A013.A00.get(0)).A0E) == 0.0f)) {
            c5n0A013 = null;
        }
        return new C5N9(c5n0A01, c5n0A014, c5n0A015, c5n0A012, c5n0A013, c112075MyA02, c5n4A00, c5n7, interfaceC164097lZA01);
    }
}
