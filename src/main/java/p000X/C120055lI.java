package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5lI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120055lI implements InterfaceC30531Og {
    public boolean A00;
    public final C119675ka A01;
    public final C120065lK A02 = (C120065lK) AbstractC272018e.A05(69108);
    public final Context A03;
    public final FbUserSession A04;

    @NeverInline
    public C120055lI(FbUserSession fbUserSession, Context context) {
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A01 = (C119675ka) C1C7.A02(null, fbUserSession, 82000);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
            throw C18P.A0c(str);
        }
        if (this.A00) {
            return;
        }
        this.A00 = true;
        C119675ka c119675ka = this.A01;
        C22406Al6 c22406Al6 = new C22406Al6(this, 9);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c119675ka.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(c22406Al6);
        if (interfaceExecutorC879147rARm.CtE(new C30190ECh(c119675ka, mailboxFutureImpl, 2))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }
}
