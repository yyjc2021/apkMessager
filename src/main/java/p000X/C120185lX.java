package p000X;

import android.content.Context;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.BitSet;

/* renamed from: X.5lX */
/* loaded from: classes4.dex */
public final class C120185lX {
    public static final C120185lX A00 = new C120185lX();

    public static final C120195lY A00(Context context, ViewerContext viewerContext, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(mailboxThreadSourceKey, 2);
        C120195lY c120195lY = new C120195lY();
        ((C4N1) c120195lY).A00 = context.getApplicationContext();
        BitSet bitSet = new BitSet(2);
        bitSet.clear();
        c120195lY.A00 = viewerContext;
        bitSet.set(1);
        c120195lY.A01 = mailboxThreadSourceKey;
        bitSet.set(0);
        AbstractC120205lZ.A00(bitSet, new String[]{"dataKey", "viewerContext"}, 2);
        return c120195lY;
    }

    public final C120195lY A01(Context context, ViewerContext viewerContext, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(viewerContext, 2);
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        return A00(context, viewerContext, new MailboxThreadSourceKey(threadKey, C5NS.A01(threadKey)));
    }
}
