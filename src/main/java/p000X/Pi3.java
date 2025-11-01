package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pi3 {
    public static final /* synthetic */ Pi3[] A00;
    public static final Pi3 A01;
    public static final Pi3 A02;
    public final String serverValue;

    static {
        Pi3[] pi3Arr = new Pi3[154];
        Pi3 pi3A00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A02 = pi3A00;
        System.arraycopy(new Pi3[]{pi3A00, A00("ACTIVATE_OFFER", 1), A00("ADD_TO_CART", 2), A00("APPLY_NOW", 3), A00("ASK_ABOUT_SERVICES", 4), A00("ASK_FOR_MORE_INFO", 5), A00("AUDIO_CALL", 6), A00("BET_NOW", 7), A00("BLOOD_DONATIONS", 8), A00("BOOK_A_CONSULTATION", 9), A00("BOOK_NOW", 10), A00("BOOK_TEST_DRIVE", 11), A00("BOOK_TRAVEL", 12), A00("BROWSE_SHOP", 13), A00("BUY", 14), A00("BUY_NOW", 15), A00("BUY_TICKETS", 16), A00("BUY_VIA_MESSAGE", 17), A00("CALL", 18), A00("CALL_ME", 19), A00("CALL_NOW", 20), A00("CHAT_ON_WHATSAPP", 21), A00("CHAT_WITH_US", 22), A00("CHECK_AVAILABILITY", 23), A00("CIVIC_ACTION", 24), A00("CLAIM_OFFER", 25), A00("CONFIRM", 26)}, 0, pi3Arr, 0, 27);
        System.arraycopy(new Pi3[]{A00("CONTACT", 27), A00("CONTACT_US", 28), A00("DIAL_CODE", 29), A00("DONATE", 30), A00("DONATE_NOW", 31), A00("DOWNLOAD", 32), A00("EMAIL_NOW", 33), A00("EVENT_RSVP", 34), A00("EXPLORE_MORE", 35), A00("FIND_A_GROUP", 36), A00("FIND_OUT_MORE", 37), A00("FIND_YOUR_GROUPS", 38), A00("FOLLOW_NEWS_STORYLINE", 39), A00("FOLLOW_PAGE", 40), A00("FOLLOW_USER", 41), A00("GET_A_QUOTE", 42), A00("GET_DETAILS", 43), A00("GET_DIRECTIONS", 44), A00("GET_EVENT_TICKETS", 45), A00("GET_IN_TOUCH", 46), A00("GET_MOBILE_APP", 47), A00("GET_OFFER", 48), A00("GET_OFFER_VIEW", 49), A00("GET_PROMOTIONS", 50), A00("GET_QUOTE", 51), A00("GET_SHOWTIMES", 52), A00("GET_STARTED", 53)}, 0, pi3Arr, 27, 27);
        Pi3 pi3A002 = A00("GIVE_FREE_RIDES", 54);
        Pi3 pi3A003 = A00("GO_LIVE", 55);
        Pi3 pi3A004 = A00("IMAGINE", 56);
        Pi3 pi3A005 = A00("INQUIRE_NOW", 57);
        Pi3 pi3A006 = A00("INSTAGRAM_MESSAGE", 58);
        Pi3 pi3A007 = A00("INSTALL_APP", 59);
        Pi3 pi3A008 = A00("INSTALL_FREE_MOBILE_APP", 60);
        Pi3 pi3A009 = A00("INSTALL_MOBILE_APP", 61);
        Pi3 pi3A0010 = A00("INTERESTED", 62);
        Pi3 pi3A0011 = A00("JOBS_APPLY_NOW", 63);
        Pi3 pi3A0012 = A00("JOIN_CHANNEL", 64);
        Pi3 pi3A0013 = A00("JOIN_GROUP", 65);
        Pi3 pi3A0014 = A00("LEARN_MORE", 66);
        Pi3 pi3A0015 = A00("LIKE_PAGE", 67);
        Pi3 pi3A0016 = A00("LINK_CARD", 68);
        Pi3 pi3A0017 = A00("LISTEN_MUSIC", 69);
        Pi3 pi3A0018 = A00("LISTEN_NOW", 70);
        Pi3 pi3A0019 = A00("LOYALTY_LEARN_MORE", 71);
        Pi3 pi3A0020 = A00("MAKE_AN_APPOINTMENT", 72);
        Pi3 pi3A0021 = A00("MESSAGE_PAGE", 73);
        Pi3 pi3A0022 = A00("MESSAGE_USER", 74);
        Pi3 pi3A0023 = A00("MISSED_CALL", 75);
        Pi3 pi3A0024 = A00("MOBILE_DOWNLOAD", 76);
        Pi3 pi3A0025 = A00("MOMENTS", 77);
        Pi3 pi3A0026 = A00("NO_BUTTON", 78);
        A01 = pi3A0026;
        System.arraycopy(new Pi3[]{pi3A002, pi3A003, pi3A004, pi3A005, pi3A006, pi3A007, pi3A008, pi3A009, pi3A0010, pi3A0011, pi3A0012, pi3A0013, pi3A0014, pi3A0015, pi3A0016, pi3A0017, pi3A0018, pi3A0019, pi3A0020, pi3A0021, pi3A0022, pi3A0023, pi3A0024, pi3A0025, pi3A0026, A00("OPEN_INSTANT_APP", 79), A00("OPEN_LINK", 80)}, 0, pi3Arr, 54, 27);
        System.arraycopy(new Pi3[]{A00("OPEN_MESSENGER_EXT", 81), A00("OPEN_MOVIES", 82), A00("ORDER_NOW", 83), A00("PAY_OR_REQUEST", 84), A00("PAY_TO_ACCESS", 85), A00("PLAY", 86), A00("PLAY_GAME", 87), A00("PLAY_GAME_ON_FACEBOOK", 88), A00("PRE_REGISTER", 89), A00("PURCHASE_GIFT_CARDS", 90), A00("RAISE_MONEY", 91), A00("RECORD_NOW", 92), A00("REFER_FRIENDS", 93), A00("REGISTER_NOW", 94), A00("REMIND_ME", 95), A00("REQUEST_TIME", 96), A00("SAVE", 97), A00("SAVE_OFFER", 98), A00("SAY_THANKS", 99), A00("SEARCH", 100), A00("SEARCH_MORE", 101), A00("SEE_DETAILS", 102), A00("SEE_MENU", 103), A00("SEE_MORE", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), A00("SEE_OFFER", 105), A00("SEE_SHOP", 106), A00("SELL_NOW", 107)}, 0, pi3Arr, 81, 27);
        System.arraycopy(new Pi3[]{A00("SEND_A_GIFT", MinidumpReader.MODULE_FULL_SIZE), A00("SEND_GIFT", 109), A00("SEND_GIFT_MONEY", 110), A00("SEND_INVITES", 111), A00("SEND_TIP", 112), A00("SEND_UPDATES", 113), A00("SHARE", 114), A00("SHOP_NOW", 115), A00("SHOP_WITH_AI", 116), A00("SIGN_UP", 117), A00("SOTTO_SUBSCRIBE", 118), A00("START_ORDER", 119), A00("SUBSCRIBE", HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), A00("SWIPE_UP_PRODUCT", 121), A00("SWIPE_UP_SHOP", 122), A00("TRY_DEMO", 123), A00("TRY_IN_CAMERA", 124), A00("TRY_IT", AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), A00("TRY_NOW", 126), A00("TRY_ON", StringTreeSet.OFFSET_BASE_ENCODING), A00("TRY_ON_WITH_AI", 128), A00("UNLIKE_PAGE", 129), A00("UPDATE_APP", 130), A00("USE_APP", 131), A00("USE_MOBILE_APP", 132), A00("VIDEO_ANNOTATION", 133), A00("VIDEO_CALL", 134)}, 0, pi3Arr, MinidumpReader.MODULE_FULL_SIZE, 27);
        System.arraycopy(new Pi3[]{A00("VIEW_CART", 135), A00("VIEW_CHANNEL", 136), A00("VIEW_INSTAGRAM_PROFILE", 137), A00("VIEW_IN_CART", 138), A00("VIEW_PRODUCT", 139), A00("VIEW_RESUME", 140), A00("VISIT_PAGES_FEED", 141), A00("VISIT_PROFILE", 142), A00("VISIT_WEBSITE", 143), A00("VISIT_WORLD", 144), A00("VOTE_NOW", 145), A00("WATCH_APP_UPGRADE", 146), A00("WATCH_LIVE_VIDEO", 147), A00("WATCH_MORE", 148), A00("WATCH_MUSIC_VIDEO", 149), A00("WATCH_VIDEO", MapboxConstants.ANIMATION_DURATION_SHORT), A00("WHATSAPP_LINK", 151), A00("WHATSAPP_MESSAGE", 152), A00("WOODHENGE_SUPPORT", 153)}, 0, pi3Arr, 135, 19);
        A00 = pi3Arr;
    }

    public Pi3(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static Pi3 A00(String str, int i) {
        return new Pi3(str, i, str);
    }

    public static Pi3 valueOf(String str) {
        return (Pi3) Enum.valueOf(Pi3.class, str);
    }

    public static Pi3[] values() {
        return (Pi3[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
