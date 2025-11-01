package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.analytics.model.RtcListItemTrackableItem;

/* loaded from: classes7.dex */
public final class GvA implements HPY {
    public final /* synthetic */ RtcListItemTrackableItem A00;
    public final /* synthetic */ C8L0 A01;

    public GvA(RtcListItemTrackableItem rtcListItemTrackableItem, C8L0 c8l0) {
        this.A01 = c8l0;
        this.A00 = rtcListItemTrackableItem;
    }

    @Override // p000X.HPY
    public void CA3() {
        C8L0 c8l0 = this.A01;
        G3N g3n = c8l0.A09;
        FbUserSession fbUserSession = c8l0.A00;
        RtcListItemTrackableItem rtcListItemTrackableItem = this.A00;
        C24750yX.A0I(fbUserSession, rtcListItemTrackableItem);
        RtcListItemTrackableItem rtcListItemTrackableItemA00 = G3N.A00(g3n, rtcListItemTrackableItem);
        if (rtcListItemTrackableItemA00 != null) {
            g3n.A03.A03(fbUserSession, rtcListItemTrackableItemA00);
        }
    }

    @Override // p000X.HPY
    public void CeO() {
        C8L0 c8l0 = this.A01;
        G3N g3n = c8l0.A09;
        FbUserSession fbUserSession = c8l0.A00;
        RtcListItemTrackableItem rtcListItemTrackableItem = this.A00;
        C24750yX.A0I(fbUserSession, rtcListItemTrackableItem);
        RtcListItemTrackableItem rtcListItemTrackableItemA00 = G3N.A00(g3n, rtcListItemTrackableItem);
        if (rtcListItemTrackableItemA00 != null) {
            g3n.A03.A02(fbUserSession, rtcListItemTrackableItemA00);
        }
    }
}
