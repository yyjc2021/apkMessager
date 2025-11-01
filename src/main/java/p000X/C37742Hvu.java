package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;

/* renamed from: X.Hvu */
/* loaded from: classes8.dex */
public final class C37742Hvu extends AbstractC21115A8x {
    public final /* synthetic */ C37744Hvw A00;

    public C37742Hvu(C37744Hvw c37744Hvw) {
        this.A00 = c37744Hvw;
    }

    @Override // p000X.AbstractC21115A8x
    public /* bridge */ /* synthetic */ void A00(Object obj) {
        LiveLocationSession liveLocationSession = (LiveLocationSession) obj;
        C37744Hvw c37744Hvw = this.A00;
        if (((AbstractC40147J2l) c37744Hvw).A01) {
            if (liveLocationSession != null) {
                AbstractC37745Hvx.A07(c37744Hvw, liveLocationSession, "LIVE_LOCATION_STARTED");
                ((AbstractC37739Hvr) ((AbstractC37745Hvx) c37744Hvw).A00).A09(liveLocationSession);
            } else {
                C37744Hvw.A03(c37744Hvw, null, false);
            }
            ((AbstractC37739Hvr) ((AbstractC37745Hvx) c37744Hvw).A00).A0B(liveLocationSession, C37744Hvw.A00(c37744Hvw).A09, c37744Hvw.A0L);
        }
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        C37744Hvw.A04(this.A00, th);
    }
}
