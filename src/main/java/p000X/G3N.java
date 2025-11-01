package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.analytics.model.RtcListItemTrackableItem;

/* loaded from: classes7.dex */
public final class G3N {
    public AnonymousClass033 A00;
    public FbUserSession A01;
    public C273418w A02;
    public C44811xz A03;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.G3N) */
    public static final synchronized RtcListItemTrackableItem A00(G3N g3n, RtcListItemTrackableItem rtcListItemTrackableItem) {
        RtcListItemTrackableItem rtcListItemTrackableItem2;
        synchronized (g3n) {
            rtcListItemTrackableItem2 = (RtcListItemTrackableItem) g3n.A00.A06(rtcListItemTrackableItem.Auf());
        }
        return rtcListItemTrackableItem2;
    }
}
