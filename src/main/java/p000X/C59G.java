package p000X;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.59G, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C59G implements InterfaceC162257iR {
    @Override // p000X.InterfaceC162257iR
    public C121095nC AKU(Context context, int i, int i2, boolean z, boolean z2) {
        GridLayoutManager gridLayoutManager = z2 ? new GridLayoutManager(context, z, i, i2) : new C121075nA(context, z, i, i2);
        final C121095nC c121095nC = new C121095nC();
        c121095nC.A00 = gridLayoutManager;
        gridLayoutManager.A03 = new C4NQ() { // from class: X.5nD
            @Override // p000X.C4NQ
            public int A00(int i3) {
                C4Ln c4LnB9b;
                C121095nC c121095nC2 = c121095nC;
                InterfaceC90524Kj interfaceC90524Kj = c121095nC2.A01;
                if (interfaceC90524Kj == null || (c4LnB9b = interfaceC90524Kj.B9b(i3)) == null) {
                    return 1;
                }
                return c4LnB9b.BXt() ? c121095nC2.A00.A02 : c4LnB9b.BF3();
            }
        };
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c121095nC;
    }
}
