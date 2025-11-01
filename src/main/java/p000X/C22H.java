package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import kotlin.jvm.functions.Function1;

/* renamed from: X.22H */
/* loaded from: classes2.dex */
public final class C22H {
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A02 = C273318u.A00(67220);
    public final C273418w A03 = C273518x.A00(67400);
    public final C273418w A01 = C273318u.A00(67914);

    public final void A00(FbUserSession fbUserSession, boolean z) {
        C22A c22a = (C22A) C1C7.A01(null, null, fbUserSession, 66213);
        Boolean boolValueOf = Boolean.valueOf(z);
        C22B c22b = c22a.A00;
        C22I c22i = new C22I();
        C61792r9 c61792r9 = new C61792r9(c22i, 0);
        C22C c22c = c22b.A04;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c22c.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C56235Ryj(7, c22c, boolValueOf, mailboxFutureImpl))) {
            mailboxFutureImpl.cancel(false);
        }
        mailboxFutureImpl.addResultCallback(new C62232rt((Function1) c61792r9, 0));
        c22i.A04(C22J.A00);
        ((FbSharedPreferences) this.A00.A00.get()).edit().putBoolean(AbstractC462821t.A01((C462721s) this.A02.A00.get(), C1DM.A7D), z).commitImmediately();
    }
}
