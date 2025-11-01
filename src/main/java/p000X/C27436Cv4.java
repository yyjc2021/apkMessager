package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.channels.pause.model.PauseDuration;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Cv4 */
/* loaded from: classes6.dex */
public final class C27436Cv4 {
    public final C273418w A00 = AbstractC22354AkF.A0F();

    public final void A00(FbUserSession fbUserSession, PauseDuration pauseDuration, ThreadKey threadKey, String str) {
        C24750yX.A0I(fbUserSession, threadKey);
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 65699);
        long jA0w = threadKey.A0w();
        int i = pauseDuration.pauseOrdinal;
        C22463Am3 c22463Am3A00 = C22463Am3.A00(mutableLiveDataA0A, this, 27);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22463Am3A00);
        if (interfaceExecutorC879147rARm.CtE(new C59055ThU(mailboxFeatureA0Z, mailboxFutureImplA06, mailboxFutureImplA04, str, i, 0, jA0w))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA06.cancel(false);
    }
}
