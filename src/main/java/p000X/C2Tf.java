package p000X;

import android.view.ViewGroup;
import java.util.ArrayDeque;

/* renamed from: X.2Tf, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2Tf {
    public static final void A00(InterfaceC88734Bq interfaceC88734Bq, Object obj) {
        if (interfaceC88734Bq == null) {
            interfaceC88734Bq = AbstractC40851qU.A01;
        }
        interfaceC88734Bq.ABK("recursivelyNotifyVisibleBoundsChanged");
        if (obj != null) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(obj);
            while (!arrayDeque.isEmpty()) {
                Object objPop = arrayDeque.pop();
                if (objPop instanceof InterfaceC75923eB) {
                    ((InterfaceC75923eB) objPop).Bmq();
                } else if (objPop instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) objPop;
                    int childCount = viewGroup.getChildCount();
                    while (true) {
                        childCount--;
                        if (-1 < childCount) {
                            arrayDeque.push(viewGroup.getChildAt(childCount));
                        }
                    }
                }
            }
        }
        interfaceC88734Bq.ART();
    }
}
