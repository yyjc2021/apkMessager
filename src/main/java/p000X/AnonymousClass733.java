package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.BitSet;

/* renamed from: X.733 */
/* loaded from: classes4.dex */
public abstract class AnonymousClass733 {
    public static final AnonymousClass734 A00(Context context, FbUserSession fbUserSession, HeterogeneousMap heterogeneousMap, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C24750yX.A0G(mailboxThreadSourceKey, 2);
        AnonymousClass734 anonymousClass734 = new AnonymousClass734();
        ((C4N1) anonymousClass734).A00 = context.getApplicationContext();
        BitSet bitSet = new BitSet(3);
        bitSet.clear();
        anonymousClass734.A02 = mailboxThreadSourceKey;
        bitSet.set(0);
        anonymousClass734.A01 = heterogeneousMap;
        bitSet.set(1);
        anonymousClass734.A00 = C1CL.A02(fbUserSession);
        bitSet.set(2);
        AbstractC120205lZ.A00(bitSet, new String[]{"dataKey", "threadInitParams", "viewerContext"}, 3);
        return anonymousClass734;
    }
}
