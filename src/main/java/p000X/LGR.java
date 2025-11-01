package p000X;

/* loaded from: classes9.dex */
public abstract class LGR {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 2:
                return "JSON_EXCEPTION";
            case 3:
                return "NO_ACCOUNT_FOUND";
            case 4:
                return "NO_CONTENT_PROVIDER_CLIENT_ERROR";
            case 5:
                return "PREF_STORE_ERROR";
            case 6:
                return "PROVIDER_NOT_FOUND";
            case 7:
                return "PROVIDER_NOT_TRUSTED";
            case 8:
                return "REMOTE_EXCEPTION";
            case 9:
                return "TRANSFORMER_ERROR";
            case 10:
                return "UNSUPPORTEDOPERATION_EXCEPTION";
            case 11:
                return "UNALLOWED_CALLER";
            case 12:
                return "ACL_EMPTY";
            case 13:
                return "GENERAL_EXCEPTION";
            case 14:
                return "WRITE_ERROR";
            case 15:
                return "APP_DISABLED";
            case 16:
                return "APP_NOT_INSTALLED";
            default:
                return "APP_INFO_NOT_FOUND";
        }
    }
}
