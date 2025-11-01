package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.9zE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC210089zE {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(String str) {
        String str2;
        String str3;
        String str4;
        String strA00;
        switch (str.hashCode()) {
            case -1781219449:
                str2 = "multiway_join_inbox_cta_video";
                return !str.equals(str2) ? "rtc_call_join_button" : XplatRemoteAsset.UNKNOWN;
            case -1747105044:
                str3 = "incoming_missed_admin_message";
                return str.equals(str3) ? "rtc_xma_callback" : XplatRemoteAsset.UNKNOWN;
            case -1676896204:
                str4 = "thread_settings_video";
                return str.equals(str4) ? "rtc_video_call_button" : XplatRemoteAsset.UNKNOWN;
            case -1618402051:
                str4 = "chat_video_button";
                if (str.equals(str4)) {
                }
                break;
            case -894047157:
                str2 = "multiway_join_inbox_cta";
                if (!str.equals(str2)) {
                }
                break;
            case -585448606:
                strA00 = "multiway_call_chat_head_button";
                return str.equals(strA00) ? "rtc_audio_call_button" : XplatRemoteAsset.UNKNOWN;
            case -348845384:
                strA00 = C18M.A00(58);
                if (str.equals(strA00)) {
                }
                break;
            case -311691418:
                str3 = "outgoing_missed_admin_message";
                if (str.equals(str3)) {
                }
                break;
            case -229185361:
                strA00 = "multiway_call_thread_view_button";
                if (str.equals(strA00)) {
                }
                break;
            case -2959450:
                str4 = "multiway_call_chat_head_video_button";
                if (str.equals(str4)) {
                }
                break;
            case 4706838:
                strA00 = "multiway_join_chat_head_button";
                if (str.equals(strA00)) {
                }
                break;
            case 375328602:
                str4 = "multiway_join_chat_head_video_button";
                if (str.equals(str4)) {
                }
                break;
            case 482622738:
                str3 = "admin_message_group_join";
                if (str.equals(str3)) {
                }
                break;
            case 650938471:
                str3 = "admin_message_user_missed";
                if (str.equals(str3)) {
                }
                break;
            case 672903186:
                str4 = "mulitway_call_thread_settings_video";
                if (str.equals(str4)) {
                }
                break;
            case 788047882:
                strA00 = "chat_head_button";
                if (str.equals(strA00)) {
                }
                break;
            case 911908243:
                str4 = "thread_view_button_video";
                if (str.equals(str4)) {
                }
                break;
            case 1145979735:
                strA00 = "thread_view_button";
                if (str.equals(strA00)) {
                }
                break;
            case 1742671667:
                str4 = "multiway_call_thread_view_video_button";
                if (str.equals(str4)) {
                }
                break;
            case 1936452375:
                str3 = "admin_message";
                if (str.equals(str3)) {
                }
                break;
            case 1976242940:
                str3 = "admin_message_user_ring";
                if (str.equals(str3)) {
                }
                break;
            case 2071750610:
                str3 = "admin_message_group_ended";
                if (str.equals(str3)) {
                }
                break;
            case 2100700256:
                strA00 = "multiway_call_thread_settings";
                if (str.equals(strA00)) {
                }
                break;
            default:
                return XplatRemoteAsset.UNKNOWN;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A01(String str) {
        String str2;
        String strA00;
        switch (str.hashCode()) {
            case -1781219449:
                str2 = "multiway_join_inbox_cta_video";
                if (!str.equals(str2)) {
                    return XplatRemoteAsset.UNKNOWN;
                }
                return AbstractC93724aA.A00(44);
            case -1747105044:
                str2 = "incoming_missed_admin_message";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case -1676896204:
                strA00 = "thread_settings_video";
                return !str.equals(strA00) ? "messenger_group_thread_details" : XplatRemoteAsset.UNKNOWN;
            case -1618402051:
                str2 = "chat_video_button";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case -894047157:
                if (!str.equals("multiway_join_inbox_cta")) {
                    return XplatRemoteAsset.UNKNOWN;
                }
                return AbstractC93724aA.A00(44);
            case -585448606:
                str2 = "multiway_call_chat_head_button";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case -348845384:
                strA00 = C18M.A00(58);
                if (!str.equals(strA00)) {
                }
                break;
            case -311691418:
                str2 = "outgoing_missed_admin_message";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case -229185361:
                str2 = "multiway_call_thread_view_button";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case -2959450:
                str2 = "multiway_call_chat_head_video_button";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case 4706838:
                str2 = "multiway_join_chat_head_button";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case 375328602:
                str2 = "multiway_join_chat_head_video_button";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case 482622738:
                str2 = "admin_message_group_join";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case 650938471:
                str2 = "admin_message_user_missed";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case 672903186:
                strA00 = "mulitway_call_thread_settings_video";
                if (!str.equals(strA00)) {
                }
                break;
            case 788047882:
                str2 = "chat_head_button";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case 911908243:
                str2 = "thread_view_button_video";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case 1145979735:
                str2 = "thread_view_button";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case 1742671667:
                str2 = "multiway_call_thread_view_video_button";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case 1936452375:
                str2 = "admin_message";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case 1976242940:
                str2 = "admin_message_user_ring";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case 2071750610:
                str2 = "admin_message_group_ended";
                if (!str.equals(str2)) {
                }
                return AbstractC93724aA.A00(44);
            case 2100700256:
                strA00 = "multiway_call_thread_settings";
                if (!str.equals(strA00)) {
                }
                break;
            default:
                return XplatRemoteAsset.UNKNOWN;
        }
    }
}
