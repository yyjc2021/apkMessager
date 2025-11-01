package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.List;

/* renamed from: X.9fz */
/* loaded from: classes5.dex */
public abstract class AbstractC200869fz {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v7, types: [android.view.View] */
    public C98B A00(ViewGroup viewGroup) {
        InterfaceC21889Ac8 interfaceC21889Ac8;
        ?? r1;
        if (!(this instanceof C98Q)) {
            AbstractC272018e.A05(66072);
            List list = C44C.A0J;
            return new C98B(new C190448xy(AbstractC93734aB.A0B(viewGroup), null, 1, false), false);
        }
        ?? r4 = viewGroup;
        while (!(r4 instanceof InterfaceC21889Ac8)) {
            Object parent = r4.getParent();
            C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.View");
            r4 = (View) parent;
            if (r4 == 0) {
                break;
            }
        }
        if (!(r4 instanceof InterfaceC21889Ac8) || (interfaceC21889Ac8 = (InterfaceC21889Ac8) r4) == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(viewGroup);
            throw AnonymousClass001.A0Q(" is not child of GridSelfViewHost", sbA0k);
        }
        C189628wW c189628wW = (C189628wW) interfaceC21889Ac8;
        View view = c189628wW.A01;
        ?? A00 = view;
        if (view == null) {
            A00 = ((C1930498x) AbstractC272018e.A05(66072)).A00(AbstractC93734aB.A0B(viewGroup), AbstractC175878It.A01(viewGroup, "RtcSelfItemDefinition"), 2);
        }
        c189628wW.A01 = A00;
        if (A00.getParent() != null) {
            ViewParent parent2 = A00.getParent();
            if ((parent2 instanceof ViewGroup) && (r1 = (ViewGroup) parent2) != 0) {
                r1.removeView(A00);
            }
        }
        InterfaceC21973AdW interfaceC21973AdW = (InterfaceC21973AdW) A00;
        C24750yX.A0G(interfaceC21973AdW, 0);
        C98B c98b = new C98B(interfaceC21973AdW, true);
        c189628wW.A04 = c98b;
        return c98b;
    }
}
