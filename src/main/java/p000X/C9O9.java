package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9O9 */
/* loaded from: classes5.dex */
public final class C9O9 extends C1H4 {
    public static final InterfaceC21981Ade A04 = C21238ADt.A00;
    public static final InterfaceC22326Ajn A05 = new C183748kl();
    public static final InterfaceC22117Afz A06 = new C21243ADy();
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public InterfaceC30123E9j A02;
    public C181488gO A03;

    private final C9LM A05(C1GB c1gb, InterfaceC881248q interfaceC881248q, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, boolean z) {
        boolean z2 = c181488gO.A0a;
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A1G, new C22667ApT(17, interfaceC881248q, this, c181488gO), 2);
        C24750yX.A0G(interfaceC187048r6, 2);
        C9LM c9lm = new C9LM();
        c9lm.A00 = c1gb;
        c9lm.A02 = interfaceC187048r6;
        c9lm.A03 = z2;
        c9lm.A04 = z;
        c9lm.A01 = c29xA0V;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9lm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA08;
        C178428aA c178428aAA2N;
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        C271918d c271918dA00 = C271918d.A00(68160);
        C271918d c271918dA002 = C271918d.A00(68234);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 115408);
        C8Z1 c8z1 = (C8Z1) AbstractC29061Hl.A06(fbUserSession, 68163);
        C181488gO c181488gO = this.A03;
        Message message = c181488gO.A03;
        Integer numA01 = c8z1.A01(message, null, null);
        if (numA01 == C0RG.A15) {
            C18960nH.A0G("MessageReplyComponent", "Unexpected type for reply content");
            return null;
        }
        if (!c8z1.A06(((C6TM) c271918dA002.get()).A00(c181488gO)) && c8z1.A05(message)) {
            return null;
        }
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        C183868ky c183868ky = (C183868ky) c29931LmA0L.get();
        boolean zA00 = ((C135916Yw) c271918dA00.get()).A00();
        InterfaceC30123E9j interfaceC30123E9j = this.A02;
        if (!zA00) {
            switch (numA01.intValue()) {
                case 0:
                case 4:
                case 5:
                    zA00 = false;
                    break;
                case 1:
                    C184618mH c184618mH = new C184618mH(c479229a.A06, new C184598mF());
                    C184598mF c184598mF = c184618mH.A01;
                    c184598mF.A01 = fbUserSession;
                    BitSet bitSet = c184618mH.A02;
                    bitSet.set(0);
                    c184598mF.A06 = c181488gO;
                    bitSet.set(1);
                    c184598mF.A02 = interfaceC187048r6;
                    bitSet.set(2);
                    c184598mF.A03 = A04;
                    c184618mH.A0a(16.0f);
                    c184618mH.A0p(16.0f);
                    c184618mH.A1L(C01882._name_removed__res_0x7f19002c);
                    c184618mH.A1z(AnonymousClass277.VERTICAL, 2132344837);
                    c184598mF.A05 = null;
                    return A05(c184618mH.A2N(), c479229a, interfaceC187048r6, c181488gO, true);
                case 2:
                    MessageRepliedTo messageRepliedTo = message.A0G;
                    if (messageRepliedTo == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (c8z1.A00(messageRepliedTo).isEmpty()) {
                        return null;
                    }
                    ImageAttachmentData imageAttachmentData = (ImageAttachmentData) c8z1.A00(messageRepliedTo).get(0);
                    AbstractC201269gn abstractC201269gn = message.A2I ? (AbstractC201269gn) AbstractC272018e.A05(68161) : null;
                    C8W7 c8w7 = new C8W7(c479229a.A06, new C8W6());
                    c8w7.A2P(fbUserSession);
                    c8w7.A2P(C18P.A0K());
                    c8w7.A2T(c181488gO);
                    c8w7.A2S(message.A0V);
                    c8w7.A2Q(imageAttachmentData);
                    c8w7.A2R(interfaceC187048r6);
                    c8w7.A17(2132025864);
                    c8w7.A0c(97.0f);
                    c8w7.A0e(154.0f);
                    c8w7.A01.A0A = abstractC201269gn;
                    c1gbA2N = c8w7.A2N();
                    return A05(c1gbA2N, c479229a, interfaceC187048r6, c181488gO, false);
                case 3:
                    C1923594y c1923594y = new C1923594y(c479229a.A06, new C94x());
                    C94x c94x = c1923594y.A01;
                    c94x.A00 = fbUserSession;
                    BitSet bitSet2 = c1923594y.A02;
                    bitSet2.set(0);
                    c94x.A07 = c181488gO;
                    bitSet2.set(3);
                    c94x.A01 = interfaceC187048r6;
                    bitSet2.set(6);
                    c94x.A02 = A05;
                    bitSet2.set(4);
                    c94x.A03 = A06;
                    bitSet2.set(5);
                    c94x.A09 = false;
                    bitSet2.set(2);
                    c94x.A08 = false;
                    bitSet2.set(1);
                    c94x.A06 = new AE6(c8z1);
                    c94x.A0A = false;
                    c1923594y.A0c(97.0f);
                    c1923594y.A0e(154.0f);
                    AbstractC165627oS.A1F(c1923594y, bitSet2, c1923594y.A03, 7);
                    c1gbA2N = c1923594y.A01;
                    return A05(c1gbA2N, c479229a, interfaceC187048r6, c181488gO, false);
                case 6:
                    return new C96R(fbUserSession, interfaceC187048r6, c181488gO, true, false);
                default:
                    return null;
            }
        }
        Message message2 = c181488gO.A03;
        MessageRepliedTo messageRepliedTo2 = message2.A0G;
        if (messageRepliedTo2 == null) {
            throw AnonymousClass001.A0O();
        }
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        C178458aD c178458aD = new C178458aD(message2.A0V, num, 2, false, c181488gO.A0a, false, false, false, false, !zA00, false, false, false, false, false, false, false, false, false, false);
        C178478aF c178478aFA05 = C178468aE.A05(c479229a.AgU());
        c178478aFA05.A2P(fbUserSession);
        if (numA01 == C0RG.A00) {
            strA08 = messageRepliedTo2.A0E;
            if (strA08 == null) {
                throw AnonymousClass001.A0O();
            }
        } else {
            strA08 = AbstractC480029j.A08(c479229a, 2132025862);
        }
        if (zA00) {
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(null, C0RG.A03, 0, AbstractC480029j.A03(new C479229a(c479229a.AgU())));
            C24750yX.A0G(interfaceC187048r6, 3);
            C9LN c9ln = new C9LN();
            c9ln.A00 = fbUserSession;
            c9ln.A04 = c181488gO;
            c9ln.A02 = interfaceC187048r6;
            c9ln.A03 = interfaceC30123E9j;
            c9ln.A01 = c29xA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c178428aAA2N = c9ln;
        } else {
            C178438aB c178438aBA05 = C178428aA.A05(c479229a.AgU());
            c178438aBA05.A2P(fbUserSession);
            c178438aBA05.A2R(c178458aD);
            c178438aBA05.A2Q(interfaceC187048r6);
            c178438aBA05.A2S(c183868ky.A05(strA08, C183868ky.A00(c183868ky)));
            c178428aAA2N = c178438aBA05.A2N();
        }
        c178478aFA05.A2Q(c178428aAA2N);
        c178478aFA05.A2S(c178458aD);
        c178478aFA05.A2R(interfaceC187048r6);
        AbstractC165617oR.A1L(c178478aFA05, new C29979E3u(48, c181488gO, interfaceC30123E9j, this, c479229a));
        return c178478aFA05.A2N();
    }
}
