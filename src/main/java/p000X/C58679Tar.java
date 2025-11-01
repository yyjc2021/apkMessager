package p000X;

import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Tar */
/* loaded from: classes11.dex */
public final class C58679Tar implements PointerInputEventHandler {

    /* renamed from: $t */
    public final int f3351$t;
    public final Object A00;

    public C58679Tar(Object obj, int i) {
        this.f3351$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0003. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0022  */
    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(InterfaceC60172UCc interfaceC60172UCc, InterfaceC09350Kg interfaceC09350Kg) {
        Object objA01;
        C22715AqH c22715AqH;
        C0AY c0ay;
        switch (this.f3351$t) {
            case 0:
                objA01 = ForEachGestureKt.A01(interfaceC60172UCc, interfaceC09350Kg, new AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1((AndroidEdgeEffectOverscrollEffect) this.A00, null));
                c0ay = C0AY.A02;
                break;
            case 1:
                S43 s43 = (S43) this.A00;
                C59831TyN c59831TyNA00 = (!((S77) s43).A09 || s43.A02 == null) ? null : C59831TyN.A00(s43, 2);
                C59928U0i c59928U0i = new C59928U0i(s43, null, 1);
                C59831TyN c59831TyNA002 = C59831TyN.A00(s43, 3);
                Function3 function3 = TapGestureDetectorKt.A00;
                c22715AqH = new C22715AqH(interfaceC60172UCc, c59928U0i, c59831TyNA00, null, c59831TyNA002, null, 1);
                objA01 = AbstractC42831uN.A00(interfaceC09350Kg, c22715AqH);
                c0ay = C0AY.A02;
                if (objA01 != c0ay) {
                    objA01 = C0Es.A00;
                    break;
                }
                break;
            case 2:
                C58423TEr c58423TEr = new C58423TEr();
                C10700Qz c10700Qz = new C10700Qz();
                DragGestureNode dragGestureNode = (DragGestureNode) this.A00;
                c10700Qz.element = TVU.A04(dragGestureNode).Beg(0L);
                objA01 = AbstractC42831uN.A00(interfaceC09350Kg, new C29043Dm5(dragGestureNode, interfaceC60172UCc, null, new C28923Diy(dragGestureNode, 0), C59819TyB.A00(dragGestureNode, 11), new C59824TyG(0, dragGestureNode, interfaceC60172UCc, c58423TEr), new C59835TyR(0, dragGestureNode, c58423TEr, c10700Qz), new C59841TyX(dragGestureNode, c58423TEr, 1)));
                c0ay = C0AY.A02;
                break;
            default:
                c22715AqH = new C22715AqH(interfaceC60172UCc, TapGestureDetectorKt.A00, null, null, new C36872Heh(this.A00, 39), null, 1);
                objA01 = AbstractC42831uN.A00(interfaceC09350Kg, c22715AqH);
                c0ay = C0AY.A02;
                if (objA01 != c0ay) {
                }
                break;
        }
        return objA01 != c0ay ? C0Es.A00 : objA01;
    }
}
