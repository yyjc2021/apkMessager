package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.6iW */
/* loaded from: classes4.dex */
public final class C140936iW extends C94B {
    public C1Ae A00;
    public C273418w A01;
    public KE9 A02;
    public AET A03;

    @Override // p000X.C94B
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c181488gO);
        C24750yX.A0G(c41681s6, 3);
        C196779Ow c196779Ow = new C196779Ow();
        C154497Jm c154497Jm = new C154497Jm(c196779Ow, c41681s6, 0, 0);
        c154497Jm.A03 = new String[]{"fbUserSession", "liveLocationActiveStyleRenderer", "liveLocationInactiveStyleRenderer", "rowMessageItem", "viewCompatStyleRendererHelper"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c154497Jm.A02 = bitSetA1D;
        c154497Jm.A01 = c196779Ow;
        c154497Jm.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c196779Ow.A00 = fbUserSession;
        bitSetA1D.set(0);
        c196779Ow.A04 = c181488gO;
        bitSetA1D.set(3);
        c196779Ow.A06 = interfaceC187018r0;
        c196779Ow.A01 = interfaceC187048r6;
        C183038jQ c183038jQ = (C183038jQ) C273418w.A0D(this.A01);
        C196779Ow c196779Ow2 = c154497Jm.A01;
        c196779Ow2.A05 = c183038jQ;
        BitSet bitSet = c154497Jm.A02;
        bitSet.set(4);
        c196779Ow2.A02 = this.A02;
        bitSet.set(zA0Q ? 1 : 0);
        c196779Ow2.A03 = this.A03;
        bitSet.set(2);
        AbstractC88894Cm.A04(bitSet, c154497Jm.A03);
        c154497Jm.A0D();
        C196779Ow c196779Ow3 = c154497Jm.A01;
        C24750yX.A0C(c196779Ow3);
        return c196779Ow3;
    }
}
