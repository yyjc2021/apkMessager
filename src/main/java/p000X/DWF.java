package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchAiImagineCreateForSuggestedActionEvent;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DWF implements InterfaceC22127AgD {
    public C4H5 A00;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 2);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (interfaceC164647mX instanceof C5W2) {
            C24750yX.A0K(interfaceC164647mX, AbstractC165597oP.A00(659));
            C4H5 c4h5 = this.A00;
            CKZ ckz = CKZ.A0D;
            String str = ((C5W2) interfaceC164647mX).A03;
            C23895BPx c23895BPx = new C23895BPx();
            c23895BPx.A00 = str;
            c23895BPx.A01 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LaunchAiImagineCreateForSuggestedActionEvent launchAiImagineCreateForSuggestedActionEvent = new LaunchAiImagineCreateForSuggestedActionEvent();
            launchAiImagineCreateForSuggestedActionEvent.A00 = ckz;
            launchAiImagineCreateForSuggestedActionEvent.A01 = c23895BPx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4h5.ARf(launchAiImagineCreateForSuggestedActionEvent);
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
