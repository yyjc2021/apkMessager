package p000X;

import androidx.compose.foundation.gestures.DragGestureNode;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.TyX, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59841TyX implements C0RO, Function3 {

    /* renamed from: $t */
    public final int f3454$t;
    public final Object A00;
    public final Object A01;

    public C59841TyX(Object obj, Object obj2, int i) {
        this.f3454$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        C42911uX c42911uX;
        Object obj5;
        switch (this.f3454$t) {
            case 0:
                InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj2, obj3);
                interfaceC10960SgA0R.DCf(-353972293);
                interfaceC10960SgA0R.DCf(1257603829);
                C58580TYb c58580TYb = C58580TYb.A00;
                C11000Sk c11000Sk = (C11000Sk) interfaceC10960SgA0R;
                C11000Sk.A0p(c11000Sk, false);
                boolean zAEg = interfaceC10960SgA0R.AEg(c58580TYb);
                Object objA0G = C11000Sk.A0G(c11000Sk);
                if (!zAEg) {
                    obj4 = objA0G;
                    if (objA0G == C10950Sf.A00) {
                        C58646TaJ c58646TaJ = new C58646TaJ();
                        c58646TaJ.A00 = c58580TYb;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C11000Sk.A0n(c11000Sk, c58646TaJ);
                        obj4 = c58646TaJ;
                    }
                }
                C11000Sk.A0p(c11000Sk, false);
                return obj4;
            case 1:
                DragGestureNode dragGestureNode = (DragGestureNode) this.A00;
                C58423TEr c58423TEr = (C58423TEr) this.A01;
                C57329SlT c57329SlT = (C57329SlT) obj;
                C57329SlT c57329SlT2 = (C57329SlT) obj2;
                C58570TUn c58570TUn = (C58570TUn) obj3;
                dragGestureNode.A00 = 0L;
                if (AbstractC165627oS.A1Z(c57329SlT, dragGestureNode.A04)) {
                    if (!dragGestureNode.A07) {
                        if (dragGestureNode.A05 == null) {
                            dragGestureNode.A05 = AbstractC43111us.A00(C0RG.A00, Integer.MAX_VALUE);
                        }
                        dragGestureNode.A07 = true;
                        AbstractC42681u7.A02(null, null, new C22561Ang(dragGestureNode, null, 4), dragGestureNode.A07(), 3);
                    }
                    AbstractC57403Smh.A00(c57329SlT, c58423TEr, 0L);
                    long jA01 = C58570TUn.A01(c57329SlT2.A04, c58570TUn.A00);
                    InterfaceC43091uq interfaceC43091uq = dragGestureNode.A05;
                    if (interfaceC43091uq != null) {
                        S47 s47 = new S47();
                        s47.A00 = jA01;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        interfaceC43091uq.DGA(s47);
                    }
                }
                return C0Es.A00;
            case 2:
                c42911uX = (C42911uX) this.A00;
                obj5 = this.A01;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C42911uX.A01;
                break;
            default:
                c42911uX = (C42911uX) this.A00;
                obj5 = null;
                C42911uX.A01.set(c42911uX, null);
                break;
        }
        c42911uX.DGa(obj5);
        return C0Es.A00;
    }
}
