package p000X;

/* renamed from: X.CbL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26312CbL {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "DIRECT_INVITE_CHAT_ROW";
            case 2:
                return "MESSENGER_UNIVERSAL_SEARCH";
            case 3:
                return "NOTIFICATION";
            case 4:
                return AbstractC93724aA.A00(600);
            case 5:
                return "FRIEND_JOINED_COMMUNITY_CHAT_NOTIFICATION";
            case 6:
                return AbstractC93724aA.A00(861);
            case 7:
                return "DIRECT_INVITE_NOTIFICATION";
            case 8:
                return "HIGHLIGHTS_TAB_CHAT_PREVIEW";
            case 9:
                return "COMMUNITY_CHANNEL_PREVIEW";
            case 10:
                return "PEOPLE_TAB";
            case 11:
                return "SEARCH";
            case 12:
                return C18M.A00(267);
            case 13:
                return "INBOX_UPSELL";
            case 14:
                return "UNDEFINED";
            default:
                return "CHANNEL_LIST";
        }
    }
}
