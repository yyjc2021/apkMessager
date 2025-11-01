package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.util.Pair;
import com.facebook.rendercore.RenderTreeNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.HbF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36666HbF {
    public static final AbstractC89014Dc A00 = new C36589Ha0();

    public static final C2IB A00(C49632Go c49632Go, InterfaceC44614KzY interfaceC44614KzY, int i, long j) {
        ArrayList arrayListA0u;
        int length;
        int iA1W = AbstractC93744aC.A1W(interfaceC44614KzY);
        AbstractC40851qU.A01("Reducer.reduceTree");
        J0P[] j0pArr = c49632Go.A07;
        if (j0pArr == null || (length = j0pArr.length) == 0) {
            arrayListA0u = null;
        } else {
            arrayListA0u = AnonymousClass001.A0u(length);
            int i2 = 0;
            do {
                arrayListA0u.add(new Pair(j0pArr[i2], new C36582HZr()));
                i2++;
            } while (i2 < length);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Rect rect = new Rect(iA1W, iA1W, interfaceC44614KzY.getWidth(), interfaceC44614KzY.getHeight());
        if (arrayListA0u != null) {
            Iterator it = arrayListA0u.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        RenderTreeNode renderTreeNodeA01 = A01(rect, interfaceC44614KzY, null, A00);
        arrayListA0t.add(renderTreeNodeA01);
        A02(c49632Go.A04, interfaceC44614KzY, renderTreeNodeA01, arrayListA0t, arrayListA0u, iA1W, iA1W);
        RenderTreeNode[] renderTreeNodeArr = (RenderTreeNode[]) arrayListA0t.toArray(new RenderTreeNode[iA1W]);
        AbstractC40851qU.A00();
        return new C2IB(null, renderTreeNodeA01, c49632Go.A05, arrayListA0u, renderTreeNodeArr, i, j);
    }

    public static final RenderTreeNode A01(Rect rect, InterfaceC44614KzY interfaceC44614KzY, RenderTreeNode renderTreeNode, AbstractC89014Dc abstractC89014Dc) {
        int iB4B = interfaceC44614KzY.B4B();
        return new RenderTreeNode(rect, (iB4B == 0 && interfaceC44614KzY.B4E() == 0 && interfaceC44614KzY.B4C() == 0 && interfaceC44614KzY.B4A() == 0) ? null : AbstractC36435HSq.A0Z(iB4B, interfaceC44614KzY.B4E(), interfaceC44614KzY.B4C(), interfaceC44614KzY.B4A()), C44131wn.A00, renderTreeNode, abstractC89014Dc, interfaceC44614KzY.Avo(), renderTreeNode != null ? renderTreeNode.A00() : 0);
    }

    public static final void A02(Context context, InterfaceC44614KzY interfaceC44614KzY, RenderTreeNode renderTreeNode, ArrayList arrayList, List list, int i, int i2) {
        int i3 = i2;
        int i4 = i;
        RenderTreeNode renderTreeNode2 = renderTreeNode;
        if (interfaceC44614KzY != null) {
            Rect rect = new Rect(i4, i3, interfaceC44614KzY.getWidth() + i, interfaceC44614KzY.getHeight() + i2);
            int i5 = renderTreeNode2.A00 + i;
            int i6 = renderTreeNode2.A01 + i2;
            int size = arrayList.size();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (((C36655Hb4) ((J0P) pair.first)).A00 != null) {
                        C36582HZr c36582HZr = (C36582HZr) pair.second;
                        if (size != 0 && c36582HZr != null) {
                            new Rect(i5, i6, rect.width() + i5, rect.height() + i6);
                            AbstractC89014Dc abstractC89014DcB9f = interfaceC44614KzY.B9f();
                            if (abstractC89014DcB9f != null && abstractC89014DcB9f.A0J()) {
                                c36582HZr.A00.add(Long.valueOf(abstractC89014DcB9f.A0M()));
                            }
                        }
                    }
                }
            }
            AbstractC89014Dc abstractC89014DcB9f2 = interfaceC44614KzY.B9f();
            if (abstractC89014DcB9f2 != null) {
                int iAea = interfaceC44614KzY.Aea();
                RenderTreeNode renderTreeNodeA01 = A01(rect, interfaceC44614KzY, renderTreeNode2, abstractC89014DcB9f2);
                arrayList.add(renderTreeNodeA01);
                List list2 = (List) renderTreeNode2.A09.getValue();
                if (iAea > 0) {
                    list2.add(renderTreeNodeA01);
                    renderTreeNode2 = renderTreeNodeA01;
                } else {
                    list2.add(renderTreeNodeA01);
                }
                i4 = 0;
                i3 = 0;
            }
            int iAea2 = interfaceC44614KzY.Aea();
            for (int i7 = 0; i7 < iAea2; i7++) {
                A02(context, interfaceC44614KzY.AeS(i7), renderTreeNode2, arrayList, list, interfaceC44614KzY.BPA(i7) + i4, interfaceC44614KzY.BPY(i7) + i3);
            }
        }
    }
}
