package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class G7m {
    public final C0M4 A00 = AbstractC22354AkF.A0A();

    public final void A00(FbUserSession fbUserSession, MailboxCallback mailboxCallback, long j, boolean z) {
        C24750yX.A0G(fbUserSession, 3);
        C131266Fs c131266Fs = new C131266Fs(AbstractC22359AkK.A0l(fbUserSession));
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c131266Fs.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35634Gwj(c131266Fs, mailboxFutureImplA04, j, z), false);
        mailboxFutureImplA04.Cwv(C18N.A14(this.A00)).D4A(mailboxCallback);
    }
}
