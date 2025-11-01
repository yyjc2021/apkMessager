package p000X;

/* renamed from: X.MdS, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47163MdS {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "UI_VIEW";
            case 2:
                return "NON_UI";
            case 3:
                return "TEMPORARY";
            case 4:
                return "UNCATEGORIZED";
            default:
                return "USER_INTERACTION";
        }
    }
}
