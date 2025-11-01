package p000X;

/* renamed from: X.Fid, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33025Fid {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "BULK_INVITE_FLOW";
            case 2:
                return "BULK_INVITE_FLOW_SEE_MORE";
            case 3:
                return "MEMBER_LIST_SEARCH";
            case 4:
                return "THREAD_PARTICIPANT_SEARCH";
            case 5:
                return "FACEBOOK_FRIENDS_INVITE_FLOW";
            case 6:
                return "GROUP_THREADS_FLOW_SEE_MORE";
            default:
                return "INVITE_FLOW";
        }
    }
}
