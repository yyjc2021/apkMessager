package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* loaded from: classes7.dex */
public final class GS1 {
    public final C273418w A00 = AbstractC22354AkF.A0B();

    public static final void A00(GS1 gs1, String str, int i) {
        C0M4 c0m4 = gs1.A00.A00;
        AbstractC22355AkG.A0b(c0m4).flowEndCancel(AbstractC22355AkG.A0b(c0m4).generateFlowId(i, str.hashCode()), CancelReason.USER_CANCELLED);
    }

    public static final void A01(GS1 gs1, String str, int i) {
        C0M4 c0m4 = gs1.A00.A00;
        AbstractC22355AkG.A0b(c0m4).flowEndFail(AbstractC22355AkG.A0b(c0m4).generateFlowId(i, str.hashCode()), "send_message_failed", null);
    }

    public static final void A02(GS1 gs1, String str, int i) {
        C0M4 c0m4 = gs1.A00.A00;
        AbstractC22355AkG.A0b(c0m4).flowEndSuccess(AbstractC22355AkG.A0b(c0m4).generateFlowId(i, str.hashCode()));
    }

    private final void A03(String str, String str2, int i, String str3, String str4) {
        C0M4 c0m4 = this.A00.A00;
        long jGenerateFlowId = AbstractC22355AkG.A0b(c0m4).generateFlowId(i, str.hashCode());
        if (AbstractC22355AkG.A0b(c0m4).flowStartIfNotOngoing(jGenerateFlowId, new UserFlowConfig(str2, true))) {
            AbstractC22355AkG.A0b(c0m4).flowAnnotateWithCrucialData(jGenerateFlowId, "thread_type", str3);
            UserFlowLogger userFlowLoggerA0b = AbstractC22355AkG.A0b(c0m4);
            if (str4 == null) {
                str4 = "unknown_send_trigger";
            }
            userFlowLoggerA0b.flowAnnotateWithCrucialData(jGenerateFlowId, AbstractC93724aA.A00(1335), str4);
        }
    }

    public final void A04(ThreadKey threadKey, Integer num, String str, String str2) {
        C2M9 c2m9;
        int i;
        C24750yX.A0G(num, 2);
        if (str == null) {
            C18960nH.A0E("MessageSendEnqueueUserFlowLogger", "attempted to start a message send enqueue user flow without an offlineThreadingId");
            return;
        }
        String strA04 = C24750yX.A04(num.intValue() != 0 ? "SEND_MESSAGE_MANAGER" : "THREAD_VIEW_MESSAGE_FRAGMENT");
        String strA0U = threadKey != null ? ThreadKey.A0U(threadKey) : AbstractC93724aA.A00(211);
        C24750yX.A0F(strA0U);
        A03(str, strA04, 60502903, strA0U, str2);
        if (threadKey == null || (c2m9 = threadKey.A06) == null) {
            return;
        }
        int iOrdinal = c2m9.ordinal();
        if (iOrdinal == 3 || iOrdinal == 9) {
            i = 60493677;
        } else if (iOrdinal != 13 && iOrdinal != 12) {
            return;
        } else {
            i = 60492597;
        }
        A03(str, strA04, Integer.valueOf(i).intValue(), strA0U, str2);
    }
}
