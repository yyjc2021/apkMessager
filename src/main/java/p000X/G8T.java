package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* loaded from: classes7.dex */
public final class G8T {
    public final /* synthetic */ C34271dg A00;

    public G8T(C34271dg c34271dg) {
        this.A00 = c34271dg;
    }

    public void A00(ThreadKey threadKey, ThreadSummary threadSummary, MessageDeepLinkInfo messageDeepLinkInfo, EnumC28021Bz enumC28021Bz) {
        ThreadKey threadKey2 = threadSummary.A0i;
        if (!threadKey2.A15()) {
            C141006ie c141006ieA0c = ECG.A0c(threadKey);
            c141006ieA0c.A09 = NavigationTrigger.A03("message_search");
            c141006ieA0c.A02(enumC28021Bz);
            c141006ieA0c.A0A = messageDeepLinkInfo;
            Long l = threadSummary.A1V;
            if (l != null) {
                c141006ieA0c.A03 = l.longValue();
            }
            C34271dg.A05(this.A00, new ThreadViewParams(c141006ieA0c));
            return;
        }
        C34271dg c34271dg = this.A00;
        String str = messageDeepLinkInfo.A04;
        if (str == null) {
            str = "";
        }
        Context contextRequireContext = c34271dg.requireContext();
        String str2 = messageDeepLinkInfo.A05;
        GC0.A00(contextRequireContext, c34271dg.A02, null, threadKey2, messageDeepLinkInfo.A01(), Long.valueOf(messageDeepLinkInfo.A00), null, str2, str, "message_search").A02();
    }
}
