package p000X;

import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;

/* loaded from: classes9.dex */
public abstract class L7G {
    public long A00;
    public final int A01;
    public final boolean A02;

    public L7G(int i, boolean z) {
        this.A01 = i;
        this.A02 = z;
    }

    public static long A00(L7G l7g, UserFlowLogger userFlowLogger, int i) {
        C24750yX.A0G(userFlowLogger, 0);
        return userFlowLogger.generateFlowId(l7g.A01, i);
    }

    @NeverInline
    public final void A01(UserFlowLogger userFlowLogger) {
        C24750yX.A0G(userFlowLogger, 0);
        long j = this.A00;
        if (j != 0) {
            userFlowLogger.flowEndSuccess(j);
            this.A00 = 0L;
        }
    }

    public final void A02(UserFlowLogger userFlowLogger, String str) {
        C24750yX.A0G(userFlowLogger, 0);
        if (this.A00 == 0) {
            long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(this.A01);
            this.A00 = jGenerateNewFlowId;
            userFlowLogger.flowStartIfNotOngoing(jGenerateNewFlowId, new UserFlowConfig(AbstractC93754aD.A0u(Locale.ROOT, str), this.A02));
        }
    }

    public final void A03(UserFlowLogger userFlowLogger, String str) {
        C24750yX.A0G(userFlowLogger, 0);
        long j = this.A00;
        if (j != 0) {
            userFlowLogger.flowEndCancel(j, str);
            this.A00 = 0L;
        }
    }

    @NeverInline
    public final void A04(UserFlowLogger userFlowLogger, String str) {
        C24750yX.A0G(userFlowLogger, 0);
        long j = this.A00;
        if (j != 0) {
            userFlowLogger.flowEndFail(j, str, null);
            this.A00 = 0L;
        }
    }

    public final void A05(UserFlowLogger userFlowLogger, String str, int i) {
        userFlowLogger.flowStartIfNotOngoing(A00(this, userFlowLogger, i), new UserFlowConfig(AbstractC93754aD.A0u(Locale.ROOT, str), this.A02));
    }

    public final void A06(UserFlowLogger userFlowLogger, String str, String str2) {
        AbstractC93754aD.A1K(userFlowLogger, str2);
        long j = this.A00;
        if (j != 0) {
            userFlowLogger.flowAnnotate(j, str, str2);
        }
    }

    public final void A07(UserFlowLogger userFlowLogger, String str, String str2) {
        C24750yX.A0I(userFlowLogger, str);
        long j = this.A00;
        if (j != 0) {
            userFlowLogger.flowMarkPoint(j, str, str2);
        }
    }
}
