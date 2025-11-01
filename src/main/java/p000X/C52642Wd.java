package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2Wd */
/* loaded from: classes2.dex */
public final class C52642Wd {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Map A03;

    public C52642Wd(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = C273518x.A00(68574);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = AbstractC29061Hl.A00(contextA00, fbUserSession, 65611);
        this.A00 = C273518x.A00(16422);
        this.A03 = Collections.synchronizedMap(new HashMap());
    }

    public final void A00() {
        MailboxFeature mailboxFeature = (MailboxFeature) this.A01.A00.get();
        PrivacyContext privacyContextA00 = ((C48272Au) this.A02.A00.get()).A00("3172025686357200");
        C62232rt c62232rt = new C62232rt(this, 31);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(c62232rt);
        if (interfaceExecutorC879147rARm.CtE(new C56228Ryc(mailboxFeature, mailboxFutureImpl, privacyContextA00, null, 4))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }
}
