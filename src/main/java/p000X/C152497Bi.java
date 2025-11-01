package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7Bi */
/* loaded from: classes4.dex */
public final class C152497Bi {
    public long A00;
    public long A01;
    public final UserFlowLogger A02;

    @NeverInline
    public C152497Bi(UserFlowLogger userFlowLogger) {
        C24750yX.A0G(userFlowLogger, 1);
        this.A02 = userFlowLogger;
    }

    public final void A00(ThreadKey threadKey, Integer num) {
        String strA0U;
        C2M9 c2m9;
        int i;
        C24750yX.A0G(num, 1);
        if (this.A00 == 0) {
            String strA04 = C24750yX.A04("COMPOSER_FRAGMENT");
            if (threadKey != null) {
                strA0U = ThreadKey.A0U(threadKey);
                if (strA0U == null) {
                    C24750yX.A0F(strA0U);
                }
            } else {
                strA0U = "unknown_thread_type";
            }
            UserFlowLogger userFlowLogger = this.A02;
            long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(60497832);
            C18O.A1I(userFlowLogger, strA04, jGenerateNewFlowId, false);
            userFlowLogger.flowAnnotateWithCrucialData(jGenerateNewFlowId, "thread_type", strA0U);
            userFlowLogger.flowAnnotateWithCrucialData(jGenerateNewFlowId, "message_type", "text");
            this.A00 = jGenerateNewFlowId;
            if (threadKey == null || (c2m9 = threadKey.A06) == null) {
                return;
            }
            int iOrdinal = c2m9.ordinal();
            if (iOrdinal == 3 || iOrdinal == 9) {
                i = 60496000;
            } else if (iOrdinal != 13 && iOrdinal != 12) {
                return;
            } else {
                i = 60491570;
            }
            long jGenerateNewFlowId2 = userFlowLogger.generateNewFlowId(i);
            C18O.A1I(userFlowLogger, strA04, jGenerateNewFlowId2, false);
            userFlowLogger.flowAnnotateWithCrucialData(jGenerateNewFlowId2, "thread_type", strA0U);
            userFlowLogger.flowAnnotateWithCrucialData(jGenerateNewFlowId2, "message_type", "text");
            this.A01 = jGenerateNewFlowId2;
        }
    }
}
