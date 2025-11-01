package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.382, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass382 extends QI2 {
    public boolean A00;
    public boolean A01;

    public static final String A00(String str) {
        if (str == null) {
            return "-1";
        }
        switch (str.hashCode()) {
            case -1813145531:
                return str.equals("friend_requests") ? "8" : "-1";
            case -1611504657:
                return str.equals("reels_tab") ? "5" : "-1";
            case -1361316931:
                return str.equals("profile_vnext_tab_posts") ? "11" : "-1";
            case -798881552:
                return str.equals("search_typeahead") ? "3" : "-1";
            case -722554709:
                return str.equals("story_feedback_flyout") ? "6" : "-1";
            case -599342816:
                return str.equals("composer") ? "9" : "-1";
            case -524072191:
                return str.equals("explore_surface") ? "10" : "-1";
            case 3127582:
                return str.equals("exit") ? ConstantsKt.CAMERA_ID_BACK : "-1";
            case 300911179:
                return str.equals("marketplace") ? "7" : "-1";
            case 867538896:
                return str.equals("fb_stories") ? "4" : "-1";
            case 1272354024:
                return str.equals("notifications") ? "2" : "-1";
            case 1395379953:
                return str.equals(AbstractC93724aA.A00(420)) ? ConstantsKt.CAMERA_ID_FRONT : "-1";
            default:
                return "-1";
        }
    }
}
