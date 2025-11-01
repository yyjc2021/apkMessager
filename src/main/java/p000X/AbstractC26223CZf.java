package p000X;

/* renamed from: X.CZf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26223CZf {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "DOES_NOT_REQUIRE_MIGRATION";
            case 2:
                return "REQUIRES_MIGRATION";
            case 3:
                return "REQUIRES_PIN_RESET_FOR_NORMALIZATION";
            case 4:
                return "REQUIRES_PIN_RESET_FOR_PIN_NOT_REGISTERED";
            default:
                return "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
        }
    }
}
