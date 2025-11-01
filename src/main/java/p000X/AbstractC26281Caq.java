package p000X;

/* renamed from: X.Caq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26281Caq {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "LoadAvatarConfig";
            case 1:
                return "FetchAvatarConfig";
            case 2:
                return "LoadDefaultAvatarConfig";
            case 3:
                return "LoadPoses";
            case 4:
                return "DownloadLoadPoses";
            case 5:
                return "LoadEnvironments";
            default:
                return "DownloadLoadEnvironments";
        }
    }
}
