package p000X;

import com.facebookpay.offsite.models.message.PayButtonCTAType$Companion;

/* renamed from: X.7Zn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157317Zn {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "EVERYONE";
                break;
            case 2:
                str = "HERE";
                break;
            case 3:
                str = "SILENT";
                break;
            case 4:
                str = "LOCATION";
                break;
            case 5:
                str = PayButtonCTAType$Companion.PAY;
                break;
            case 6:
                str = "THEME";
                break;
            case 7:
                str = "AI";
                break;
            case 8:
                str = "AI_IMAGE";
                break;
            case 9:
                str = "ADMODS";
                break;
            case 10:
                str = "PLAY";
                break;
            case 11:
                str = "CUSTOM";
                break;
            case 12:
                str = "COMMUNITY_AI";
                break;
            default:
                str = "PROFILE";
                break;
        }
        return str.hashCode() + iIntValue;
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "t";
            case 2:
                return "a";
            case 3:
                return MDp.__redex_internal_original_name;
            case 4:
                return "location";
            case 5:
                return "pay";
            case 6:
                return "theme";
            case 7:
                return "ai";
            case 8:
                return "ai_image";
            case 9:
                return "ad";
            case 10:
                return "play";
            case 11:
                return "custom";
            case 12:
                return "community_ai";
            default:
                return MDo.__redex_internal_original_name;
        }
    }
}
