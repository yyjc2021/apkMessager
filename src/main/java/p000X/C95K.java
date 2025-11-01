package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.TimeUnit;

/* renamed from: X.95K, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C95K {
    public final /* synthetic */ C181748gx A00;

    public C95K(C181748gx c181748gx) {
        this.A00 = c181748gx;
    }

    public void A00(QuickReplyItem quickReplyItem, ThreadKey threadKey, int i) {
        C24750yX.A0G(quickReplyItem, 1);
        C181748gx c181748gx = this.A00;
        C0M4 c0m4 = c181748gx.A0P.A00;
        if (((C0Js) c0m4.get()).now() - c181748gx.A02 >= 1000) {
            c181748gx.A02 = ((C0Js) c0m4.get()).now();
            C95F c95f = (C95F) C273418w.A0D(c181748gx.A0R);
            String str = c181748gx.A0G;
            long j = c181748gx.A03;
            boolean z = c181748gx.A0L;
            QuickReplyLoggingType quickReplyLoggingType = quickReplyItem.A01;
            if (quickReplyLoggingType == null) {
                quickReplyLoggingType = QuickReplyLoggingType.A04;
            }
            Context context = c181748gx.A0M;
            FbUserSession fbUserSession = c181748gx.A07;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0O();
            }
            c95f.A00(context, fbUserSession, c181748gx.A09, quickReplyLoggingType, quickReplyItem, threadKey, str, i, j, z);
            C8Y2 c8y2 = quickReplyItem.A02;
            if (c8y2 == C8Y2.POLL || c8y2 == C8Y2.PROMPT) {
                return;
            }
            c181748gx.A04 = i;
            c181748gx.A0I = quickReplyItem.A0B;
            c181748gx.A0H = quickReplyItem.A08;
            RunnableC21604ATc runnableC21604ATc = new RunnableC21604ATc(c181748gx, quickReplyItem, threadKey);
            C24750yX.A0B(c8y2);
            if (c8y2 == C8Y2.OPEN_NATIVE) {
                AbstractC93754aD.A0z(c181748gx.A0U).schedule(runnableC21604ATc, 400L, TimeUnit.MILLISECONDS);
            } else {
                C181748gx.A02(c181748gx, new RunnableC21563ARn(c181748gx, runnableC21604ATc), true);
            }
        }
    }
}
