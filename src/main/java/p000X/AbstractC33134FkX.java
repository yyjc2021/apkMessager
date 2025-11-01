package p000X;

/* renamed from: X.FkX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33134FkX {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "NO_ATTEMPT";
            case 1:
                return "GRAPHQL_FAIL";
            case 2:
                return "STALE_RESPONSE";
            case 3:
                return "FOUND_APPLINK";
            case 4:
                return "NO_FB_APP";
            case 5:
                return "USER_MATCH";
            case 6:
                return "INVALID_APPLINK";
            case 7:
                return "INVALID_RESPONSE";
            default:
                return "NO_APPLINK_FOUND";
        }
    }
}
