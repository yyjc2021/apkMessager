package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.CGw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25854CGw extends AnonymousClass798 {
    public Context A00;
    public FbUserSession A01;
    public MailboxThreadSourceKey A02;

    @Override // p000X.AnonymousClass798
    public InterfaceC163977lN A01() {
        AbstractC272018e.A05(147890);
        Context context = this.A00;
        FbUserSession fbUserSession = this.A01;
        MailboxThreadSourceKey mailboxThreadSourceKey = this.A02;
        C18Q.A0W(context, fbUserSession, mailboxThreadSourceKey);
        CH0 ch0 = new CH0();
        ch0.A00 = context;
        ch0.A01 = fbUserSession;
        ch0.A05 = mailboxThreadSourceKey;
        ThreadKey threadKey = mailboxThreadSourceKey.A00;
        ch0.A02 = threadKey;
        C6BA c6ba = C6BA.A00;
        C24750yX.A0D(c6ba);
        CxA cxA = new CxA(context, fbUserSession, c6ba, mailboxThreadSourceKey);
        ch0.A04 = cxA;
        ch0.A03 = new C28455Db3(context, cxA, threadKey.A0w(), threadKey.A03);
        ch0.A06 = new AtomicBoolean(false);
        ch0.A07 = new AtomicBoolean(false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ch0;
    }
}
