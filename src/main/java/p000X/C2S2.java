package p000X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.2S2, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2S2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(Drawable drawable, int i, int i2) {
        Drawable drawable2;
        C24750yX.A0G(drawable, 0);
        Rect bounds = drawable.getBounds();
        C24750yX.A0C(bounds);
        int i3 = bounds.left;
        int i4 = bounds.top;
        drawable.setBounds(i3, i4, i3 + i, i4 + i2);
        if (!(drawable instanceof C4DN) || (drawable2 = ((C2K6) ((C4DN) drawable)).A00) == null) {
            return;
        }
        drawable2.setBounds(0, 0, i, i2);
    }

    public static final void A01(AbstractC51872Rq abstractC51872Rq, String str) {
        C24750yX.A0G(abstractC51872Rq, 0);
        if (abstractC51872Rq instanceof C2S3) {
            ((C2S3) abstractC51872Rq).A01 = str;
            return;
        }
        if (abstractC51872Rq instanceof C2S4) {
            ArrayList arrayList = ((C2S4) abstractC51872Rq).A00;
            C24750yX.A0C(arrayList);
            int size = arrayList.size() - 1;
            if (size < 0) {
                return;
            }
            while (true) {
                int i = size - 1;
                Object obj = arrayList.get(size);
                C24750yX.A0C(obj);
                A01((AbstractC51872Rq) obj, str);
                if (i < 0) {
                    return;
                } else {
                    size = i;
                }
            }
        } else {
            if (!(abstractC51872Rq instanceof C49U)) {
                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(abstractC51872Rq, "Unhandled transition type: ", AnonymousClass001.A0k()));
            }
            C49U c49u = (C49U) abstractC51872Rq;
            c49u.A00();
            ArrayList arrayList2 = c49u.A06;
            int size2 = arrayList2.size() - 1;
            if (size2 < 0) {
                return;
            }
            while (true) {
                int i2 = size2 - 1;
                ((C2S3) arrayList2.get(size2)).A01 = str;
                if (i2 < 0) {
                    return;
                } else {
                    size2 = i2;
                }
            }
        }
    }

    public static final void A02(AbstractC51872Rq abstractC51872Rq, List list) {
        C24750yX.A0G(abstractC51872Rq, 0);
        if (!(abstractC51872Rq instanceof C49U)) {
            list.add(abstractC51872Rq);
            return;
        }
        C49U c49u = (C49U) abstractC51872Rq;
        c49u.A00();
        ArrayList arrayList = c49u.A06;
        C24750yX.A0C(arrayList);
        list.addAll(arrayList);
    }
}
