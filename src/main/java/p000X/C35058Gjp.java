package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gjp */
/* loaded from: classes7.dex */
public final class C35058Gjp implements InterfaceC36341HOq {
    public final /* synthetic */ ThreadSummary A00;
    public final /* synthetic */ C6UM A01;

    public C35058Gjp(ThreadSummary threadSummary, C6UM c6um) {
        this.A01 = c6um;
        this.A00 = threadSummary;
    }

    @Override // p000X.InterfaceC36341HOq
    public void C4G() {
        this.A01.A05.Csp(2132027585);
    }

    @Override // p000X.InterfaceC36341HOq
    public void onSuccess() {
        C6UM c6um = this.A01;
        ((C1OF) C273418w.A0D(c6um.A04)).A09(c6um.A02, this.A00.A0i, "NicknameHandlerImpl");
    }
}
