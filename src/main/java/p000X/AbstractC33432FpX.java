package p000X;

/* renamed from: X.FpX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33432FpX {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "FORWARD_TEXT";
            case 1:
                return "FORWARD_PHOTO";
            case 2:
                return "FORWARD_VIDEO";
            default:
                return "FORWARD_LINK_OR_XMA_SHARE";
        }
    }
}
