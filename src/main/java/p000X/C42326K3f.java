package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;

/* renamed from: X.K3f */
/* loaded from: classes8.dex */
public final class C42326K3f implements InterfaceC36416HRw {
    public final /* synthetic */ InterfaceC36416HRw A00;
    public final /* synthetic */ C42340K3t A01;
    public final /* synthetic */ LiveLocationSession A02;

    public C42326K3f(InterfaceC36416HRw interfaceC36416HRw, C42340K3t c42340K3t, LiveLocationSession liveLocationSession) {
        this.A01 = c42340K3t;
        this.A02 = liveLocationSession;
        this.A00 = interfaceC36416HRw;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        this.A00.onError(th);
    }

    @Override // p000X.InterfaceC36416HRw
    public void onSuccess() {
        C42340K3t c42340K3t = this.A01;
        InterfaceC44552KyY interfaceC44552KyY = c42340K3t.A01;
        LiveLocationSession liveLocationSession = this.A02;
        String str = liveLocationSession.A05;
        InterfaceC36416HRw interfaceC36416HRw = this.A00;
        interfaceC44552KyY.ANf(interfaceC36416HRw, str);
        InterfaceC44516Kxy interfaceC44516Kxy = c42340K3t.A02;
        if (interfaceC44516Kxy instanceof AbstractC42502KAa) {
            String str2 = liveLocationSession.A07;
            if (str2 == null) {
                interfaceC36416HRw.onError(AnonymousClass001.A0L("Server thread key is null"));
            } else {
                ((AbstractC42502KAa) interfaceC44516Kxy).A03(EnumC32492FMk.ENDED, str, str2, liveLocationSession.A08, null, null, c42340K3t.A05);
            }
        }
    }
}
