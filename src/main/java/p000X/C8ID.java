package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.interfaces.RtcCallStartParams;

/* renamed from: X.8ID */
/* loaded from: classes5.dex */
public final class C8ID {
    public final boolean A00(FbUserSession fbUserSession) {
        String str;
        RtcCallStartParams rtcCallStartParams = ((C40531pn) ((C49W) C1C7.A02(null, fbUserSession, 65713))).A08;
        if (rtcCallStartParams == null || (str = rtcCallStartParams.A0H) == null) {
            str = "";
        }
        if (str.length() != 0) {
            return "fb_profile:audio_call_button".equals(str) || "fb_profile:video_call_button".equals(str) || "fb_top_of_feed_unit".equals(str);
        }
        return false;
    }
}
