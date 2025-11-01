package p000X;

import com.facebook.common.dextricks.Constants;

/* loaded from: classes10.dex */
public abstract class QTi {
    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4096;
            case 4:
                return Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
            case 5:
                return 8193;
            default:
                return 8194;
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "REQUEST_ENCRYPTION";
            case 1:
                return "ENABLE_ENCRYPTION";
            case 2:
                return "LINK_SETUP_CONFIG";
            case 3:
                return "END_LINK_SETUP";
            case 4:
                return "BYPASS_LINK_SETUP_2P";
            case 5:
                return "IDENTIFY_3P";
            default:
                return "ASSOCIATE_3P";
        }
    }
}
