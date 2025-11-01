package p000X;

/* renamed from: X.3KB, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3KB {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC38231l6 A00(String str) {
        String str2;
        if (str != null) {
            switch (str.hashCode()) {
                case -1768384264:
                    str2 = "MSGR_THREAD";
                    if (str.equals(str2)) {
                        return EnumC38231l6.A09;
                    }
                    C18960nH.A0P("MessagingContactsRankingFetchHelper", "Unknown new GraphQLMNetContactItemType: %s", str);
                    break;
                case -582711186:
                    if (str.equals("NON_CONTACT")) {
                        return EnumC38231l6.A0A;
                    }
                    C18960nH.A0P("MessagingContactsRankingFetchHelper", "Unknown new GraphQLMNetContactItemType: %s", str);
                    break;
                case -439372160:
                    if (str.equals("COMMUNITY_MESSAGING_THREAD_FOR_CC_SECTION")) {
                        return EnumC38231l6.A05;
                    }
                    C18960nH.A0P("MessagingContactsRankingFetchHelper", "Unknown new GraphQLMNetContactItemType: %s", str);
                    break;
                case 2180082:
                    if (str.equals("GAME")) {
                        return EnumC38231l6.A08;
                    }
                    C18960nH.A0P("MessagingContactsRankingFetchHelper", "Unknown new GraphQLMNetContactItemType: %s", str);
                    break;
                case 2448015:
                    if (str.equals("PAGE")) {
                        return EnumC38231l6.A0B;
                    }
                    C18960nH.A0P("MessagingContactsRankingFetchHelper", "Unknown new GraphQLMNetContactItemType: %s", str);
                    break;
                case 68091487:
                    str2 = "GROUP";
                    if (str.equals(str2)) {
                    }
                    C18960nH.A0P("MessagingContactsRankingFetchHelper", "Unknown new GraphQLMNetContactItemType: %s", str);
                    break;
                case 96949885:
                    if (!str.equals("UNSET_OR_UNRECOGNIZED_ENUM_VALUE")) {
                        C18960nH.A0P("MessagingContactsRankingFetchHelper", "Unknown new GraphQLMNetContactItemType: %s", str);
                        break;
                    }
                    break;
                case 614176978:
                    if (str.equals("SIDE_CONVERSATIONS_COMMUNITY_MESSAGING_THREAD")) {
                        return EnumC38231l6.A0C;
                    }
                    C18960nH.A0P("MessagingContactsRankingFetchHelper", "Unknown new GraphQLMNetContactItemType: %s", str);
                    break;
                case 1615582172:
                    if (str.equals("CONTACT_BIRTHDAY")) {
                        return EnumC38231l6.A07;
                    }
                    C18960nH.A0P("MessagingContactsRankingFetchHelper", "Unknown new GraphQLMNetContactItemType: %s", str);
                    break;
                case 1669509120:
                    if (str.equals("CONTACT")) {
                        return EnumC38231l6.A06;
                    }
                    C18960nH.A0P("MessagingContactsRankingFetchHelper", "Unknown new GraphQLMNetContactItemType: %s", str);
                    break;
                case 1846443387:
                    if (str.equals("COMMUNITY_MESSAGING_THREAD")) {
                        return EnumC38231l6.A04;
                    }
                    C18960nH.A0P("MessagingContactsRankingFetchHelper", "Unknown new GraphQLMNetContactItemType: %s", str);
                    break;
            }
        }
        return EnumC38231l6.A0D;
    }

    public static String A01(EnumC36231hP enumC36231hP) {
        AbstractC68813De abstractC68813De = AbstractC68813De.$redex_init_class;
        switch (enumC36231hP.ordinal()) {
            case 1:
                return "INBOX_ACTIVE_NOW";
            case 2:
                return "MESSENGER_USER_SEARCH";
            case 3:
                return "MONTAGE_USER";
            case 4:
                return "BROADCAST_FLOW_TOP_CONTACTS";
            case 5:
                return "RTC_TOP_CONTACTS";
            case 6:
                return "MESSENGER_GROUP_SEARCH";
            case 7:
                return "MESSENGER_NON_CONTACT_SEARCH";
            case 8:
                return "MESSENGER_SEARCH_BOOTSTRAP";
            case 9:
                return "MESSENGER_PAGE_SEARCH";
            case 10:
                return "MESSENGER_USER_SEARCH_NULLSTATE";
            case 11:
                return "MESSENGER_MONTAGE_SEEN_SHEET";
            case 12:
                return "MESSENGER_CLOSE_CONNECTION";
            case 13:
                return "MESSENGER_BROADCAST_FLOW_TOP_THREADS";
            case 14:
                return "MESSENGER_ROOM_INVITE";
            case 15:
                return "INBOX_ACTIVE_NOW_PREFETCH";
            case 16:
                return "MESSENGER_BLENDED_KEYPRESS";
            case 17:
            case 22:
            case 23:
            default:
                throw AnonymousClass002.A05(enumC36231hP, "Unknown ContactScoreType value: ", AnonymousClass001.A0k());
            case 18:
                return "BROADCAST_FLOW_TOP_CONTACTS_AND_TOP_THREAD_FB_SHARE";
            case 19:
                return "BROADCAST_FLOW_TOP_CONTACTS_FB_SHARE";
            case 20:
                return "BROADCAST_FLOW_TOP_THREADS_FB_SHARE";
            case 21:
                return "MESSENGER_ACTIVE_NOW_TRAY_ACTIVE_CC";
            case 24:
                return "MESSENGER_INBOX_TRAY_SUPER_MODEL";
            case 25:
                return "MESSENGER_INBOX_TRAY_SMART_BLENDING";
        }
    }
}
