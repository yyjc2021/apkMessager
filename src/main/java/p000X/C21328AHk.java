package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchMemuMakeProfilePicEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.AHk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21328AHk implements InterfaceC22127AgD {
    public C4H5 A00;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 2);
        C4H5 c4h5 = this.A00;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        AbstractC165607oQ.A1U(C9ZB.A0D, c4h5, interfaceC164647mX);
        C24750yX.A0G(interfaceC164647mX, 0);
        LaunchMemuMakeProfilePicEvent launchMemuMakeProfilePicEvent = new LaunchMemuMakeProfilePicEvent();
        launchMemuMakeProfilePicEvent.A00 = interfaceC164647mX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(launchMemuMakeProfilePicEvent);
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
