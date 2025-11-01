package p000X;

/* renamed from: X.Qjk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53952Qjk {
    public static final EnumC52252Pix A00(PhH phH) {
        if (phH == null) {
            return null;
        }
        switch (phH.ordinal()) {
            case 1:
                return EnumC52252Pix.GET_INFO;
            case 2:
                return EnumC52252Pix.GET_RESTAURANT_INFO;
            case 3:
                return EnumC52252Pix.REVIEWS;
            case 4:
                return EnumC52252Pix.MENU_HIGHLIGHTS;
            case 5:
                return EnumC52252Pix.ADDRESS;
            case 6:
                return EnumC52252Pix.WHERE_TO_WATCH;
            case 7:
                return EnumC52252Pix.LATEST_NEWS;
            case 8:
                return EnumC52252Pix.FIND_NEXT_GAME;
            case 9:
                return EnumC52252Pix.RESPONSE_CARD;
            default:
                return null;
        }
    }

    public static final EnumC52252Pix A01(String str) {
        switch (str.hashCode()) {
            case -2004808093:
                if (str.equals("WHERE_TO_WATCH")) {
                    return EnumC52252Pix.WHERE_TO_WATCH;
                }
                return null;
            case -1799193313:
                if (str.equals("MENU_HIGHLIGHTS")) {
                    return EnumC52252Pix.MENU_HIGHLIGHTS;
                }
                return null;
            case -1676946293:
                if (str.equals("LATEST_NEWS")) {
                    return EnumC52252Pix.LATEST_NEWS;
                }
                return null;
            case -1506438121:
                if (str.equals("GET_INFO")) {
                    return EnumC52252Pix.GET_INFO;
                }
                return null;
            case -429709356:
                if (str.equals("ADDRESS")) {
                    return EnumC52252Pix.ADDRESS;
                }
                return null;
            case 527083598:
                if (str.equals("RESPONSE_CARD")) {
                    return EnumC52252Pix.RESPONSE_CARD;
                }
                return null;
            case 833362279:
                if (str.equals("GET_RESTAURANT_INFO")) {
                    return EnumC52252Pix.GET_RESTAURANT_INFO;
                }
                return null;
            case 1116024504:
                if (str.equals("FIND_NEXT_GAME")) {
                    return EnumC52252Pix.FIND_NEXT_GAME;
                }
                return null;
            case 1817935867:
                if (str.equals("REVIEWS")) {
                    return EnumC52252Pix.REVIEWS;
                }
                return null;
            default:
                return null;
        }
    }

    public static final Pio A02(PhD phD) {
        if (phD == null) {
            return null;
        }
        int iOrdinal = phD.ordinal();
        if (iOrdinal == 1) {
            return Pio.RESTAURANT;
        }
        if (iOrdinal == 2) {
            return Pio.MOVIES;
        }
        if (iOrdinal == 3) {
            return Pio.TV_SHOWS;
        }
        if (iOrdinal == 4) {
            return Pio.CELEBRITY;
        }
        if (iOrdinal == 5) {
            return Pio.SPORTS_TEAM;
        }
        return null;
    }

    public static final Pio A03(String str) {
        String str2;
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -2113236743:
                if (str.equals("TV_SHOWS")) {
                    return Pio.TV_SHOWS;
                }
                return null;
            case -2014930109:
                str2 = "MOVIES";
                break;
            case -1830318307:
                if (str.equals("SPORTS_TEAM")) {
                    return Pio.SPORTS_TEAM;
                }
                return null;
            case -1287375043:
                if (str.equals("RESTAURANT")) {
                    return Pio.RESTAURANT;
                }
                return null;
            case -75853373:
                if (str.equals("CELEBRITY")) {
                    return Pio.CELEBRITY;
                }
                return null;
            case 73549584:
                str2 = "MOVIE";
                break;
            default:
                return null;
        }
        if (str.equals(str2)) {
            return Pio.MOVIES;
        }
        return null;
    }
}
