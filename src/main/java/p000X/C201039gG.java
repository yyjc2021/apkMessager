package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.9gG */
/* loaded from: classes5.dex */
public final class C201039gG {
    public FbUserSession A00;
    public Map A01;

    public final C5O5 A00(Context context, MailboxThreadSourceKey mailboxThreadSourceKey) {
        Map map = this.A01;
        C5O5 c5o5 = (C5O5) map.get(mailboxThreadSourceKey);
        if (c5o5 != null) {
            return c5o5;
        }
        C24750yX.A0C(context.getApplicationContext());
        FbUserSession fbUserSession = this.A00;
        C5O5 c5o52 = new C5O5();
        c5o52.A05 = mailboxThreadSourceKey;
        c5o52.A04 = ((C112095Na) AbstractC29061Hl.A06(fbUserSession, 68019)).A00(mailboxThreadSourceKey);
        c5o52.A03 = new AK5(c5o52, 2);
        c5o52.A00 = AbstractC29061Hl.A02(fbUserSession, 69386);
        c5o52.A01 = new C21356AIm(c5o52);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(mailboxThreadSourceKey, c5o52);
        return c5o52;
    }
}
