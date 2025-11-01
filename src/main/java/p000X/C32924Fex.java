package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Fex */
/* loaded from: classes7.dex */
public final class C32924Fex {
    public FbUserSession A00;
    public InterfaceC76223ei A01;
    public MailboxCallback A02;
    public C2TU A03;
    public C23K A04;

    @NeverInline
    public void A00() {
        C2TU c2tu = this.A03;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c2tu.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new EEI(1, 13, c2tu, mailboxFutureImplA04), false);
        mailboxFutureImplA04.addResultCallback(this.A02);
    }
}
