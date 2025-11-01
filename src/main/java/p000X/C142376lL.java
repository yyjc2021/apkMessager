package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6lL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142376lL extends AbstractC187568s0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C142376lL(ThreadPRETltvLogger threadPRETltvLogger, InterfaceC22294AjH interfaceC22294AjH, String str) {
        super(threadPRETltvLogger, interfaceC22294AjH, str);
        C24750yX.A0G(threadPRETltvLogger, 1);
        C24750yX.A0G(interfaceC22294AjH, 3);
    }

    @NeverInline
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return AnonymousClass000.A00(175);
            case 1:
                return "STARTED";
            case 2:
                return "FINISHED";
            case 3:
                return "CACHE_COMPLETE";
            default:
                return "NETWORK_COMPLETE";
        }
    }

    private final boolean A01(Integer num, Integer num2) {
        if (!(num == C0RG.A0C)) {
            ThreadPRETltvLogger threadPRETltvLogger = this.A02;
            if (threadPRETltvLogger.isLoggingInProgress && num != num2) {
                Integer num3 = this.A00;
                if (num3 == num) {
                    C24750yX.A0G(num2, 0);
                    this.A00 = num2;
                    return true;
                }
                InterfaceC22294AjH interfaceC22294AjH = this.A03;
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s.%s tries to move from state %s to %s while the current state is %s", AnonymousClass001.A0X(threadPRETltvLogger), this.A04, A00(num), A00(num2), A00(num3));
                C24750yX.A0C(strLocaleSafe);
                interfaceC22294AjH.report("PerfComponentWithValidation", strLocaleSafe);
            }
        }
        return false;
    }

    @Override // p000X.AbstractC187568s0
    public void A02(long j) {
        if (A01(C0RG.A00, C0RG.A01)) {
            this.A02.onComponentStarted(this, j);
        }
    }

    @Override // p000X.AbstractC187568s0
    public void A03(long j) {
        if (A01(C0RG.A01, C0RG.A0C)) {
            this.A02.onComponentSucceeded(this, j);
        }
    }

    @Override // p000X.AbstractC187568s0
    public void A04(long j, boolean z) {
        if (A01(C0RG.A01, C0RG.A0N)) {
            this.A02.onComponentSucceededWithCache(this, j, z);
        }
    }

    @Override // p000X.AbstractC187568s0
    public void A05(long j, boolean z, boolean z2) {
        Integer num = this.A00;
        if (num != C0RG.A01 && num != C0RG.A0N) {
            InterfaceC22294AjH interfaceC22294AjH = this.A03;
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s.%s component succeeded with network attempt while the current state is %s", AnonymousClass001.A0X(this.A02), this.A04, A00(num));
            C24750yX.A0C(strLocaleSafe);
            interfaceC22294AjH.report("PerfComponentWithValidation", strLocaleSafe);
            return;
        }
        if (!A01(num, C0RG.A0Y) || this.A02.onComponentSucceededWithNetwork(this, j, z, z2)) {
            return;
        }
        C24750yX.A0G(num, 0);
        this.A00 = num;
    }
}
