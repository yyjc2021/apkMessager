package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class IEM extends AbstractC878046y {
    public static final J7Z A00(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        J7Z j7z = new J7Z();
        j7z.A02 = c1AeA0D;
        j7z.A04 = C273518x.A00(65892);
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        j7z.A03 = C273318u.A03(interfaceC76673fl, 101264);
        Context contextA09 = ECI.A09(interfaceC76673fl);
        j7z.A00 = C27791Ba.A00(contextA09, 99535);
        j7z.A01 = C27791Ba.A00(contextA09, 65901);
        j7z.A05 = new C43226KbD(c1AeA0D, 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j7z;
    }
}
