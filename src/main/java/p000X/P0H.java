package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class P0H extends AbstractC878046y {
    public static final C53939QjM A00(C45U c45u) {
        C54052Qn8 c54052Qn8 = C53939QjM.A05;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C53939QjM c53939QjM = new C53939QjM();
        c53939QjM.A00 = c1AeA0D;
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        c53939QjM.A04 = C273318u.A03(interfaceC76673fl, 65552);
        c53939QjM.A01 = C273318u.A03(interfaceC76673fl, 66026);
        c53939QjM.A02 = C273318u.A03(interfaceC76673fl, 148327);
        c53939QjM.A03 = C27791Ba.A00((Context) C273418w.A0D(c53939QjM.A01), 148463);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53939QjM;
    }

    public static final C53884Qhy A01() {
        return new C53884Qhy();
    }
}
