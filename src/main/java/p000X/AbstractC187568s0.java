package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger;

/* renamed from: X.8s0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC187568s0 {
    public Integer A00 = C0RG.A00;
    public boolean A01;
    public final ThreadPRETltvLogger A02;
    public final InterfaceC22294AjH A03;
    public final String A04;

    public AbstractC187568s0(ThreadPRETltvLogger threadPRETltvLogger, InterfaceC22294AjH interfaceC22294AjH, String str) {
        this.A02 = threadPRETltvLogger;
        this.A04 = str;
        this.A03 = interfaceC22294AjH;
    }

    public void A02(long j) {
        this.A02.onComponentStarted(this, j);
        Integer num = C0RG.A01;
        C24750yX.A0G(num, 0);
        this.A00 = num;
    }

    public void A03(long j) {
        this.A02.onComponentSucceededIgnoringTimestamp(this, j);
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        this.A00 = num;
    }

    public void A04(long j, boolean z) {
        InterfaceC22294AjH interfaceC22294AjH = this.A03;
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s.%s component succeeded with cache attempt for PerfComponentIgnoringTimestamp", AnonymousClass001.A0X(this.A02), this.A04);
        C24750yX.A0C(strLocaleSafe);
        interfaceC22294AjH.report("PerfComponentIgnoringTimestamp", strLocaleSafe);
    }

    public void A05(long j, boolean z, boolean z2) {
        InterfaceC22294AjH interfaceC22294AjH = this.A03;
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s.%s component succeeded with network attempt for PerfComponentIgnoringTimestamp", AnonymousClass001.A0X(this.A02), this.A04);
        C24750yX.A0C(strLocaleSafe);
        interfaceC22294AjH.report("PerfComponentIgnoringTimestamp", strLocaleSafe);
    }
}
