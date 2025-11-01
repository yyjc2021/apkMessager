package p000X;

/* renamed from: X.1zW */
/* loaded from: classes2.dex */
public final class C45621zW {
    public final C273418w A01 = C273318u.A00(99711);
    public final C273418w A00 = C273518x.A00(98348);

    public static final C2GJ A00(EnumC34711eb enumC34711eb) {
        if (enumC34711eb != null) {
            C2GE c2ge = C2GE.$redex_init_class;
            int iOrdinal = enumC34711eb.ordinal();
            if (iOrdinal == 0) {
                return C2GJ.INBOX_CHATS;
            }
            if (iOrdinal == 6) {
                return C2GJ.INBOX_STORIES;
            }
            if (iOrdinal == 4) {
                return C2GJ.HIGHLIGHTS_TAB;
            }
            if (iOrdinal == 15) {
                return C2GJ.PEOPLE_TAB;
            }
            if (iOrdinal == 3) {
                return C2GJ.INBOX_PEOPLE;
            }
        }
        return C2GJ.UNKNOWN;
    }

    public static final C2GH A01(EnumC34711eb enumC34711eb) {
        C2GE c2ge = C2GE.$redex_init_class;
        int iOrdinal = enumC34711eb.ordinal();
        return iOrdinal != 0 ? iOrdinal != 6 ? (iOrdinal == 4 || iOrdinal != 15) ? C2GH.UNKNOWN : C2GH.PEOPLE_TAB_UNREAD_STORIES : C2GH.STORIES : C2GH.CHATS;
    }
}
