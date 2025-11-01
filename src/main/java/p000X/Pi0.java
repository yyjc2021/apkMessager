package p000X;

/* loaded from: classes10.dex */
public final class Pi0 extends Enum {
    public static final /* synthetic */ Pi0[] A00;
    public static final Pi0 A01;
    public final String serverValue;

    static {
        Pi0 pi0A00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = pi0A00;
        Pi0 pi0A002 = A00("AD_DWELL_TIME", 1);
        Pi0 pi0A003 = A00("ATTACHMENT_TAP", 2);
        Pi0 pi0A004 = A00("CLICK_TO_MESSENGER", 3);
        Pi0 pi0A005 = A00("CLICK_TO_PROFILE", 4);
        Pi0 pi0A006 = A00("COLLABORATIVE_POST_SWIPE", 5);
        Pi0 pi0A007 = A00("COMMENT", 6);
        Pi0 pi0A008 = A00("COMMENT_BUTTON_TAP", 7);
        Pi0 pi0A009 = A00("CTM_BOTTOM_SHEET_CLOSE", 8);
        Pi0 pi0A0010 = A00("DWELL_TIME", 9);
        Pi0 pi0A0011 = A00("EVENT_RSVP", 10);
        Pi0 pi0A0012 = A00("FEED_OCCLUSION", 11);
        Pi0 pi0A0013 = A00("HIDE_AD", 12);
        Pi0 pi0A0014 = A00("IAW_CLOSE", 13);
        Pi0 pi0A0015 = A00("LEAD_GEN_FORM_MULTI_SUBMIT_RENDER", 14);
        Pi0 pi0A0016 = A00("LEAD_GEN_FORM_OPEN", 15);
        Pi0 pi0A0017 = A00("LEAD_GEN_FORM_SUBMIT", 16);
        Pi0 pi0A0018 = A00("LEAD_GEN_FORM_XOUT", 17);
        Pi0 pi0A0019 = A00("LIKE", 18);
        Pi0 pi0A0020 = A00("LOVE", 19);
        Pi0 pi0A0021 = A00("OUTBOUND_TAP", 20);
        Pi0 pi0A0022 = A00("PERMALINK", 21);
        Pi0 pi0A0023 = A00("PERMALINK_AD_DWELL_TIME", 22);
        Pi0 pi0A0024 = A00("PHOTO_TAP", 23);
        Pi0 pi0A0025 = A00("PREFERENCE_SIGNAL_IMPRESSION", 24);
        Pi0 pi0A0026 = A00("PREFERENCE_SIGNAL_LESS_TAP", 25);
        Pi0 pi0A0027 = A00("PREFERENCE_SIGNAL_MORE_TAP", 26);
        Pi0[] pi0Arr = new Pi0[40];
        System.arraycopy(new Pi0[]{A00("REACT", 27), A00("RESHARE_WITH_REACTION", 28), A00("SAVE", 29), A00("SCREENSHOT", 30), A00("SEND_FEED_MESSAGE", 31), A00("SEND_MESSENGER_MESSAGE", 32), A00("SHARE", 33), A00("SHOW_QUILT_STORY_LEVEL_CTA", 34), A00("STORY_INDEX_IMPRESSION", 35), A00("UNCONNECTED_GROUP_CONTENT_HEADER_JOIN", 36), A00("VIDEO_PLAY", 37), A00("VIDEO_WATCH_TIME_ELAPSED", 38), A00("X_OUT", 39)}, C18O.A1X(new Pi0[]{pi0A00, pi0A002, pi0A003, pi0A004, pi0A005, pi0A006, pi0A007, pi0A008, pi0A009, pi0A0010, pi0A0011, pi0A0012, pi0A0013, pi0A0014, pi0A0015, pi0A0016, pi0A0017, pi0A0018, pi0A0019, pi0A0020, pi0A0021, pi0A0022, pi0A0023, pi0A0024, pi0A0025, pi0A0026, pi0A0027}, pi0Arr) ? 1 : 0, pi0Arr, 27, 13);
        A00 = pi0Arr;
    }

    public Pi0(String str, int i, String str2) {
        super(str, i);
        this.serverValue = str2;
    }

    public static Pi0 A00(String str, int i) {
        return new Pi0(str, i, str);
    }

    public static Pi0 valueOf(String str) {
        return (Pi0) Enum.valueOf(Pi0.class, str);
    }

    public static Pi0[] values() {
        return (Pi0[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
