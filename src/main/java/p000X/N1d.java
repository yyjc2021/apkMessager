package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes9.dex */
public final class N1d {
    public C4AO A00;

    public void A00(FbUserSession fbUserSession, OV3 ov3, Integer num, String str) {
        MailboxFutureImpl mailboxFutureImplA0A;
        MailboxCallback ns8;
        AbstractC93764aE.A13(fbUserSession, str, num);
        C4AO c4ao = this.A00;
        if (c4ao != null) {
            c4ao.cancel();
        }
        this.A00 = null;
        if (num == C0RG.A00) {
            C46259LvB c46259LvB = (C46259LvB) C1C7.A02(null, fbUserSession, 66925);
            long j = Long.parseLong(str);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46259LvB.mMailboxApiHandleMetaProvider.ARm(0);
            mailboxFutureImplA0A = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA0A, interfaceExecutorC879147rARm, new LBQ(mailboxFutureImplA0A, c46259LvB, 14, j), false);
            ns8 = new L8H(ov3, 29);
        } else {
            C37781kC c37781kC = (C37781kC) C1C7.A02(null, fbUserSession, 65700);
            mailboxFutureImplA0A = c37781kC.A0A(str, 888L);
            ns8 = new Ns8(ov3, c37781kC, num, str, 13);
        }
        this.A00 = (C4AO) mailboxFutureImplA0A.addResultCallback(ns8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01(FbUserSession fbUserSession, OV3 ov3, Integer num, String str, boolean z) {
        MailboxFutureImpl mailboxFutureImplA00;
        int i;
        C46259LvB c46259LvB;
        MailboxCallback ns8;
        AbstractC93764aE.A13(fbUserSession, str, num);
        C4AO c4ao = this.A00;
        if (c4ao != null) {
            c4ao.cancel();
        }
        this.A00 = null;
        if (num == C0RG.A00) {
            C46259LvB c46259LvB2 = (C46259LvB) C1C7.A02(null, fbUserSession, 66925);
            long j = Long.parseLong(str);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46259LvB2.mMailboxApiHandleMetaProvider.ARm(0);
            mailboxFutureImplA00 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA00, interfaceExecutorC879147rARm, new LBQ(mailboxFutureImplA00, c46259LvB2, 13, j), false);
            ns8 = new L8H(ov3, 28);
        } else {
            if (z) {
                C37781kC c37781kC = (C37781kC) C1C7.A02(null, fbUserSession, 65700);
                mailboxFutureImplA00 = c37781kC.A09(str, 888L);
                i = 11;
                c46259LvB = c37781kC;
            } else {
                C46259LvB c46259LvB3 = (C46259LvB) C1C7.A02(null, fbUserSession, 66925);
                mailboxFutureImplA00 = c46259LvB3.A00(str, 888L);
                i = 12;
                c46259LvB = c46259LvB3;
            }
            ns8 = new Ns8(ov3, c46259LvB, num, str, i);
        }
        this.A00 = (C4AO) mailboxFutureImplA00.addResultCallback(ns8);
    }
}
