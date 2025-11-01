package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.K3t, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42340K3t implements InterfaceC44078Kqj {
    public InterfaceC44515Kxx A00;
    public InterfaceC44552KyY A01;
    public InterfaceC44516Kxy A02;
    public LiveLocationSession A03;
    public String A04;
    public String A05 = null;

    public C42340K3t(InterfaceC44515Kxx interfaceC44515Kxx, InterfaceC44552KyY interfaceC44552KyY, InterfaceC44516Kxy interfaceC44516Kxy, LiveLocationSession liveLocationSession) {
        this.A00 = interfaceC44515Kxx;
        this.A01 = interfaceC44552KyY;
        this.A02 = interfaceC44516Kxy;
        this.A04 = liveLocationSession.A05;
        this.A03 = liveLocationSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00(InterfaceC36416HRw interfaceC36416HRw) {
        LiveLocationSession liveLocationSession = this.A03;
        if (liveLocationSession != null) {
            this.A00.DDP(new C42326K3f(interfaceC36416HRw, this, liveLocationSession), liveLocationSession);
            return;
        }
        this.A01.AXS(new C37743Hvv(interfaceC36416HRw, this, 1), this.A04);
    }
}
