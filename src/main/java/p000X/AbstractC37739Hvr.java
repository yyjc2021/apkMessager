package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Hvr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37739Hvr extends JB3 {
    public String A00;

    public void A05() {
        A01("onPinAddressError", C18N.A1Z());
    }

    public void A06() {
        A01("onPinAddressShared", C18N.A1Z());
    }

    public void A07() {
        A01("onPlaceShared", C18N.A1Z());
    }

    public void A08() {
        A01("onRecenterClicked", C18N.A1Z());
    }

    public void A09(LiveLocationSession liveLocationSession) {
        A01("onLiveLocationStarted: session=%s", liveLocationSession);
    }

    public void A0A(LiveLocationSession liveLocationSession) {
        A01("onLiveLocationStopped: session=%s", liveLocationSession);
    }

    public void A0B(LiveLocationSession liveLocationSession, ImmutableList immutableList, String str) {
        A01("onMapUpdated: session=%s sharers=%s groupishId=%s", liveLocationSession, immutableList, str);
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            LiveLocationSharer liveLocationSharer = (LiveLocationSharer) it.next();
            long j = liveLocationSharer.A01.A04;
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            if (j <= 0) {
                A02(AnonymousClass001.A0P("sender clock skew"));
            } else if (jCurrentTimeMillis < 0 || jCurrentTimeMillis >= 3600000) {
                A02(AnonymousClass001.A0P("receiver clock skew"));
            } else {
                A01("onSharerStalenessUpdated: userId=%s stalenessMillis=%d groupishId=%s messageId=%s", liveLocationSharer.A04, Long.valueOf(jCurrentTimeMillis), str, liveLocationSharer.A03);
            }
        }
    }
}
