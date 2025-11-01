package p000X;

/* loaded from: classes10.dex */
public abstract class PxK {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "CUSTOM_IAB_FOR_1P_BWP";
            case 2:
                return "STANDARD_IAB";
            case 3:
                return "BWI_STANDARD_IAB";
            case 4:
                return "SWX_NATIVE_PDP";
            default:
                return "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
        }
    }
}
