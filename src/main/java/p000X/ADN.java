package p000X;

import android.view.View;
import com.facebook.messaging.rtc.incall.impl.widgets.StatsOverlayView;
import com.facebook.user.model.UserKey;

/* loaded from: classes5.dex */
public final class ADN implements InterfaceC21974AdX {
    public static final ADN A00 = new ADN();

    @Override // p000X.InterfaceC21974AdX
    public /* bridge */ /* synthetic */ void ABY(View view, C186858qj c186858qj) {
        StatsOverlayView statsOverlayView = (StatsOverlayView) view;
        C24750yX.A0G(statsOverlayView, 0);
        UserKey userKey = c186858qj.A07;
        C24750yX.A0C(userKey);
        ((C197289Rb) statsOverlayView.A0P.getValue()).A00 = new BTN(userKey, 17, c186858qj.A0D);
    }
}
