package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Kz */
/* loaded from: classes5.dex */
public final class C195789Kz extends C1H4 {
    public FbUserSession A00;
    public ImageAttachmentData A01;
    public Message A02;
    public InterfaceC22217Ahu A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, AYQ.A00);
        C208919wN c208919wN = (C208919wN) c2jgA00.A00();
        Message message = this.A02;
        C24750yX.A0G(message, 0);
        c208919wN.A00 = message;
        C41681s6 c41681s6 = c479229a.A06;
        C9PI c9pi = new C9PI();
        C9J1 c9j1 = new C9J1(c9pi, c41681s6, 0, 0);
        c9j1.A03 = new String[]{"fbUserSession", "imageAttachmentData", "message", "videoStickerContainer", "videoStickerPlayerListener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c9j1.A02 = bitSetA1D;
        c9j1.A01 = c9pi;
        c9j1.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9pi.A00 = this.A00;
        bitSetA1D.set(0);
        C208919wN c208919wN2 = (C208919wN) c2jgA00.A00();
        C9PI c9pi2 = c9j1.A01;
        c9pi2.A04 = c208919wN2;
        BitSet bitSet = c9j1.A02;
        bitSet.set(3);
        c9pi2.A01 = this.A01;
        bitSet.set(1);
        c9pi2.A02 = message;
        bitSet.set(2);
        c9pi2.A03 = this.A03;
        bitSet.set(4);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c9j1, AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(null, C0RG.A00, new ED7(16, c2jgA00, this)), C0RG.A01, new ED7(17, c2jgA00, this)));
        AbstractC88894Cm.A05(c9j1.A02, c9j1.A03, 5);
        c9j1.A0D();
        C9PI c9pi3 = c9j1.A01;
        C24750yX.A0C(c9pi3);
        return c9pi3;
    }
}
