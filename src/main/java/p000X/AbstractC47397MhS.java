package p000X;

/* renamed from: X.MhS, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47397MhS {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "BEFORE_EXPOSURE";
            case 1:
                return "EXCEPTION_BEFORE_EXPOSURE";
            case 2:
                return "BEFORE_CONTROL_UPDATE_LOGOUT_TOKEN";
            case 3:
                return "EXCEPTION_CONTROL_UPDATE_LOGOUT_TOKEN";
            case 4:
                return "AFTER_CONTROL_UPDATE_LOGOUT_TOKEN";
            case 5:
                return "AFTER_LOGOUT";
            case 6:
                return "EXCEPTION_AFTER_LOGOUT";
            case 7:
                return "AFTER_LOGOUT_SUCC";
            case 8:
                return "ON_LOGOUT_COMPLETE";
            case 9:
                return "EXCEPTION_ON_LOGOUT_COMPLETE";
            default:
                return "ON_LOGOUT_COMPLETE_SUCC";
        }
    }
}
