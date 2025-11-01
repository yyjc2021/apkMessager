package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* renamed from: X.5Nw */
/* loaded from: classes4.dex */
public final class C112295Nw extends AnonymousClass797 {
    public final C1279460y A00;
    public final FbUserSession A01;
    public final MailboxThreadSourceKey A02;

    public C112295Nw(FbUserSession fbUserSession, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = mailboxThreadSourceKey;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = new C1279460y(contextA00, fbUserSession, mailboxThreadSourceKey);
    }

    @Override // p000X.InterfaceC164377m3
    public InterfaceC163977lN Aid(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        AbstractC272018e.A05(69014);
        C112155Ng c112155Ng = new C112155Ng(threadKey);
        FbUserSession fbUserSession = this.A01;
        C130326Bf c130326BfA00 = ((C130316Be) AbstractC29061Hl.A06(fbUserSession, 68567)).A00(threadKey);
        C1279460y c1279460y = this.A00;
        return new C5OJ(fbUserSession, c112155Ng, ((C112095Na) AbstractC29061Hl.A06(c1279460y.A00, 68019)).A00(c1279460y.A01), c130326BfA00);
    }
}
