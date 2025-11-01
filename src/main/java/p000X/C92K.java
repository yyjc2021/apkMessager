package p000X;

/* renamed from: X.92K, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C92K {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(String str) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        switch (str.hashCode()) {
            case -1781219449:
                return !str.equals("multiway_join_inbox_cta_video") ? "debug_fallback" : "inbox_join";
            case -1675125707:
                obj = "composer_video_button";
                if (!str.equals(obj)) {
                    return "omnipicker_composer_button";
                }
                break;
            case -894047157:
                if (str.equals("multiway_join_inbox_cta")) {
                    return "inbox_join";
                }
                break;
            case -631824963:
                String strA00 = AbstractC76793hO.A00(693);
                if (str.equals(strA00)) {
                    return strA00;
                }
                break;
            case -349995314:
                if (str.equals("redial_button")) {
                    return "call_ended_redial";
                }
                break;
            case -25486749:
                obj2 = "multiway_join_thread_view_button";
                if (!str.equals(obj2)) {
                    return "thread_nav_bar_join";
                }
                break;
            case 205269479:
                obj2 = "multiway_join_thread_view_video_button";
                if (!str.equals(obj2)) {
                }
                break;
            case 460806931:
                obj3 = "inbox_cta_video";
                if (!str.equals(obj3)) {
                    return "cta";
                }
                break;
            case 911908243:
                obj4 = "thread_view_button_video";
                if (!str.equals(obj4)) {
                    return "thread_nav_bar_icon";
                }
                break;
            case 1145979735:
                obj4 = "thread_view_button";
                if (!str.equals(obj4)) {
                }
                break;
            case 1180641402:
                obj = "composer_audio_button";
                if (!str.equals(obj)) {
                }
                break;
            case 1304883520:
                if (str.equals("vch_retry_video")) {
                    return "video_chat_head";
                }
                break;
            case 1940429854:
                if (str.equals("bishop_call_home")) {
                    return "call_home_request";
                }
                break;
            case 1999053015:
                obj3 = "inbox_cta";
                if (!str.equals(obj3)) {
                }
                break;
        }
    }
}
