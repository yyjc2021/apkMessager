package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.VerifyOpenMessageExistsEnd;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Ja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70063Ja {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C8AW A01;
    public final /* synthetic */ C1279761b A02;
    public final /* synthetic */ MailboxThreadSourceKey A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ List A05;

    @NeverInline
    public C70063Ja(FbUserSession fbUserSession, C8AW c8aw, C1279761b c1279761b, MailboxThreadSourceKey mailboxThreadSourceKey, String str, List list) {
        this.A01 = c8aw;
        this.A04 = str;
        this.A03 = mailboxThreadSourceKey;
        this.A00 = fbUserSession;
        this.A05 = list;
        this.A02 = c1279761b;
    }

    public final void A00(boolean z) {
        if (!z || this.A01.A01.get()) {
            C8AW c8aw = this.A01;
            VerifyOpenMessageExistsEnd verifyOpenMessageExistsEnd = new VerifyOpenMessageExistsEnd(this.A04.hashCode());
            verifyOpenMessageExistsEnd.A00 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C144996pk.A00(verifyOpenMessageExistsEnd);
            c8aw.A01(this.A00, this.A03);
            return;
        }
        String str = this.A04;
        VerifyOpenMessageExistsEnd verifyOpenMessageExistsEnd2 = new VerifyOpenMessageExistsEnd(str.hashCode());
        verifyOpenMessageExistsEnd2.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C144996pk.A00(verifyOpenMessageExistsEnd2);
        MailboxThreadSourceKey mailboxThreadSourceKey = this.A03;
        C8AW.A00(this.A00, this.A02, mailboxThreadSourceKey, str, this.A05);
    }
}
