package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.BitSet;

/* renamed from: X.6qF */
/* loaded from: classes4.dex */
public abstract class AbstractC145226qF {
    public static final C120475m3 A00(Context context, FbUserSession fbUserSession, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C24750yX.A0G(mailboxThreadSourceKey, 2);
        C120475m3 c120475m3 = new C120475m3();
        ((C4N1) c120475m3).A00 = context.getApplicationContext();
        BitSet bitSet = new BitSet(2);
        bitSet.clear();
        c120475m3.A01 = mailboxThreadSourceKey;
        bitSet.set(0);
        c120475m3.A00 = C1CL.A02(fbUserSession);
        bitSet.set(1);
        AbstractC120205lZ.A00(bitSet, new String[]{"dataKey", "viewerContext"}, 2);
        return c120475m3;
    }
}
