package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SGx extends AbstractC878046y {
    public static final C57159ShM A00(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C57159ShM c57159ShM = new C57159ShM();
        c57159ShM.A01 = c1AeA0D;
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        c57159ShM.A03 = C273318u.A03(interfaceC76673fl, 49277);
        c57159ShM.A00 = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        c57159ShM.A02 = AbstractC165607oQ.A0O();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57159ShM;
    }

    public static final C57160ShN A01(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C57160ShN c57160ShN = new C57160ShN();
        c57160ShN.A01 = c1AeA0D;
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        c57160ShN.A03 = C273318u.A03(interfaceC76673fl, 49277);
        c57160ShN.A00 = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        c57160ShN.A02 = AbstractC165607oQ.A0O();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57160ShN;
    }
}
