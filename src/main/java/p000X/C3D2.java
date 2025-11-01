package p000X;

/* renamed from: X.3D2, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3D2 {
    /* JADX WARN: Removed duplicated region for block: B:34:0x0070 A[PHI: r0
      0x0070: PHI (r0v25 boolean) = (r0v24 boolean), (r0v28 boolean) binds: [B:46:0x0099, B:33:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b1 A[PHI: r1
      0x00b1: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v3 java.lang.String), (r1v4 java.lang.String) binds: [B:22:0x0048, B:24:0x0050, B:37:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(String str, String str2, String str3, String str4, String str5) {
        boolean zEqualsIgnoreCase;
        boolean zEquals;
        if (!"deprecated_full_screen_video_player".equals(str2) && !"zero_intent_interstitial".equalsIgnoreCase(str2) && !"infrastructure".equals(str2) && (!"zero_intent_interstitial".equalsIgnoreCase(str) || !"native_newsfeed".equalsIgnoreCase(str2))) {
            if ("native_newsfeed".equalsIgnoreCase(str) || (str != null && C24750yX.A0W("profile_vnext_tab_", 1, str))) {
                zEqualsIgnoreCase = "native_newsfeed".equalsIgnoreCase(str2);
            } else {
                String str6 = "biz_disco_feed";
                if (!"biz_disco_feed".equalsIgnoreCase(str)) {
                    str6 = "friendly_feed";
                    if ("friendly_feed".equalsIgnoreCase(str)) {
                        zEqualsIgnoreCase = str6.equalsIgnoreCase(str2);
                    } else if ("story_view".equalsIgnoreCase(str)) {
                        if ("native_newsfeed".equalsIgnoreCase(str2)) {
                            zEquals = true;
                            if (!"external_app".equals(str5)) {
                            }
                            if (!"story_view".equalsIgnoreCase(str2)) {
                                if (zEquals) {
                                    return true;
                                }
                            }
                        }
                        zEquals = false;
                        if (!"story_view".equalsIgnoreCase(str2)) {
                        }
                    } else {
                        str6 = "story_feedback_flyout";
                        if (!"story_feedback_flyout".equalsIgnoreCase(str)) {
                            if (!"webview".equals(str)) {
                                if ("marketplace".equalsIgnoreCase(str) && "MarketplaceHomeFragment".equals(str3)) {
                                    if ("marketplace".equalsIgnoreCase(str2)) {
                                        zEquals = "MarketplaceHomeFragment".equals(str4);
                                        if (zEquals) {
                                        }
                                    }
                                } else if (!"tab_INBOX".equals(str2)) {
                                    zEqualsIgnoreCase = AbstractC50862Ofx.A00(122).equalsIgnoreCase(str2);
                                }
                            }
                            return true;
                        }
                    }
                }
            }
            return !zEqualsIgnoreCase;
        }
        return false;
    }
}
