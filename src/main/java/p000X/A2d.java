package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public abstract class A2d {
    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            default:
                return 0;
        }
    }

    public static int A01(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "SHOULD_SHOW_BOTTOM_BANNER";
                break;
            case 2:
                str = "BOTTOM_BANNER_SHOWN";
                break;
            case 3:
                str = "SHOULD_SHOW_TOP_BANNER";
                break;
            case 4:
                str = "TOP_BANNER_SHOWN";
                break;
            default:
                str = "NONE";
                break;
        }
        return str.hashCode() + iIntValue;
    }

    @NeverInline
    public static final boolean A02(Integer num) {
        int iIntValue = num.intValue();
        return iIntValue == 1 || iIntValue == 3;
    }
}
