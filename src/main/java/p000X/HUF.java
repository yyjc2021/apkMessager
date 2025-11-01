package p000X;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes8.dex */
public final class HUF {
    public final C1071351l A02;
    public final WeakReference A03;
    public final List A04 = AnonymousClass001.A0t();
    public final Rect A01 = AbstractC36435HSq.A0Y();
    public final Rect A00 = AbstractC36435HSq.A0Y();

    public HUF(View view, C1071351l c1071351l) {
        this.A03 = AbstractC93734aB.A1C(view);
        this.A02 = c1071351l;
    }

    public void A00(List list) {
        boolean z;
        list.clear();
        List list2 = this.A04;
        list2.clear();
        View viewA0h = AbstractC36435HSq.A0h(this.A03);
        if (viewA0h == null) {
            return;
        }
        Rect rect = this.A01;
        if (!viewA0h.getGlobalVisibleRect(rect) || rect.isEmpty()) {
            return;
        }
        list2.add(rect);
        int i = 0;
        while (true) {
            List list3 = this.A02.A00;
            if (i >= list3.size()) {
                list.addAll(list2);
                return;
            }
            InterfaceC44382Kvk interfaceC44382Kvk = (InterfaceC44382Kvk) list3.get(i);
            Rect rect2 = this.A00;
            interfaceC44382Kvk.Aex(rect2);
            int i2 = 0;
            while (i2 < list2.size()) {
                Rect rect3 = (Rect) list2.get(i2);
                if (Rect.intersects(rect2, rect3)) {
                    int i3 = rect2.top;
                    if (i3 > rect3.top) {
                        list2.set(i2, AbstractC36435HSq.A0Z(rect3.left, rect3.top, rect3.right, i3));
                        z = false;
                    } else {
                        z = true;
                    }
                    int i4 = rect2.bottom;
                    if (i4 < rect3.bottom) {
                        Rect rectA0Z = AbstractC36435HSq.A0Z(rect3.left, i4, rect3.right, rect3.bottom);
                        if (z) {
                            list2.set(i2, rectA0Z);
                        } else {
                            list2.add(rectA0Z);
                        }
                        z = false;
                    }
                    int i5 = rect2.left;
                    if (i5 > rect3.left) {
                        Rect rectA0Z2 = AbstractC36435HSq.A0Z(rect3.left, Math.max(rect3.top, rect2.top), i5, Math.min(rect3.bottom, rect2.bottom));
                        if (z) {
                            list2.set(i2, rectA0Z2);
                        } else {
                            list2.add(rectA0Z2);
                        }
                        z = false;
                    }
                    int i6 = rect2.right;
                    if (i6 < rect3.right) {
                        Rect rectA0Z3 = AbstractC36435HSq.A0Z(i6, Math.max(rect3.top, rect2.top), rect3.right, Math.min(rect3.bottom, rect2.bottom));
                        if (z) {
                            list2.set(i2, rectA0Z3);
                        } else {
                            list2.add(rectA0Z3);
                        }
                    } else if (z) {
                        list2.remove(i2);
                        i2--;
                    }
                }
                i2++;
            }
            i++;
        }
    }
}
