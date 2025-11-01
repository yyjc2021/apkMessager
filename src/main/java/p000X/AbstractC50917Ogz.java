package p000X;

/* renamed from: X.Ogz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC50917Ogz {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "CANCELED_FOR_TAG";
            case 1:
                return "CANCELED_FOR_ORIGIN";
            case 2:
                return "CANCELED_FOR_MODULE";
            case 3:
                return "CANCELED_OTHER_ONGOING_PREFETCH";
            case 4:
                return "CANCELED_ALL_PREFETCH";
            case 5:
                return "CANCELED_ONGOING_PREFETCH";
            case 6:
                return "CANCELED_ON_UNMOUNT";
            case 7:
                return "CANCELED_IN_HERO_PAUSE";
            case 8:
                return "CANCELED_IN_HERO_PREPARE";
            case 9:
                return "CANCELED_IN_IG_HERO_PER_VIDEO";
            case 10:
                return "CANCELED_ON_PLAYER_RELEASE";
            case 11:
                return "TTL_EXPIRED";
            default:
                return "PREFETCH_QUEUE_FULL";
        }
    }
}
