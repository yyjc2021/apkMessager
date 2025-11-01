package com.bloks.foa.components.bottomsheet;

import android.view.View;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC36434HSp;
import p000X.AnonymousClass001;
import p000X.InterfaceC50439OSs;
import p000X.LEH;
import p000X.LF0;
import p000X.LN4;
import p000X.OXU;

/* loaded from: classes9.dex */
public abstract class ViewDragHelper$Callback {
    public void A00(View view) {
        LEH leh = ((LN4) this).A00;
        List list = leh.A0A;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((OXU) it.next()).CLC(view, leh.getHeight());
        }
    }

    public void A01(View view, float f) {
        LN4 ln4 = (LN4) this;
        if (view != null) {
            LEH leh = ln4.A00;
            int height = leh.getHeight();
            LF0 lf0 = leh.A07;
            lf0.A0B.abortAnimation();
            lf0.A0B.fling(0, 0, 0, (int) f, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            int finalY = lf0.A0B.getFinalY();
            lf0.A0B.abortAnimation();
            int top = height - (view.getTop() + finalY);
            List listEmptyList = leh.A09;
            if (listEmptyList == null) {
                listEmptyList = Collections.emptyList();
            }
            InterfaceC50439OSs interfaceC50439OSsA00 = LEH.A00(view, leh, listEmptyList, top, height);
            if (interfaceC50439OSsA00 != null) {
                leh.A04 = interfaceC50439OSsA00;
                int iB6c = height - interfaceC50439OSsA00.B6c(view, height);
                try {
                    int i = leh.A00;
                    if (!lf0.A0E) {
                        throw AnonymousClass001.A0P(AbstractC36434HSp.A00(192));
                    }
                    lf0.A07.getXVelocity(lf0.A02);
                    LF0.A07(lf0, iB6c, (int) lf0.A07.getYVelocity(lf0.A02), i);
                    leh.postInvalidateOnAnimation();
                } catch (NullPointerException unused) {
                }
            }
        }
    }
}
