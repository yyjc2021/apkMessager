package p000X;

/* loaded from: classes8.dex */
public abstract class HTX {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "";
            case 1:
                return "F2_FLOW";
            case 2:
                return "F3_FLOW";
            case 3:
                return "LEGACY_FLOW";
            case 4:
                return "mixed";
            case 5:
                return "mt_behavior";
            case 6:
                return "post_mt_behavior";
            default:
                return "pre_mt_behavior";
        }
    }
}
