package p000X;

/* renamed from: X.7U3, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7U3 {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "community_messaging_open_thread";
            case 1:
                return "community_messaging_thread_list";
            case 2:
                return "community_messaging_thread_detail";
            case 3:
                return "community_messaging_member_requests_screen";
            case 4:
                return "community_messaging_member_chat_suggestion";
            case 5:
                return "messenger_community_chat_host_invite_screen";
            default:
                return "community_messaging_pending_member_chat_suggestion";
        }
    }
}
