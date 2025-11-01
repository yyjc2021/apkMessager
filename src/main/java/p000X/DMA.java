package p000X;

import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.p116ui.emoji.model.Emoji;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes6.dex */
public final class DMA implements E7X {

    /* renamed from: $t */
    public final int f1248$t;
    public final Object A00;

    public DMA(Object obj, int i) {
        this.f1248$t = i;
        this.A00 = obj;
    }

    @Override // p000X.E7X
    public final void C2l(CL1 cl1, Emoji emoji, String str, boolean z) {
        switch (this.f1248$t) {
            case 0:
                C24750yX.A0G(emoji, 0);
                ((C24857BmY) this.A00).A03.C2j(emoji.A00());
                return;
            case 1:
                C24750yX.A0G(emoji, 0);
                C27596CyH c27596CyH = ((C25185Brq) this.A00).A05;
                if (c27596CyH != null) {
                    if (C24750yX.areEqual(emoji.A00(), "HOTLIKE")) {
                        emoji = null;
                    }
                    c27596CyH.A00(emoji, null);
                    return;
                }
                return;
            case 2:
                AbstractC93754aD.A1L(emoji, cl1);
                DHY dhy = (DHY) this.A00;
                CallerContext callerContext = DHY.A0e;
                BottomSheetBehavior bottomSheetBehavior = dhy.A0S;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.A0B(4);
                }
                int i = 0;
                String strA00 = emoji.A00();
                int iOrdinal = dhy.A0I.ordinal();
                if (iOrdinal == 0) {
                    int i2 = dhy.A00;
                    int length = dhy.A0b.length;
                    if (i2 < length) {
                        while (true) {
                            if (i < length) {
                                if (C24750yX.areEqual(strA00, dhy.A0b[i])) {
                                    String[] strArr = dhy.A0b;
                                    strArr[i] = strArr[i2];
                                } else {
                                    i++;
                                }
                            }
                        }
                        dhy.A0b[i2] = strA00;
                        boolean[] zArr = dhy.A0d;
                        int i3 = dhy.A00;
                        zArr[i3] = z;
                        dhy.A0a[i3] = cl1;
                        DHY.A03(dhy);
                    }
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    dhy.A0d[0] = z;
                    dhy.A0W = strA00;
                    dhy.A0a[0] = cl1;
                    C26991Cmt c26991Cmt = dhy.A0K;
                    if (c26991Cmt != null) {
                        c26991Cmt.A00.A10();
                    }
                }
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("emoji", emoji);
                BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) C273418w.A0D(dhy.A08);
                C1ER.A00(C1EO.A00(bundleA0G, dhy.A06, DHY.A0e, blueServiceOperationFactory, C18M.A00(16), 210048776), true);
                return;
            case 3:
                C24750yX.A0G(emoji, 0);
                C27169Cq0 c27169Cq0 = ((C24692Bjt) this.A00).A02;
                C25241Bst c25241Bst = c27169Cq0.A00;
                BlueServiceOperationFactory blueServiceOperationFactory2 = (BlueServiceOperationFactory) C273418w.A0D(c25241Bst.A09);
                C1ER.A00(C1EO.A00(AbstractC071909t.A00(AbstractC93754aD.A1b("emoji", emoji)), c25241Bst.A01, AbstractC26652ChM.A00, blueServiceOperationFactory2, C18M.A00(16), 704576942), true);
                C273418w.A0G(c25241Bst.A08);
                C209929yn.A00(c27169Cq0.A01, emoji.toString(), 2);
                ((InterfaceC22289Aj9) C273418w.A0D(c25241Bst.A02)).CrE();
                return;
            default:
                C24750yX.A0G(emoji, 0);
                ((C24776BlF) this.A00).A06.C2g(emoji.A00());
                return;
        }
    }
}
