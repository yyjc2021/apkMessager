package p000X;

import com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger;

/* renamed from: X.6lM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142386lM extends AbstractC187568s0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C142386lM(ThreadPRETltvLogger threadPRETltvLogger, InterfaceC22294AjH interfaceC22294AjH, String str) {
        super(threadPRETltvLogger, interfaceC22294AjH, str);
        C24750yX.A0G(threadPRETltvLogger, 1);
        C24750yX.A0G(interfaceC22294AjH, 3);
    }

    @Override // p000X.AbstractC187568s0
    public void A02(long j) {
        this.A02.onComponentStarted(this, j);
        Integer num = C0RG.A01;
        C24750yX.A0G(num, 0);
        this.A00 = num;
    }

    @Override // p000X.AbstractC187568s0
    public void A03(long j) {
        this.A02.onComponentSucceeded(this, j);
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        this.A00 = num;
    }

    @Override // p000X.AbstractC187568s0
    public void A04(long j, boolean z) {
        this.A02.onComponentSucceededWithCache(this, j, z);
        Integer num = C0RG.A0N;
        C24750yX.A0G(num, 0);
        this.A00 = num;
    }

    @Override // p000X.AbstractC187568s0
    public void A05(long j, boolean z, boolean z2) {
        this.A02.onComponentSucceededWithNetwork(this, j, z, z2);
        Integer num = C0RG.A0Y;
        C24750yX.A0G(num, 0);
        this.A00 = num;
    }
}
