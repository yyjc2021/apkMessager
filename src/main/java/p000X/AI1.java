package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes5.dex */
public final class AI1 implements InterfaceC22127AgD {
    public FbUserSession A00;
    public ThreadKey A01;
    public C2J8 A02;
    public C4H5 A03;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 2);
        this.A02.A0t(this.A01, "message_long_press_meta_ai_edit_image");
        C4H5 c4h5 = this.A03;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        AbstractC165607oQ.A1U(C9ZB.A07, c4h5, interfaceC164647mX);
        AbstractC165637oT.A1M(C6EI.A0C(interfaceC164647mX) ? CKZ.A08 : CKZ.A09, c4h5, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22127AgD
    public void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        this.A02.A0u(this.A01, "message_long_press_meta_ai_edit_image");
    }
}
