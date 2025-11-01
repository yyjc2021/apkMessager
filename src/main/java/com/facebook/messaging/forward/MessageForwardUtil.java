package com.facebook.messaging.forward;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.xma.richresponse.service.MsysRichResponseService;
import com.facebook.xapp.messaging.composer.forward.event.ForwardMessageEvent;
import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import p000X.AMA;
import p000X.AMB;
import p000X.AMD;
import p000X.AME;
import p000X.AbstractC187088rA;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C113955Wf;
import p000X.C1299069p;
import p000X.C130736Db;
import p000X.C18N;
import p000X.C1CO;
import p000X.C22451Alr;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C29052DmE;
import p000X.C5QF;
import p000X.C5WW;
import p000X.C83s;
import p000X.C9I0;
import p000X.C9I1;
import p000X.C9II;
import p000X.C9IU;
import p000X.GDE;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC164647mX;
import p000X.InterfaceC21875Abu;
import p000X.InterfaceC30102E8o;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class MessageForwardUtil {
    public static final MessageForwardUtil A00 = new MessageForwardUtil();

    /* JADX WARN: Removed duplicated region for block: B:18:0x0048 A[PHI: r4
      0x0048: PHI (r4v5 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:17:0x0046, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0083 A[PHI: r4
      0x0083: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v5 java.lang.String), (r4v5 java.lang.String) binds: [B:17:0x0046, B:19:0x004a, B:21:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Message A00(Message message, InterfaceC164647mX interfaceC164647mX, String str) {
        String str2;
        C24750yX.A0G(message, 0);
        C24750yX.A0H(interfaceC164647mX, 1, str);
        C130736Db c130736Db = (C130736Db) interfaceC164647mX.B09(C1299069p.A00);
        AiForwardedMetadata aiForwardedMetadata = (AiForwardedMetadata) interfaceC164647mX.B09(C5WW.A00);
        ParticipantInfo participantInfo = message.A0L;
        if ((participantInfo == null || C24750yX.areEqual(participantInfo.A0G.f3830id, str)) && ((c130736Db == null || !c130736Db.A04) && aiForwardedMetadata == null)) {
            return message;
        }
        C9II c9ii = (C9II) interfaceC164647mX.B09(AMA.A00);
        String str3 = null;
        if (c130736Db == null || (str2 = c130736Db.A02) == null || str2.length() == 0) {
            str2 = c9ii != null ? c9ii.A03 : null;
            if (c130736Db != null) {
                String str4 = c130736Db.A03;
                if (str4 != null && str4.length() != 0) {
                    str3 = str4;
                } else if (c9ii != null) {
                    str3 = c9ii.A02;
                }
            }
        }
        boolean z = ThreadKey.A0X(message.A0V) || (aiForwardedMetadata != null && aiForwardedMetadata.A01);
        C5QF c5qf = new C5QF(message);
        c5qf.A2B = true;
        c5qf.A1d = str2;
        c5qf.A1e = str3;
        c5qf.A0m = new AiForwardedMetadata(aiForwardedMetadata != null && aiForwardedMetadata.A00, z);
        return AbstractC93734aB.A0g(c5qf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(FbUserSession fbUserSession, MessageForwardUtil messageForwardUtil, ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        AbstractC187088rA abstractC187088rA;
        AMB amb;
        AME ame;
        if (C22451Alr.A01(46, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(messageForwardUtil, interfaceC09350Kg, 46);
            }
        }
        Object objA00 = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (interfaceC164647mX instanceof C113955Wf) {
                C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
                if (C83s.A02(c113955Wf)) {
                    C272118f.A01(67762);
                    AbstractC93754aD.A1N(fbUserSession, threadKey, 1);
                    if (threadKey.A15() || !C18N.A1X(C1CO.A08(), 36325351627184426L)) {
                        return c113955Wf.A6k(AMB.A00, new C9IU(AME.A00));
                    }
                    MsysRichResponseService msysRichResponseService = (MsysRichResponseService) C272118f.A01(69435);
                    String str = ((AbstractC187088rA) c113955Wf).A08;
                    long jA0B = C18N.A0B(C1CO.A08(), 36606826604011514L);
                    c22451Alr.A01 = interfaceC164647mX;
                    c22451Alr.A00 = 1;
                    objA00 = msysRichResponseService.A00(fbUserSession, str, c22451Alr, jA0B);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                }
            }
            return interfaceC164647mX;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        interfaceC164647mX = (InterfaceC164647mX) c22451Alr.A01;
        C0AX.A01(objA00);
        InterfaceC21875Abu interfaceC21875Abu = (InterfaceC21875Abu) objA00;
        if (interfaceC21875Abu instanceof C9I1) {
            abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            amb = AMB.A00;
            C9I1 c9i1 = (C9I1) interfaceC21875Abu;
            String str2 = c9i1.A01;
            String str3 = c9i1.A00;
            C24750yX.A0H(str2, 1, str3);
            AMD amd = new AMD();
            amd.A01 = str2;
            amd.A00 = str3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ame = amd;
        } else {
            if (!(interfaceC21875Abu instanceof C9I0)) {
                throw C18N.A16();
            }
            abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            amb = AMB.A00;
            ame = AME.A00;
        }
        return abstractC187088rA.A6k(amb, new C9IU(ame));
    }

    public static final void A02(Context context, FbUserSession fbUserSession, GDE gde, ThreadKey threadKey, InterfaceC30102E8o interfaceC30102E8o, ForwardMessageEvent forwardMessageEvent, String str) {
        C24750yX.A0G(gde, 5);
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC42681u7.A02(null, null, new C29052DmE(context, fbUserSession, gde, threadKey, interfaceC30102E8o, forwardMessageEvent, str, null), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A0C)), 3);
    }
}
