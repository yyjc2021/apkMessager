package p000X;

/* renamed from: X.JEu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40451JEu {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "EXPLICIT_COMPONENT_STATE";
            case 2:
                return "DEFAULT_COMPONENT_STATE";
            case 3:
                return "UNEXPECTED_SIGNATURES_STATE";
            case 4:
                return "APPMANAGER_NOT_INSTALLED";
            case 5:
                return "FALLBACK_V13_NO_SIM";
            case 6:
                return "FALLBACK_V13_EU_CANADA";
            default:
                return "FALLBACK_V13_OUTSIDE_EU_CANADA";
        }
    }
}
