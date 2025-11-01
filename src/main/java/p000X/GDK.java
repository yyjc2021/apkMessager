package p000X;

import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* loaded from: classes7.dex */
public final class GDK {
    public long A00;
    public final C273418w A01 = AbstractC22354AkF.A0B();

    public final void A00(long j, boolean z) {
        long j2 = this.A00;
        C0M4 c0m4 = this.A01.A00;
        UserFlowLogger userFlowLogger = (UserFlowLogger) c0m4.get();
        if (j == j2) {
            userFlowLogger.flowAnnotate(j, AbstractC33134FkX.A00(C0RG.A0N), z);
            AbstractC22355AkG.A0b(c0m4).flowEndSuccess(j);
        } else {
            userFlowLogger.flowMarkPoint(j, AbstractC33134FkX.A00(C0RG.A0C));
            AbstractC22355AkG.A0b(c0m4).flowEndCancel(j, CancelReason.USER_CANCELLED);
        }
    }

    public final void A01(Integer num, long j) {
        boolean zA1Y = AbstractC22357AkI.A1Y(num);
        A02(num, j, true);
        A00(j, zA1Y);
    }

    public final void A02(Integer num, long j, boolean z) {
        C24750yX.A0G(num, 1);
        AbstractC93744aC.A0O(this.A01).flowAnnotate(j, AbstractC33134FkX.A00(num), z);
    }
}
