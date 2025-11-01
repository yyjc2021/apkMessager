package p000X;

/* loaded from: classes10.dex */
public abstract class PxT {
    public static final String A00(PhT phT) {
        if (phT == null) {
            return null;
        }
        switch (phT.ordinal()) {
            case 1:
            case 21:
            case 26:
                return "CAMERA_ROLL";
            case 2:
            case 3:
            case 4:
            case 17:
            case 18:
                return "CAMERA";
            case 10:
                return "STORIES_ARCHIVE";
            case 13:
                return "COMPOSER_GALLERY";
            default:
                return null;
        }
    }
}
