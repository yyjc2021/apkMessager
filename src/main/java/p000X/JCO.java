package p000X;

/* loaded from: classes8.dex */
public abstract class JCO {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "LINK";
            case 2:
                return "DRAWABLE";
            case 3:
                return "CLICKABLE";
            default:
                return "TEXT_COLOR";
        }
    }
}
