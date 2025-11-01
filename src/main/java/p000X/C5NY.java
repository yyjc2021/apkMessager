package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* renamed from: X.5NY */
/* loaded from: classes4.dex */
public final class C5NY extends AnonymousClass797 {
    public final Context A00;
    public final FbUserSession A01;
    public final MailboxThreadSourceKey A02;

    public C5NY(Context context, FbUserSession fbUserSession, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(mailboxThreadSourceKey, 3);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = mailboxThreadSourceKey;
    }

    @Override // p000X.InterfaceC164377m3
    public InterfaceC163977lN Aid(ThreadKey threadKey) {
        InterfaceC163977lN interfaceC163977lNA00;
        InterfaceC163977lN c5of;
        C24750yX.A0G(threadKey, 0);
        FbUserSession fbUserSession = this.A01;
        if (((Boolean) ((C5NZ) AbstractC29061Hl.A06(fbUserSession, 69013)).A01.getValue()).booleanValue()) {
            interfaceC163977lNA00 = C112275Ns.A00;
            c5of = new C5OF(fbUserSession, threadKey);
        } else {
            interfaceC163977lNA00 = ((C112095Na) AbstractC29061Hl.A06(fbUserSession, 68019)).A00(this.A02);
            c5of = C112275Ns.A00;
        }
        return new C5Nu(interfaceC163977lNA00, c5of, C5Nt.A00);
    }
}
