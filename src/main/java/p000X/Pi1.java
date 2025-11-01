package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pi1 {
    public static final /* synthetic */ Pi1[] A00;
    public static final Pi1 A01;
    public final String serverValue;

    static {
        Pi1 pi1A00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = pi1A00;
        Pi1 pi1A002 = A00("ACTIVITY_UPDATES", 1);
        Pi1 pi1A003 = A00("ADMINED_ADDITIONAL_PROFILE", 2);
        Pi1 pi1A004 = A00("ADV_PRO_UPSELL", 3);
        Pi1 pi1A005 = A00("AGGREGATED_BIRTHDAY", 4);
        Pi1 pi1A006 = A00("ARCHIVED", 5);
        Pi1 pi1A007 = A00("BIRTHDAY", 6);
        Pi1 pi1A008 = A00("BUCKET_LEVEL_FEEDBACK", 7);
        Pi1 pi1A009 = A00("CHANNEL", 8);
        Pi1 pi1A0010 = A00("CONTACT_IMPORTER", 9);
        Pi1 pi1A0011 = A00("CONVERSATION_STARTER", 10);
        Pi1 pi1A0012 = A00("EVENT", 11);
        Pi1 pi1A0013 = A00("FRIENDVERSARY", 12);
        Pi1 pi1A0014 = A00("FRIEND_COMMENTS", 13);
        Pi1 pi1A0015 = A00("FRIEND_REQUEST", 14);
        Pi1 pi1A0016 = A00("GOODWILL", 15);
        Pi1 pi1A0017 = A00("GROUP", 16);
        Pi1 pi1A0018 = A00("GROUP_PALS", 17);
        Pi1 pi1A0019 = A00("HIGHLIGHT", 18);
        Pi1 pi1A0020 = A00("INCOMING_POKES", 19);
        Pi1 pi1A0021 = A00("INSTAGRAM", 20);
        Pi1 pi1A0022 = A00("LOCAL_EVENT_RSVP", 21);
        Pi1 pi1A0023 = A00("LOCAL_TRENDING_EVENTS", 22);
        Pi1 pi1A0024 = A00("MEMORIES", 23);
        Pi1 pi1A0025 = A00("MESSENGER_THREAD", 24);
        Pi1 pi1A0026 = A00("MOMENTS", 25);
        Pi1 pi1A0027 = A00("MULTI_AUTHOR", 26);
        Pi1[] pi1Arr = new Pi1[42];
        System.arraycopy(new Pi1[]{A00("MUSIC_MIXTAPE", 27), A00("NEWSFEED", 28), A00("NEW_FRIENDSHIP", 29), A00("NUX_PROFILE_PICTURE_POG", 30), A00("ONLINE_NOW", 31), A00("PAGE", 32), A00("PAGE_PALS", 33), A00("PRODUCTION_POG", 34), A00("PYMK", 35), A00("PYMK_PROFILE_FORWARD", 36), A00("SCHOOL_COMMUNITY", 37), A00("TOPIC", 38), A00("TOP_CONTENT", 39), A00("UNREAD_MESSAGES", 40), A00("USER", 41)}, C18O.A1X(new Pi1[]{pi1A00, pi1A002, pi1A003, pi1A004, pi1A005, pi1A006, pi1A007, pi1A008, pi1A009, pi1A0010, pi1A0011, pi1A0012, pi1A0013, pi1A0014, pi1A0015, pi1A0016, pi1A0017, pi1A0018, pi1A0019, pi1A0020, pi1A0021, pi1A0022, pi1A0023, pi1A0024, pi1A0025, pi1A0026, pi1A0027}, pi1Arr) ? 1 : 0, pi1Arr, 27, 15);
        A00 = pi1Arr;
    }

    public Pi1(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static Pi1 A00(String str, int i) {
        return new Pi1(str, i, str);
    }

    public static Pi1 valueOf(String str) {
        return (Pi1) Enum.valueOf(Pi1.class, str);
    }

    public static Pi1[] values() {
        return (Pi1[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
