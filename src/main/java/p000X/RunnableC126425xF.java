package p000X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.5xF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC126425xF implements Runnable {
    public static final String __redex_internal_original_name = "MessagingNotificationUtil$PrefetchMergeableRunnable";
    public List A00 = AnonymousClass001.A0t();
    public FbUserSession A01;
    public final /* synthetic */ C876846i A02;

    public RunnableC126425xF(FbUserSession fbUserSession, C876846i c876846i) {
        this.A02 = c876846i;
        this.A01 = fbUserSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        List<NewMessageNotification> list;
        synchronized (this) {
            list = this.A00;
            this.A00 = null;
        }
        if (list != null) {
            for (NewMessageNotification newMessageNotification : list) {
                C876846i c876846i = this.A02;
                FbUserSession fbUserSession = this.A01;
                Message message = newMessageNotification.A0I;
                ThreadSummary threadSummaryA06 = c876846i.A06(fbUserSession, message.A0V);
                if (threadSummaryA06 == null) {
                    C876846i.A01(c876846i.A05(fbUserSession, message), null, c876846i, true);
                } else {
                    InterfaceC78183kB interfaceC78183kBA0P = ((C36571hz) C1C7.A04(((C19p) c876846i.A06.get()).A02(), 16670)).A0P(threadSummaryA06);
                    if (interfaceC78183kBA0P.B2h() == 1) {
                        C876846i.A00(C2CD.A00((Uri) interfaceC78183kBA0P.BMH(0, 0).get(0)), null, c876846i, null, 0, 0, true);
                    } else if (interfaceC78183kBA0P.B2h() != 0) {
                        ImmutableList immutableListBMH = interfaceC78183kBA0P.BMH(0, 0);
                        for (int i = 0; i < immutableListBMH.size(); i++) {
                            C876846i.A00(C2CD.A00((Uri) immutableListBMH.get(i)), null, c876846i, null, 0, 0, true);
                        }
                    }
                }
            }
            list.clear();
        }
    }
}
