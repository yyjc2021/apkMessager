package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.text.event.InsertTextEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.AHx, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21341AHx implements InterfaceC22127AgD {
    public ThreadKey A00;
    public C2J8 A01;
    public C4H5 A02;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        AbstractC93754aD.A1K(c41681s6, interfaceC21908AcS);
        this.A01.A0t(this.A00, "message_long_press_meta_ai_reimagine");
        C4H5 c4h5 = this.A02;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        AbstractC165607oQ.A1U(C9ZB.A0E, c4h5, interfaceC164647mX);
        AbstractC165637oT.A1N(c4h5, interfaceC164647mX);
        AbstractC165647oU.A1B(c4h5, EnumC134246Ry.A03, null);
        String strA0P = c41681s6.A0P(2132018200);
        InsertTextEvent insertTextEvent = new InsertTextEvent();
        insertTextEvent.A00 = strA0P;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(insertTextEvent);
    }

    @Override // p000X.InterfaceC22127AgD
    public void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        this.A01.A0u(this.A00, "message_long_press_meta_ai_reimagine");
    }
}
