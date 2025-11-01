package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Fdj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32871Fdj {
    public FbUserSession A00;
    public C32244F7v A01;

    public final void A00(Function1 function1, int i, boolean z) {
        C32244F7v c32244F7v = this.A01;
        Boolean boolValueOf = Boolean.valueOf(z);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c32244F7v.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new EG9(i, 4, c32244F7v, mailboxFutureImplA04, boolValueOf), false);
        mailboxFutureImplA04.addResultCallback(new ECr(function1, 100));
    }
}
