package p000X;

/* loaded from: classes8.dex */
public abstract class JEH {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "PHOTO";
            case 2:
                return "VIDEO";
            case 3:
                return "FREEFORM";
            default:
                return "GIF";
        }
    }
}
