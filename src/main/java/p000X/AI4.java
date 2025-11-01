package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.contextmenu.event.ContextMenuItemImpressionEvent;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AI4 implements InterfaceC22127AgD {
    public FbUserSession A00;
    public ThreadKey A01;
    public C4H5 A02;
    public InterfaceC875945w A03;
    public InterfaceC90084Ig A04;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 2);
        A1Z a1z = A1Z.A00;
        InterfaceC90084Ig interfaceC90084Ig = this.A04;
        a1z.A00(this.A00, this.A01, this.A02, this.A03, interfaceC21908AcS, interfaceC90084Ig);
    }

    @Override // p000X.InterfaceC22127AgD
    public void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        AbstractC93754aD.A1L(fbUserSession, interfaceC21908AcS);
        C271918d.A00(69095).get();
        if (C18N.A1X(C1CO.A03(), 72341122009143839L)) {
            C4H5 c4h5 = this.A02;
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
            C9ZB c9zb = C9ZB.A0u;
            C24750yX.A0G(interfaceC164647mX, 0);
            ContextMenuItemImpressionEvent contextMenuItemImpressionEvent = new ContextMenuItemImpressionEvent();
            contextMenuItemImpressionEvent.A01 = interfaceC164647mX;
            contextMenuItemImpressionEvent.A00 = c9zb;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4h5.ARf(contextMenuItemImpressionEvent);
        }
    }
}
