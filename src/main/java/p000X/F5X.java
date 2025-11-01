package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.NewMessageResult;
import com.google.common.base.Objects;

/* loaded from: classes7.dex */
public final class F5X extends AbstractC35722Gzq {
    public C35261ff A00;
    public FbUserSession A01;
    public C33015Fht A02;
    public C36611i3 A03;
    public GQd A04;
    public C101054ni A05;
    public C34682Gda A06;
    public GQV A07;
    public String A08;

    public static boolean A00(ThreadKey threadKey, F5X f5x) {
        ThreadCriteria threadCriteriaA00 = ThreadCriteria.A02.A00(threadKey);
        if (f5x.A04.A04(threadCriteriaA00) == null) {
            C101054ni c101054ni = f5x.A05;
            if (threadCriteriaA00.A00() == null) {
                throw AnonymousClass001.A0L("No threadkey specified.");
            }
            FetchThreadResult fetchThreadResultA0G = c101054ni.A0G(threadCriteriaA00.A00(), 1);
            if (!fetchThreadResultA0G.A02.A08) {
                return false;
            }
            EnumC28011By enumC28011By = EnumC28011By.A0M;
            ThreadSummary threadSummary = fetchThreadResultA0G.A05;
            if (!Objects.equal(enumC28011By, threadSummary != null ? threadSummary.A0c : null)) {
                return false;
            }
        }
        return true;
    }

    public static boolean A01(F5X f5x, C32394FEw c32394FEw) {
        H3E h3e = (H3E) C32394FEw.A00(c32394FEw, 18);
        Boolean bool = h3e.isLazy;
        if (bool != null && !Boolean.FALSE.equals(bool)) {
            String str = h3e.messageId;
            if (str == null) {
                C35827H3r c35827H3r = h3e.threadKey;
                if (c35827H3r == null) {
                    return false;
                }
                boolean zA00 = A00(f5x.A07.A01(c35827H3r), f5x);
                C35261ff c35261ff = f5x.A00;
                if (zA00) {
                    c35261ff.A01("lazy_dff_fetching_thread");
                    return true;
                }
                c35261ff.A01("lazy_dff_not_fetching_thread");
                return false;
            }
            if (f5x.A05.A08(str) == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        Message messageA03;
        ThreadKey threadKey;
        H3E h3e = (H3E) C32394FEw.A00((C32394FEw) c34199GCc.A02, 18);
        if (Boolean.TRUE.equals(h3e.isLazy)) {
            return;
        }
        ThreadKey threadKeyA01 = this.A07.A01(h3e.threadKey);
        String str = h3e.messageId;
        if (str != null) {
            messageA03 = this.A03.A03(threadKeyA01, str);
            if (messageA03 == null) {
                messageA03 = this.A05.A08(h3e.messageId);
            }
        } else {
            messageA03 = null;
        }
        C33015Fht.A00("DFF", h3e.messageId);
        C02M.A05("DFFHandler.HandleZpFromCache", -688740601);
        try {
            C34682Gda c34682Gda = this.A06;
            if (messageA03 != null && (threadKey = messageA03.A0V) != null) {
                NewMessageNotification newMessageNotificationA01 = c34682Gda.A0J.A01(new NewMessageResult(EnumC94414bQ.A06, messageA03, null, c34682Gda.A0D.A02.BJ9(threadKey), 0L));
                if (newMessageNotificationA01 != null) {
                    C34682Gda.A01(newMessageNotificationA01, c34682Gda);
                    c34682Gda.A0I.A03(threadKey, newMessageNotificationA01);
                }
            }
            C02M.A00(427943829);
        } catch (Throwable th) {
            C02M.A00(722226141);
            throw th;
        }
    }
}
