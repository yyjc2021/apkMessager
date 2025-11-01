package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.concurrent.Executor;

/* renamed from: X.2Aq, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Aq {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C0K4 A05;
    public final AbstractC63362tn A06;
    public final MailboxCallback A07;

    public C2Aq(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A03 = C273518x.A00(68574);
        this.A02 = C273518x.A00(16436);
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 16585);
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 65709);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 68548);
        this.A05 = AnonymousClass016.A01(new C61812rB(this, 42));
        this.A06 = new C48252Ar(this);
        this.A07 = new C62232rt(this, 18);
    }

    public static final void A00(C2Aq c2Aq) {
        MailboxFeature mailboxFeature = (MailboxFeature) c2Aq.A01.A00.get();
        Object value = c2Aq.A05.getValue();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C187178rK(5, mailboxFutureImpl, value, mailboxFeature))) {
            mailboxFutureImpl.cancel(false);
        }
        mailboxFutureImpl.addResultCallback((Executor) c2Aq.A02.A00.get(), c2Aq.A07);
    }

    public final void A01() {
        AbstractC45281yp.A01(this.A06, (C4GJ) this.A00.A00.get());
    }

    public final void A02() {
        A01();
        AbstractC45281yp.A00(this.A06, (C4GJ) this.A00.A00.get());
        A00(this);
    }
}
