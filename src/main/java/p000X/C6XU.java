package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.6XU */
/* loaded from: classes4.dex */
public final class C6XU {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final InterfaceC162647j4 A03;

    public C6XU(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(16436);
        this.A02 = C273518x.A00(68133);
        this.A03 = new C8s9(this, 2);
    }

    public static final SettableFuture A00(C6XU c6xu, String str) {
        SettableFuture settableFutureA0f = C18N.A0f();
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(c6xu.A00, 65707);
        C64252vc c64252vc = new C64252vc(settableFutureA0f, 2);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c64252vc);
        if (!interfaceExecutorC879147rARm.CtE(new C49638Nry(mailboxFeature, mailboxFutureImplA06, str, 2))) {
            mailboxFutureImplA06.cancel(false);
        }
        return settableFutureA0f;
    }

    public static final void A01(ThreadKey threadKey, C6XU c6xu, String str) {
        String strValueOf = threadKey != null ? String.valueOf(threadKey.A0w()) : null;
        c6xu.A02.A00.get();
        if (C51682Qq.A00(strValueOf)) {
            C273418w.A0E(c6xu.A01).execute(new RunnableC50118ODe(c6xu, str, strValueOf));
        }
    }

    public final void A02(ThreadKey threadKey, String str) {
        String strValueOf = threadKey != null ? String.valueOf(threadKey.A0w()) : null;
        if (str != null) {
            this.A02.A00.get();
            if (C51682Qq.A00(strValueOf)) {
                C273418w.A0E(this.A01).execute(new RunnableC50117ODd(this, str, strValueOf));
            }
        }
    }

    public final void A03(ThreadKey threadKey, String str, String str2) {
        String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
        if (str != null) {
            C273418w.A0G(this.A02);
            if (C51682Qq.A00(strA0g)) {
                C273418w.A0E(this.A01).execute(new RunnableC50151OEl(this, str, strA0g, str2));
            }
        }
    }
}
