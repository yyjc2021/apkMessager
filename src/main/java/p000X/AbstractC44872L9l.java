package p000X;

/* renamed from: X.L9l, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44872L9l {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "FACEBOOK";
                break;
            case 2:
                str = "MESSENGER";
                break;
            case 3:
                str = "INSTAGRAM";
                break;
            case 4:
                str = "OCULUS";
                break;
            case 5:
                str = "SPOTIFY";
                break;
            case 6:
                str = "META_AI";
                break;
            case 7:
                str = "META_HORIZON";
                break;
            default:
                str = "THREADS";
                break;
        }
        return str.hashCode() + iIntValue;
    }
}
