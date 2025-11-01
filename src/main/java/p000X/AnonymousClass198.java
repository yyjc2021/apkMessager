package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.viewercontext.ViewerContext;
import org.json.JSONObject;

/* renamed from: X.198 */
/* loaded from: classes2.dex */
public final class AnonymousClass198 {
    public C1BG A00;
    public final InterfaceC056402f A01 = ((C056302e) new C271818c(66309).get()).A00("authentication");
    public final C274719m A02 = (C274719m) AbstractC272018e.A05(65647);

    public static final C1BG A00(AnonymousClass198 anonymousClass198) {
        C1BG c1bg = anonymousClass198.A00;
        if (c1bg != null) {
            return c1bg;
        }
        C274719m c274719m = anonymousClass198.A02;
        Context context = c274719m.A00;
        C056302e c056302e = (C056302e) c274719m.A01.A00.get();
        C24750yX.A0G(c056302e, 1);
        C1BG c1bg2 = new C1BG(context, c056302e.A00("underlying_account"));
        anonymousClass198.A00 = c1bg2;
        return c1bg2;
    }

    public static final ViewerContext A01(AnonymousClass198 anonymousClass198) {
        ViewerContext viewerContextA00;
        InterfaceC056402f interfaceC056402f = anonymousClass198.A01;
        String string = interfaceC056402f.getString("uid", null);
        String string2 = interfaceC056402f.getString("access_token", null);
        if (string == null || string.length() == 0 || string2 == null || string2.length() == 0) {
            viewerContextA00 = ViewerContext.A01;
        } else {
            Parcelable.Creator creator = ViewerContext.CREATOR;
            C1B5 c1b5 = new C1B5();
            c1b5.A05 = string;
            c1b5.A01 = string2;
            c1b5.A02 = interfaceC056402f.getString("session_cookies_string", null);
            c1b5.A04 = interfaceC056402f.getString("secret", null);
            c1b5.A03 = interfaceC056402f.getString("session_key", null);
            c1b5.A06 = interfaceC056402f.getString("username", null);
            c1b5.A00 = interfaceC056402f.getString("analytics_claim", null);
            c1b5.A0A = interfaceC056402f.contains("page_admin_uid");
            c1b5.A0B = interfaceC056402f.getBoolean("is_guest_user", false);
            viewerContextA00 = c1b5.A00();
        }
        C24750yX.A0F(viewerContextA00);
        return viewerContextA00;
    }

    public final void A02(ViewerContext viewerContext, String str, String str2) {
        C06F c06fAQD = A00(this).A00.AQD();
        c06fAQD.A0A("underlying_account_uid", str);
        c06fAQD.A0A("underlying_account_analytics_claim", str2);
        String string = null;
        if (viewerContext != null) {
            try {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("user_id", viewerContext.mUserId);
                jSONObjectA15.put("auth_token", viewerContext.mAuthToken);
                String str3 = viewerContext.mSessionCookiesString;
                if (str3 != null) {
                    jSONObjectA15.put("session_cookies_string", str3);
                }
                jSONObjectA15.put("is_page_context", viewerContext.mIsPageContext);
                jSONObjectA15.put("is_timeline_view_as_context", viewerContext.mIsTimelineViewAsContext);
                jSONObjectA15.put("is_contextual_profile_context", viewerContext.mIsContextualProfileContext);
                jSONObjectA15.put("is_pplus_continuity_mode_context", viewerContext.mIsPPlusContinuityModeContext);
                jSONObjectA15.put("is_room_guest_context", viewerContext.mIsRoomGuestContext);
                jSONObjectA15.put("is_groups_anonymous_voice", viewerContext.mIsGroupsAnonymousVoice);
                String str4 = viewerContext.mSessionSecret;
                if (str4 != null) {
                    jSONObjectA15.put("session_secret", str4);
                }
                String str5 = viewerContext.mSessionKey;
                if (str5 != null) {
                    jSONObjectA15.put("session_key", str5);
                }
                String str6 = viewerContext.mUsername;
                if (str6 != null) {
                    jSONObjectA15.put("username", str6);
                }
                string = jSONObjectA15.toString();
            } catch (Exception e) {
                C18960nH.A0R("LightSharedPreferencesCredentialsStore", e, "serializeViewerContext: failure");
            }
        }
        c06fAQD.A0A("underlying_account_viewer_context", string);
        c06fAQD.A0D();
    }
}
