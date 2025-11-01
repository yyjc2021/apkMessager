package p000X;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: X.6QU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QU extends AbstractC56265RzH {
    public static final Comparator A01 = new C50877OgE(4);
    public RectF A00;

    public static C6QU A00(AbstractC57168Sha abstractC57168Sha, C6QR c6qr) {
        C6QU c6qu = new C6QU(abstractC57168Sha.A02, c6qr);
        ArrayList arrayList = new ArrayList();
        c6qu.A07 = arrayList;
        A02(c6qr, c6qu.A06, arrayList, null, c6qu.A08);
        Collections.sort(c6qu.A07, A01);
        Sf3 sf3 = abstractC57168Sha.A03;
        c6qu.A00 = new RectF(0.0f, 0.0f, sf3.A01, sf3.A00);
        return c6qu;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C6QR c6qr, AbstractC56265RzH abstractC56265RzH, List list, List list2) {
        AbstractC56263RzF abstractC56263RzF = abstractC56265RzH.A04;
        if (abstractC56263RzF.A0u) {
            list = null;
            list2 = null;
        }
        if (abstractC56263RzF.A02 != 0 && abstractC56265RzH.A05 == null) {
            int i = abstractC56263RzF.A0O;
            SparseArray sparseArray = c6qr.A02;
            abstractC56265RzH.A05 = sparseArray == null ? null : (AbstractC56265RzH) sparseArray.get(i);
        }
        if (list2 == null) {
            if (list != null) {
                list.add(abstractC56265RzH);
            }
        } else if (abstractC56265RzH instanceof C6QU) {
            list2.add(abstractC56265RzH);
            return;
        } else if (abstractC56263RzF.A0t) {
            list2.add(abstractC56265RzH);
        }
        if (abstractC56265RzH instanceof C6QW) {
            list2 = abstractC56265RzH.A07;
        }
        A02(c6qr, abstractC56265RzH.A06, list, list2, abstractC56265RzH.A08);
    }

    public static void A02(C6QR c6qr, AbstractC56265RzH abstractC56265RzH, List list, List list2, AbstractC56265RzH[] abstractC56265RzHArr) {
        if (abstractC56265RzH != null) {
            A01(c6qr, abstractC56265RzH, list, list2);
            return;
        }
        if (abstractC56265RzHArr != null) {
            for (AbstractC56265RzH abstractC56265RzH2 : abstractC56265RzHArr) {
                A01(c6qr, abstractC56265RzH2, list, list2);
            }
        }
    }

    @Override // p000X.AbstractC56265RzH
    public void A08(float f) {
    }

    @Override // p000X.AbstractC56265RzH
    public void A09(Canvas canvas) {
        RectF rectF = this.A00;
        if (rectF != null) {
            float f = rectF.left;
            float f2 = this.A0B.A00;
            canvas.clipRect(f * f2, rectF.top * f2, rectF.right * f2, rectF.bottom * f2);
        }
    }

    @Override // p000X.AbstractC56265RzH
    public void A0C(RectF rectF) {
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
