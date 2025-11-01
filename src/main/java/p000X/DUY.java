package p000X;

import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayPlayerView;

/* loaded from: classes6.dex */
public final class DUY implements InterfaceC30090E8c {
    public final /* synthetic */ CoplayPlayerView A00;

    public DUY(CoplayPlayerView coplayPlayerView) {
        this.A00 = coplayPlayerView;
    }

    @Override // p000X.InterfaceC30090E8c
    public void Bp4() {
        LithoView lithoView = this.A00.A01;
        if (lithoView != null) {
            lithoView.setVisibility(8);
            lithoView.A0y();
        }
    }
}
