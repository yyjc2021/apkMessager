package p000X;

/* renamed from: X.7VV, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7VV {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "FOLLOWER_UNAVAILABLE";
            case 2:
                return "LIMIT_REACHED";
            case 3:
                return "MESSAGE_REQUEST_PENDING";
            case 4:
                return "THREAD_VIEW";
            default:
                return "ELIGIBLE_TO_SEND";
        }
    }
}
