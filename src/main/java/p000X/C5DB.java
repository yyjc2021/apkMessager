package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5DB */
/* loaded from: classes4.dex */
public final class C5DB implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C5DC c5dc = (C5DC) e7d;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c41681s6, c5dc, c79793nF);
        C25310BuY c25310BuY = new C25310BuY();
        C154557Js c154557Js = new C154557Js(c25310BuY, c41681s6, 0, 0);
        c154557Js.A03 = new String[]{"fbUserSession", "model"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c154557Js.A02 = bitSetA1D;
        c154557Js.A01 = c25310BuY;
        c154557Js.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25310BuY.A01 = fbUserSession;
        bitSetA1D.set(0);
        c25310BuY.A00 = ((AbstractC88894Cm) c154557Js).A02.A01(c79793nF.A00);
        c154557Js.A01.A02 = c5dc;
        BitSet bitSet = c154557Js.A02;
        bitSet.set(1);
        AbstractC88894Cm.A00(bitSet, c154557Js.A03);
        c154557Js.A0D();
        C25310BuY c25310BuY2 = c154557Js.A01;
        C24750yX.A0C(c25310BuY2);
        return c25310BuY2;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C5DC.class;
    }
}
