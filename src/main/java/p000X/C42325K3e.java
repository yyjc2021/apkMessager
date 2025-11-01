package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;

/* renamed from: X.K3e, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42325K3e implements InterfaceC36416HRw {
    public final /* synthetic */ C37744Hvw A00;
    public final /* synthetic */ LiveLocationSession A01;
    public final /* synthetic */ boolean A02;

    public C42325K3e(C37744Hvw c37744Hvw, LiveLocationSession liveLocationSession, boolean z) {
        this.A00 = c37744Hvw;
        this.A01 = liveLocationSession;
        this.A02 = z;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        C37744Hvw.A04(this.A00, th);
    }

    @Override // p000X.InterfaceC36416HRw
    public void onSuccess() {
        C37744Hvw c37744Hvw = this.A00;
        AbstractC40987JaH abstractC40987JaH = c37744Hvw.A0D;
        LiveLocationSession liveLocationSession = this.A01;
        if (abstractC40987JaH.A02 || abstractC40987JaH.A01) {
            abstractC40987JaH.A03();
            abstractC40987JaH.A02 = false;
        }
        AbstractC37745Hvx.A07(c37744Hvw, null, "LIVE_LOCATION_STOPPED");
        if (this.A02) {
            ((AbstractC37739Hvr) ((AbstractC37745Hvx) c37744Hvw).A00).A0A(liveLocationSession);
            c37744Hvw.A0E.A02(C0RG.A01);
        }
        C37744Hvw.A01(c37744Hvw);
    }
}
