package p000X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;

/* renamed from: X.GbQ */
/* loaded from: classes7.dex */
public final class C34553GbQ implements LifecycleObserver {
    public Context A00;
    public FbUserSession A01;
    public String A02;

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onAttachLogEvent() {
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        C8JM c8jm = (C8JM) AbstractC29061Hl.A04(context, fbUserSession, 68187);
        C40611px c40611px = (C40611px) AbstractC29061Hl.A04(context, fbUserSession, 66479);
        String str = this.A02;
        VideoChatLink videoChatLink = c40611px.A01;
        String str2 = videoChatLink != null ? videoChatLink.A0P : null;
        C24750yX.A0G(str, 0);
        if (!str.equals("join_meetup_interstitial")) {
            throw AnonymousClass001.A0L("Unsupported eventName");
        }
        C8JM.A09(c8jm, "join_meetup_interstitial_shown", str2, null);
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. Link: %s. Surface: %s.", "join_meetup_interstitial_shown", str2, null);
    }
}
