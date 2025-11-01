package p000X;

import android.graphics.Rect;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public final class TS4 {
    public static final Rect A02 = AbstractC36435HSq.A0Y();
    public final Map A00 = AnonymousClass001.A0w();
    public final Set A01 = AnonymousClass001.A0x();

    private final Rect A00(NMM nmm) {
        Rect rectA00;
        if (!TWF.A0E(nmm) || !TWF.A0D(nmm)) {
            return A02;
        }
        C24750yX.A0G(nmm, 0);
        if (TWF.A0G(nmm, true)) {
            Rect rectA0n = nmm.A0n();
            C24750yX.A0C(rectA0n);
            return rectA0n;
        }
        int size = nmm.A0g().size();
        boolean z = false;
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < size; i5++) {
            NMM nmm2 = (NMM) nmm.A0g().get(i5);
            C24750yX.A0F(nmm2);
            Set set = this.A01;
            if (set.contains(nmm2)) {
                rectA00 = A02;
            } else {
                Map map = this.A00;
                rectA00 = (Rect) map.get(nmm2);
                if (rectA00 == null) {
                    set.add(nmm2);
                    rectA00 = A00(nmm2);
                    map.put(nmm2, rectA00);
                    set.remove(nmm2);
                }
            }
            if (!C24750yX.areEqual(rectA00, A02)) {
                int i6 = rectA00.top;
                if (i6 < i3) {
                    i3 = i6;
                }
                int i7 = rectA00.left;
                if (i7 < i4) {
                    i4 = i7;
                }
                int i8 = rectA00.right;
                if (i8 > i) {
                    i = i8;
                }
                int i9 = rectA00.bottom;
                if (i9 > i2) {
                    i2 = i9;
                }
                z = true;
            }
        }
        Rect rectA0n2 = nmm.A0n();
        C24750yX.A0C(rectA0n2);
        if (!z) {
            return rectA0n2;
        }
        rectA0n2.top = (int) Math.max(i3, rectA0n2.top);
        rectA0n2.left = (int) Math.max(i4, rectA0n2.left);
        rectA0n2.right = (int) Math.min(i, rectA0n2.right);
        rectA0n2.bottom = (int) Math.min(i2, rectA0n2.bottom);
        return rectA0n2;
    }

    public final Rect A01(NMM nmm) {
        Rect rectA00;
        C24750yX.A0G(nmm, 0);
        Set set = this.A01;
        if (set.contains(nmm)) {
            rectA00 = A02;
        } else {
            Map map = this.A00;
            rectA00 = (Rect) map.get(nmm);
            if (rectA00 == null) {
                set.add(nmm);
                rectA00 = A00(nmm);
                map.put(nmm, rectA00);
                set.remove(nmm);
            }
        }
        if (C24750yX.areEqual(rectA00, A02)) {
            return null;
        }
        return rectA00;
    }
}
