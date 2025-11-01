package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Ar8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22757Ar8 implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;
    public final Context A02;

    @NeverInline
    public C22757Ar8(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A02 = context;
        this.A00 = fbUserSession;
        this.A01 = AbstractC22354AkF.A0J();
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!AbstractC22353AkE.A1b(str)) {
            throw C18P.A0c(str);
        }
        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
        C24750yX.A0G(onThreadOpened, 0);
        ThreadKey threadKey = onThreadOpened.A01;
        if (threadKey.A17()) {
            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(this.A00, 65699);
            long jA0x = threadKey.A0x();
            PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(this.A01).A00("951388345621219");
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            if (interfaceExecutorC879147rA0P.CtE(new C35646Gwv(6, jA0x, privacyContextA00, mailboxFeature, mailboxFutureImplA04))) {
                return;
            }
            mailboxFutureImplA04.cancel(false);
        }
    }
}
