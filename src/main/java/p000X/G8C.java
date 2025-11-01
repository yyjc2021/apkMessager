package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class G8C {
    public final C273418w A00 = C273318u.A00(81996);

    public final SettableFuture A00(FbUserSession fbUserSession, ThreadKey threadKey, int i) {
        SettableFuture settableFutureA0f = C18N.A0f();
        ((C30400ELj) C273418w.A0D(this.A00)).A02(threadKey, i);
        AbstractC272018e.A05(147480);
        long j = threadKey.A04;
        ECr eCr = new ECr(settableFutureA0f, 77);
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 81924);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCr);
        if (!interfaceExecutorC879147rARm.CtE(new DT1(i, 7, j, mailboxFeatureA0Z, mailboxFutureImplA06))) {
            mailboxFutureImplA06.cancel(false);
        }
        return settableFutureA0f;
    }
}
