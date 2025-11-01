package p000X;

import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes6.dex */
public final class DWM implements InterfaceC22035AeX {
    public final /* synthetic */ C5OD A00;
    public final /* synthetic */ ProactiveWarningInfo A01;
    public final /* synthetic */ ThreadSummary A02;

    public DWM(C5OD c5od, ProactiveWarningInfo proactiveWarningInfo, ThreadSummary threadSummary) {
        this.A00 = c5od;
        this.A02 = threadSummary;
        this.A01 = proactiveWarningInfo;
    }

    @Override // p000X.InterfaceC22035AeX
    public final void Br7(long j) {
        C5OD c5od = this.A00;
        AnonymousClass289 anonymousClass289 = C5OD.A0I;
        ((CZC) C273418w.A0D(c5od.A03)).A01(c5od.A00, this.A01, this.A02, c5od.A0C, null);
    }
}
