package p000X;

/* loaded from: classes9.dex */
public abstract class NHP {
    public static Integer A00(String str) {
        if (str.equals("ANDROID_CLIFF_CONFIRMATION")) {
            return C0RG.A00;
        }
        if (str.equals("ANDROID_ACCOUNT_RECOVERY")) {
            return C0RG.A01;
        }
        if (str.equals("ANDROID_LOGIN")) {
            return C0RG.A0C;
        }
        if (str.equals("ANDROID_EMAIL_ACQUISITION")) {
            return C0RG.A0N;
        }
        if (str.equals("ANDROID_NDX")) {
            return C0RG.A0Y;
        }
        if (str.equals("MESSENGER_ANDROID_LOGIN")) {
            return C0RG.A0j;
        }
        if (str.equals("MESSENGER_ANDROID_SWITCHER")) {
            return C0RG.A0u;
        }
        if (str.equals("MESSENGER_ANDROID_RECOVERY")) {
            return C0RG.A15;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "android_account_recovery";
            case 2:
                return "android_login";
            case 3:
                return "android_email_acquisition";
            case 4:
                return "android_ndx";
            case 5:
                return "messenger_android_login";
            case 6:
                return "messenger_android_switcher";
            case 7:
                return "messenger_android_recovery";
            default:
                return "android_cliff_confirmation";
        }
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "ANDROID_ACCOUNT_RECOVERY";
            case 2:
                return "ANDROID_LOGIN";
            case 3:
                return "ANDROID_EMAIL_ACQUISITION";
            case 4:
                return "ANDROID_NDX";
            case 5:
                return "MESSENGER_ANDROID_LOGIN";
            case 6:
                return "MESSENGER_ANDROID_SWITCHER";
            case 7:
                return "MESSENGER_ANDROID_RECOVERY";
            default:
                return "ANDROID_CLIFF_CONFIRMATION";
        }
    }
}
