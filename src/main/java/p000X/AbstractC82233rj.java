package p000X;

/* renamed from: X.3rj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC82233rj {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "PRESENCE_SCORE";
            case 2:
                return "SEEN_STATE_SCORE";
            case 3:
                return "IS_ACTIVE";
            case 4:
                return "IS_RECENTLY_ACTIVE";
            case 5:
                return "IS_NOTE";
            case 6:
                return "NOTE_CONTENT_SCORE";
            case 7:
                return "RECENTLY_ACTIVE_PERIOD_IN_MINS";
            case 8:
                return "INBOX_UNIT_HAS_STORY";
            case 9:
                return "INBOX_UNIT_HAS_UNREAD_STORY";
            case 10:
                return "STORY_INTEGRITY_SCORE";
            case 11:
                return "IS_FUZZY_MATCH";
            case 12:
                return "QUERY_LENGTH";
            case 13:
                return "TOKEN_SIZE";
            case 14:
                return "MIN_EDIT_DISTANCE_RATIO";
            case 15:
                return "MIN_RAW_EDIT_DISTANCE";
            case 16:
                return "MONTAGE_VIEWER_POLL";
            case 17:
                return "MONTAGE_VIEWER_REACTION";
            case 18:
                return "TOP_THREAD_INDEX";
            case 19:
                return "MONTAGE_PAGE_NUMBER";
            case 20:
                return "PPML_ACTIVE_NOW_SCORE";
            case 21:
                return "IS_STORY";
            case 22:
                return "STORY_SCORE";
            case 23:
                return "STORY_RECENCY_SCORE";
            case 24:
                return "POG_INTERACTED";
            case 25:
                return "IS_PRESENCE_ENABLED";
            default:
                return "RECENCY_SCORE";
        }
    }
}
