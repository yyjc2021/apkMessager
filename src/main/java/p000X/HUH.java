package p000X;

import android.graphics.Rect;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class HUH {
    public long A00;
    public final boolean A04;
    public final boolean A06;
    public final Map A03 = AnonymousClass001.A0w();
    public final HUI A02 = new HUI();
    public final HUI A01 = new HUI();
    public final List A05 = AnonymousClass001.A0u(1);

    public HUH(boolean z, boolean z2) {
        this.A06 = z;
        this.A04 = z2;
    }

    public static void A00(HUI hui, HUH huh) {
        for (C36509HWk c36509HWk : hui.A00.values()) {
            Map map = huh.A03;
            C36513HWp c36513HWp = (C36513HWp) map.get(c36509HWk.A00);
            if (c36513HWp != null) {
                c36513HWp.A01 = C0RG.A0C;
                c36513HWp.A03.clear();
                c36509HWk.A00(huh);
                if (huh.A06) {
                    map.remove(c36513HWp);
                }
            }
        }
    }

    public static void A01(HUI hui, HUH huh) {
        Iterator it = hui.A01.iterator();
        while (it.hasNext()) {
            ((C36509HWk) it.next()).A00(huh);
        }
    }

    public float A02(C36509HWk c36509HWk) {
        C36513HWp c36513HWp = (C36513HWp) this.A03.get(c36509HWk.A00);
        if (c36513HWp == null) {
            return 0.0f;
        }
        Rect rect = c36513HWp.A02;
        if (rect.top == Integer.MIN_VALUE || rect.left == Integer.MIN_VALUE || rect.right == Integer.MIN_VALUE || rect.bottom == Integer.MIN_VALUE) {
            throw AnonymousClass001.A0P("This viewpoint has not been measured or is a group which will never return a measurement since it's made up of subviews that could be offscreen");
        }
        int iHeight = rect.height() * rect.width();
        int iHeight2 = 0;
        for (Rect rect2 : c36513HWp.A03) {
            iHeight2 += rect2.height() * rect2.width();
        }
        return iHeight2 / iHeight;
    }

    public Integer A03(C36509HWk c36509HWk) {
        Map map = this.A03;
        return !map.containsKey(c36509HWk.A00) ? C0RG.A00 : ((C36513HWp) map.get(c36509HWk.A00)).A01;
    }

    public void A04(long j, List list) {
        this.A00 = j;
        List list2 = this.A05;
        list2.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            list2.add(new Rect((Rect) it.next()));
        }
        HUI hui = this.A02;
        Iterator itA0u = C18O.A0u(hui.A00);
        while (itA0u.hasNext()) {
            this.A03.remove(((C36509HWk) itA0u.next()).A00);
        }
        HUI hui2 = this.A01;
        Iterator itA0u2 = C18O.A0u(hui2.A00);
        while (itA0u2.hasNext()) {
            this.A03.remove(((C36509HWk) itA0u2.next()).A00);
        }
        Iterator itA0u3 = C18O.A0u(this.A03);
        while (itA0u3.hasNext()) {
            ((C36513HWp) itA0u3.next()).A03.clear();
        }
        HUI.A00(hui);
        HUI.A00(hui2);
    }

    public void A05(Rect rect) {
        rect.setEmpty();
        Iterator it = this.A05.iterator();
        while (it.hasNext()) {
            rect.union((Rect) it.next());
        }
    }

    public void A06(Rect rect, C36509HWk c36509HWk) {
        Map map = this.A03;
        if (map.containsKey(c36509HWk.A00)) {
            rect.setEmpty();
            Iterator it = ((C36513HWp) map.get(c36509HWk.A00)).A03.iterator();
            while (it.hasNext()) {
                rect.union((Rect) it.next());
            }
        }
    }
}
