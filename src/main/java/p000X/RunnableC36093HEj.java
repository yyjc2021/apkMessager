package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.FailedToSendMessageNotification;
import com.google.common.collect.ImmutableList;

/* renamed from: X.HEj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36093HEj implements Runnable {
    public static final String __redex_internal_original_name = "SendFailureNotifier$2";
    public final /* synthetic */ Message A00;
    public final /* synthetic */ GKY A01;
    public final /* synthetic */ C28051Cd A02;
    public final /* synthetic */ Integer A03;

    public RunnableC36093HEj(Message message, GKY gky, C28051Cd c28051Cd, Integer num) {
        this.A01 = gky;
        this.A00 = message;
        this.A03 = num;
        this.A02 = c28051Cd;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        C45E c45e;
        ThreadKey threadKey;
        C4IE c4ie;
        C45E c45e2;
        FailedToSendMessageNotification failedToSendMessageNotification;
        ThreadSummary threadSummaryA05;
        GKY gky = this.A01;
        Message message = this.A00;
        Integer num = this.A03;
        C28051Cd c28051Cd = this.A02;
        synchronized (gky) {
            String str = message.A1q;
            if (gky.A0F.contains(str) && str != null) {
                MessagesCollection messagesCollectionA04 = gky.A0A.A04(message.A0V);
                Message messageA09 = (Message) AbstractC53412Zr.A04(new C35920H7k(gky, str), messagesCollectionA04 == null ? ImmutableList.m410of() : messagesCollectionA04.A01);
                if (messageA09 != null || (messageA09 = gky.A0B.A09(str)) != null) {
                    Integer num2 = C0RG.A00;
                    if (num == num2) {
                        ThreadKey threadKey2 = messageA09.A0V;
                        if (messageA09.A04() == C2A9.A0A && (threadSummaryA05 = gky.A0A.A05(threadKey2)) != null) {
                            c45e2 = gky.A0D;
                            failedToSendMessageNotification = new FailedToSendMessageNotification(threadSummaryA05.A0i, C4IE.A06);
                            c45e2.Blq(failedToSendMessageNotification);
                            z = true;
                        }
                        z = false;
                    } else {
                        int iIntValue = num.intValue();
                        z = true;
                        if (iIntValue == 1) {
                            c45e = gky.A0D;
                            threadKey = messageA09.A0V;
                            c4ie = C4IE.A02;
                        } else if (iIntValue == 2) {
                            c45e = gky.A0D;
                            threadKey = messageA09.A0V;
                            c4ie = C4IE.A05;
                        } else if (iIntValue != 3) {
                            if (iIntValue == 4) {
                                C05E c05e = gky.A05;
                                Integer num3 = C0RG.A01;
                                if ((c05e.A07(num3) > 0 || c05e.A07(num2) > 0) && (c05e.A09(num3, 10240L) || c05e.A09(num2, 10240L))) {
                                    c45e2 = gky.A0D;
                                    failedToSendMessageNotification = new FailedToSendMessageNotification(messageA09.A0V, C4IE.A04);
                                    c45e2.Blq(failedToSendMessageNotification);
                                    z = true;
                                }
                            }
                            z = false;
                        } else {
                            c45e = gky.A0D;
                            threadKey = messageA09.A0V;
                            c4ie = C4IE.A03;
                        }
                        c45e.Blq(new FailedToSendMessageNotification(threadKey, c4ie));
                    }
                    if (c28051Cd != null && z) {
                        C48c c48cA0V = C18P.A0V(gky.A07);
                        c48cA0V.CkB(c28051Cd, System.currentTimeMillis());
                        c48cA0V.commit();
                    }
                }
                gky.A0F.remove(str);
            }
        }
    }
}
