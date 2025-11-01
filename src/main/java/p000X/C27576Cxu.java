package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Cxu */
/* loaded from: classes6.dex */
public final class C27576Cxu {
    public final C273418w A00 = AbstractC93734aB.A0d();

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(FbUserSession fbUserSession, ThreadKey threadKey, String str) throws NumberFormatException {
        C5Qk c5QkA00;
        AbstractC93764aE.A13(str, threadKey, fbUserSession);
        C46266LvI c46266LvI = (C46266LvI) C1C7.A05(fbUserSession, 99772);
        if (threadKey.A15()) {
            long j = Long.parseLong(str);
            long jA0x = threadKey.A0x();
            long jA00 = C273418w.A00(this.A00);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46266LvI.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new DT9(c46266LvI, mailboxFutureImplA04, 1, j, jA0x, jA00), false);
            c5QkA00 = mailboxFutureImplA04;
        } else {
            c5QkA00 = c46266LvI.A00(str, 1, threadKey.A0x(), C273418w.A00(this.A00));
        }
        C24750yX.A0F(c5QkA00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A01(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C5Qk c5QkA00;
        AbstractC93764aE.A13(str, threadKey, fbUserSession);
        C46266LvI c46266LvI = (C46266LvI) C1C7.A05(fbUserSession, 99772);
        if (threadKey.A15()) {
            Long lA0g = AbstractC18180ln.A0g(str);
            if (lA0g == null) {
                return;
            }
            long jLongValue = lA0g.longValue();
            long jA0x = threadKey.A0x();
            long jA00 = C273418w.A00(this.A00);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c46266LvI, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new DT9(c46266LvI, mailboxFutureImplA04, 0, jLongValue, jA0x, jA00), false);
            c5QkA00 = mailboxFutureImplA04;
        } else {
            c5QkA00 = c46266LvI.A00(str, 0, threadKey.A0x(), C273418w.A00(this.A00));
        }
        C24750yX.A0F(c5QkA00);
    }
}
