package p000X;

import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.ScrollingLogic;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TyR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59835TyR implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f3448$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C59835TyR(int i, Object obj, Object obj2, Object obj3) {
        this.f3448$t = i;
        this.A00 = obj;
        this.A01 = obj3;
        this.A02 = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f3448$t;
        Object obj3 = this.A00;
        if (i != 0) {
            C23950we c23950we = (C23950we) obj3;
            ScrollingLogic scrollingLogic = (ScrollingLogic) this.A01;
            U7K u7k = (U7K) this.A02;
            float fA00 = C18N.A00(obj) - c23950we.element;
            if (scrollingLogic.A0C) {
                fA00 *= -1.0f;
            }
            long jA02 = scrollingLogic.A02(fA00);
            ScrollingLogic scrollingLogic2 = ((C58586TYi) u7k).A00;
            float fA01 = scrollingLogic.A01(ScrollingLogic.A00(scrollingLogic2.A05, scrollingLogic2, 1, jA02));
            if (scrollingLogic.A0C) {
                fA01 *= -1.0f;
            }
            c23950we.element += fA01;
        } else {
            DragGestureNode dragGestureNode = (DragGestureNode) obj3;
            C10700Qz c10700Qz = (C10700Qz) this.A01;
            C58423TEr c58423TEr = (C58423TEr) this.A02;
            C57329SlT c57329SlT = (C57329SlT) obj;
            C58570TUn c58570TUn = (C58570TUn) obj2;
            long jBeg = TVU.A04(dragGestureNode).Beg(0L);
            long j = c10700Qz.element;
            if (jBeg != j) {
                dragGestureNode.A00 = C58570TUn.A02(dragGestureNode.A00, C58570TUn.A01(jBeg, j));
            }
            c10700Qz.element = jBeg;
            AbstractC57403Smh.A00(c57329SlT, c58423TEr, dragGestureNode.A00);
            InterfaceC43091uq interfaceC43091uq = dragGestureNode.A05;
            if (interfaceC43091uq != null) {
                long j2 = c58570TUn.A00;
                S46 s46 = new S46();
                s46.A00 = j2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC43091uq.DGA(s46);
            }
        }
        return C0Es.A00;
    }
}
