package p000X;

/* renamed from: X.7Am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC152297Am {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "stream_initiated";
            case 1:
                return "stream_connected";
            case 2:
                return "stream_disconnected";
            case 3:
                return "stream_terminated";
            case 4:
                return "stream_closed";
            case 5:
                return "app_foregrounded";
            case 6:
                return "app_backgrounded";
            case 7:
                return "additional_contact_req";
            case 8:
                return "app_state_change_exception";
            case 9:
                return AbstractC76793hO.A00(385);
            case 10:
                return "batch_received_exception";
            case 11:
                return "presence_setting";
            case 12:
                return "full_fetch_req";
            case 13:
                return "full_fetch_res";
            case 14:
                return "adhoc_fetch_res";
            case 15:
                return "polling_res";
            case 16:
                return "rtpu_res";
            default:
                return "unknown_res";
        }
    }
}
