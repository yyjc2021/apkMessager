package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.composer.forward.event.ForwardMessageEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.AHq, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21334AHq implements InterfaceC22127AgD {
    public NavigationTrigger A00;
    public C4H5 A01;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 2);
        C4H5 c4h5 = this.A01;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        AbstractC165607oQ.A1U(C9ZB.A0U, c4h5, interfaceC164647mX);
        NavigationTrigger navigationTrigger = this.A00;
        C24750yX.A0I(interfaceC164647mX, navigationTrigger);
        ForwardMessageEvent forwardMessageEvent = new ForwardMessageEvent();
        forwardMessageEvent.A01 = interfaceC164647mX;
        forwardMessageEvent.A00 = navigationTrigger;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(forwardMessageEvent);
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
