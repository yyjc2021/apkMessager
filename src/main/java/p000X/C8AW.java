package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.TvJumpToMessageCancel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.8AW */
/* loaded from: classes5.dex */
public final class C8AW {
    public final AtomicBoolean A01 = new AtomicBoolean(false);
    public final C273418w A00 = C273518x.A00(66086);
    public final C144996pk A02 = (C144996pk) C272118f.A01(67808);

    public static final void A00(FbUserSession fbUserSession, C1279761b c1279761b, MailboxThreadSourceKey mailboxThreadSourceKey, String str, List list) {
        ThreadKey threadKey = mailboxThreadSourceKey.A00;
        c1279761b.A01(threadKey, new C6CW(C0RG.A00, str, C18O.A0g(threadKey), false));
        ((C1279861c) AbstractC29061Hl.A06(fbUserSession, 68554)).Aid(threadKey).A01.A00(new C6CZ(str, list));
        ((C112095Na) AbstractC29061Hl.A06(fbUserSession, 68019)).A00(mailboxThreadSourceKey).DHY(str);
    }

    public final void A01(FbUserSession fbUserSession, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C24750yX.A0G(mailboxThreadSourceKey, 0);
        ThreadKey threadKey = mailboxThreadSourceKey.A00;
        this.A01.set(true);
        C144996pk.A00(new TvJumpToMessageCancel(0));
        C1279761b c1279761b = (C1279761b) C1C7.A02(null, fbUserSession, 68552);
        C24750yX.A0G(threadKey, 0);
        c1279761b.A01(threadKey, C6CW.A05);
        ((C1279861c) C1C7.A02(null, fbUserSession, 68554)).Aid(threadKey).A01.A00(C6CZ.A02);
        ((C112095Na) C1C7.A02(null, fbUserSession, 68019)).A00(mailboxThreadSourceKey).AFN(false);
    }
}
