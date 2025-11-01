package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.9wM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9wM {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C181488gO A01;

    public C9wM(FbUserSession fbUserSession, C181488gO c181488gO) {
        this.A00 = fbUserSession;
        this.A01 = c181488gO;
    }

    public void A00() {
        ThreadKey threadKey;
        C1927296w c1927296w = (C1927296w) AbstractC29061Hl.A06(this.A00, 67526);
        C181488gO c181488gO = this.A01;
        if (c1927296w.A00 != c181488gO.Auf()) {
            Context context = c1927296w.A01;
            C24750yX.A0B(context);
            C0M4 c0m4 = c1927296w.A03.A00;
            int iAtr = C18N.A0R(c0m4).Atr(C1927296w.A00(context, c1927296w), 0) + 1;
            c1927296w.A00 = c181488gO.Auf();
            ThreadSummary threadSummary = c181488gO.A05;
            if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                A0O.A00((A0O) C272118f.A01(69537)).A02(new CommunityMessagingLoggerModel(null, null, null, null, String.valueOf(threadKey.A04), null, "question", c1927296w.A05, "contextual_upsell_mustache", "thread_view", null, null));
            }
            C48c c48cA0U = C18P.A0U(c0m4);
            c48cA0U.Ck8(C1927296w.A00(context, c1927296w), iAtr);
            c48cA0U.commit();
        }
    }
}
