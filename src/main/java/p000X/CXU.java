package p000X;

import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.memberlist.model.ParticipantsListSource;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes6.dex */
public final class CXU {
    public Observer A00;
    public C273418w A01;
    public ThreadKey A02;
    public C23115AxR A03;
    public C26976Cme A04;
    public C0K4 A05;
    public C0K4 A06;

    public final void A00(int i) {
        C23115AxR c23115AxR = this.A03;
        ParticipantsListSource participantsListSource = c23115AxR.A04;
        ParticipantsListSource participantsListSource2 = i == 1 ? ParticipantsListSource.A02 : ParticipantsListSource.A03;
        if (participantsListSource != participantsListSource2) {
            c23115AxR.A07 = "";
            c23115AxR.A08 = true;
            c23115AxR.A09 = false;
            c23115AxR.A02.A00(c23115AxR, C17700kr.A00);
        }
        c23115AxR.A04 = participantsListSource2;
        FbUserSession fbUserSession = c23115AxR.A01;
        if (c23115AxR.A09 || !c23115AxR.A08) {
            return;
        }
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A04(c23115AxR.A00, fbUserSession, 68617);
        long jA0w = c23115AxR.A03.A0w();
        String str = c23115AxR.A07;
        int i2 = c23115AxR.A04.value;
        DTZ dtz = DTZ.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, dtz);
        if (interfaceExecutorC879147rARm.CtE(new C56317S0l(mailboxFutureImplA06, mailboxFeature, str, i2, 0, jA0w))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
