package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Paint;
import android.os.BaseBundle;
import android.util.Log;
import android.view.View;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.interfaces.DeviceConfig;
import com.facebook.common.dextricks.Constants;
import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.privacy.e2ee.backuprestore.VestaBackupKeypairRestoreModule;
import com.facebook.xapp.messaging.polls.model.PollDetails;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import com.facebookpay.offsite.models.message.PriceTableAnnotation$Companion;
import com.google.common.collect.ImmutableList;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.RyZ */
/* loaded from: classes11.dex */
public abstract class AbstractC56226RyZ {
    public static float A00(View view, float f) {
        return ((float) (Math.sqrt(Math.pow(view.getMeasuredWidth() / 2.0f, 2.0d) + Math.pow(view.getMeasuredHeight() / 2.0f, 2.0d)) / (f / 2.0f))) * 4.0f;
    }

    public static float A01(float[] fArr, float f, float f2, float f3) {
        return (fArr[1] * f) + (fArr[4] * f2) + (fArr[7] * f3);
    }

    public static float A02(float[] fArr, float f, float f2, float f3) {
        return (fArr[2] * f) + (fArr[5] * f2) + (fArr[8] * f3);
    }

    public static float A03(float[] fArr, float f, float f2, float f3) {
        return (fArr[0] * f) + (fArr[3] * f2) + (fArr[6] * f3);
    }

    public static int A04(float f, int i, int i2) {
        if (i != Integer.MAX_VALUE) {
            return Math.round(Math.max(i - i2, 0) / f);
        }
        return Integer.MAX_VALUE;
    }

    public static int A05(int i) {
        if (i <= 0) {
            return 0;
        }
        long[] jArr = AbstractC42111su.A00;
        return Math.max(7, (-1) >>> Integer.numberOfLeadingZeros(i));
    }

    public static int A06(int i, int[] iArr) {
        return iArr[i + 4] + Integer.bitCount(iArr[i + 1] >> 28);
    }

    public static int A07(InterfaceC10960Sg interfaceC10960Sg, Object obj) {
        return interfaceC10960Sg.AEi(obj) ? 4 : 2;
    }

    public static int A08(InterfaceC10960Sg interfaceC10960Sg, Object obj) {
        return interfaceC10960Sg.AEi(obj) ? 32 : 16;
    }

    public static int A09(InterfaceC10960Sg interfaceC10960Sg, Object obj) {
        return interfaceC10960Sg.AEi(obj) ? 256 : 128;
    }

    public static int A0A(InterfaceC10960Sg interfaceC10960Sg, Object obj) {
        if (interfaceC10960Sg.AEi(obj)) {
            return EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        }
        return 1024;
    }

    public static int A0B(InterfaceC10960Sg interfaceC10960Sg, Object obj) {
        return interfaceC10960Sg.AEi(obj) ? Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET : Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
    }

    public static int A0C(InterfaceC10960Sg interfaceC10960Sg, Object obj) {
        return interfaceC10960Sg.AEg(obj) ? 32 : 16;
    }

    public static int A0D(InterfaceC10960Sg interfaceC10960Sg, Object obj) {
        return interfaceC10960Sg.AEg(obj) ? 256 : 128;
    }

    public static int A0E(InterfaceC10960Sg interfaceC10960Sg, Object obj) {
        if (interfaceC10960Sg.AEg(obj)) {
            return EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        }
        return 1024;
    }

    public static int A0F(InterfaceC10960Sg interfaceC10960Sg, Object obj) {
        return interfaceC10960Sg.AEg(obj) ? Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET : Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
    }

    public static int A0G(InterfaceC10960Sg interfaceC10960Sg, Object obj) {
        return interfaceC10960Sg.AEg(obj) ? 131072 : 65536;
    }

    public static int A0H(InterfaceC10960Sg interfaceC10960Sg, boolean z) {
        return interfaceC10960Sg.AEh(z) ? 256 : 128;
    }

    public static int A0I(InterfaceC10960Sg interfaceC10960Sg, boolean z) {
        if (interfaceC10960Sg.AEh(z)) {
            return EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        }
        return 1024;
    }

    public static int A0J(InterfaceC10960Sg interfaceC10960Sg, boolean z) {
        return interfaceC10960Sg.AEh(z) ? 131072 : 65536;
    }

    public static int A0K(AbstractC187648sH abstractC187648sH) {
        C24750yX.A0G(abstractC187648sH, 0);
        return abstractC187648sH.A0B("__typename").hashCode();
    }

    public static int A0L(Object obj) {
        if (obj != null) {
            return 527 + obj.hashCode();
        }
        return 17;
    }

    public static int A0M(Buffer buffer) {
        return (int) (buffer.capacity() * 8);
    }

    public static int A0N(List list, float f, int i, int i2, int i3) {
        return Math.round(i * f) + i2 + ((list.size() - 1) * i3);
    }

    public static int A0O(byte[] bArr, int i, int i2, int i3, int i4) {
        return ((i2 & 255) << 24) | ((i3 & 255) << 16) | ((i4 & 255) << 8) | (bArr[i] & 255);
    }

    public static int A0P(long[] jArr) {
        C24750yX.A0G(jArr, 0);
        int length = jArr.length - 1;
        int i = length - 1;
        jArr[i] = (jArr[i] & 72057594037927935L) | (-72057594037927936L);
        jArr[length] = jArr[0];
        return length;
    }

    public static long A0Q(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & KeyPairVersion.UINT32MAX) | (Float.floatToRawIntBits(f) << 32);
    }

    public static long A0R(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & KeyPairVersion.UINT32MAX) | (Float.floatToRawIntBits(f) << 32);
    }

    public static long A0S(float f, float f2) {
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & KeyPairVersion.UINT32MAX);
    }

    public static long A0T(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & KeyPairVersion.UINT32MAX) | (Float.floatToRawIntBits(f) << 32);
    }

    public static Cursor A0U(SQLiteOpenHelper sQLiteOpenHelper, Object[] objArr) {
        return sQLiteOpenHelper.getWritableDatabase().rawQuery((String) objArr[5], (String[]) objArr[6]);
    }

    public static C59779TxW A0V(C59779TxW c59779TxW) {
        return c59779TxW == null ? new C59779TxW(new AbstractC58722TbZ[16]) : c59779TxW;
    }

    public static S5Y A0W(SnapshotStateList snapshotStateList) {
        AbstractC57288SkM abstractC57288SkM = snapshotStateList.A00;
        C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return (S5Y) TWG.A08((S5Y) abstractC57288SkM);
    }

    public static DeviceConfig A0X(Boolean bool, Boolean bool2) {
        return new DeviceConfig(0.164483d, -0.36323d, 0.80041d, 0.502167d, 0.493978d, 3.141592653589793d, 0.0d, 0.0d, DeviceConfig.DEFAULT_SKIP_ATTITUDE_INPUT, 0.0d, bool, bool2, "", bool2);
    }

    public static DeviceConfig A0Y(Boolean bool, Boolean bool2) {
        return new DeviceConfig(0.12342d, -0.239387d, 0.782055d, 0.504487d, 0.501609d, 3.141592653589793d, 0.0d, 0.0d, DeviceConfig.DEFAULT_SKIP_ATTITUDE_INPUT, 0.02d, bool, bool2, "", bool2);
    }

    public static C58942lE A0Z() {
        return new C58942lE("type", (byte) 8, (short) 1);
    }

    public static C58942lE A0a() {
        return new C58942lE("irisTags", (byte) 15, (short) 1015);
    }

    public static C58942lE A0b() {
        return new C58942lE("newContext", (byte) 12, (short) 2);
    }

    public static PollDetails A0c(PollDetails pollDetails, Iterable iterable, Iterable iterable2, Iterable iterable3) {
        boolean z = pollDetails.A0A;
        boolean z2 = pollDetails.A0B;
        long j = pollDetails.A02;
        String str = pollDetails.A08;
        Long l = pollDetails.A07;
        String str2 = pollDetails.A09;
        long j2 = pollDetails.A03;
        int i = pollDetails.A00;
        int i2 = pollDetails.A01;
        ImmutableList immutableListA00 = AbstractC07670Bu.A00(iterable);
        C2N6.A07(immutableListA00, "voterIds");
        ImmutableList immutableListA002 = AbstractC07670Bu.A00(iterable2);
        C2N6.A07(immutableListA002, "voterNames");
        ImmutableList immutableListA003 = AbstractC07670Bu.A00(iterable3);
        C2N6.A07(immutableListA003, "voterUris");
        return new PollDetails(immutableListA00, immutableListA002, immutableListA003, l, str, str2, i, i2, j, j2, z, z2);
    }

    public static HOZ A0d(C1YE c1ye) {
        c1ye.A05("messaging.threadsettings.actionbutton.ActionButtonInterfaceSpec", "onClick");
        c1ye.A00();
        return null;
    }

    public static IllegalStateException A0e(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        C18960nH.A0E("AbstractDAOItem", stackTraceString);
        return new IllegalStateException(AbstractC10760Rg.A0Z("Can't access DAO when it is already closed: ", stackTraceString));
    }

    public static String A0f(int i) {
        switch (i) {
            case 12288:
                return "EGL_SUCCESS";
            case 12289:
                return "EGL_NOT_INITIALIZED";
            case 12290:
                return "EGL_BAD_ACCESS";
            case 12291:
                return "EGL_BAD_ALLOC";
            case 12292:
                return "EGL_BAD_ATTRIBUTE";
            case 12293:
                return "EGL_BAD_CONFIG";
            case 12294:
                return "EGL_BAD_CONTEXT";
            case 12295:
                return "EGL_BAD_CURRENT_SURFACE";
            case 12296:
                return "EGL_BAD_DISPLAY";
            case 12297:
                return "EGL_BAD_MATCH";
            case 12298:
                return "EGL_BAD_NATIVE_PIXMAP";
            case 12299:
                return "EGL_BAD_NATIVE_WINDOW";
            case 12300:
                return "EGL_BAD_PARAMETER";
            case 12301:
                return "EGL_BAD_SURFACE";
            case 12302:
                return "EGL_CONTEXT_LOST";
            default:
                return AbstractC10760Rg.A0Z("0x", Integer.toHexString(i));
        }
    }

    public static StringBuilder A0g(String str, int i, boolean z) {
        StringBuilder sb = new StringBuilder(str.length() + 84);
        sb.append("MLKitLoggingOptions{libraryName=");
        sb.append(str);
        sb.append(", enableFirelog=");
        sb.append(z);
        sb.append(", firelogEventType=");
        sb.append(i);
        return sb;
    }

    public static HashSet A0h() {
        return AbstractC23750vr.A05("ACCESS_AND_USE", "ACCESS_TYPE", "AGE_RATING_EXPLANATION", "AVAILABLE_COUNTRIES", "COMPATIBILITY", "CONTRACT_DURATION", "FILE_TYPE", "IN_APP_PURCHASES", "LANGUAGES", "PLEASE_NOTE", "PRIVACY_PRACTICES", "PUBLISHER_CONTACT_EMAIL", "PUBLISHER_CONTACT_PHONE", "PUBLISHER_INFO", "SUPPLEMENTARY_DATA_POLICY", "SUPPLEMENTARY_TERMS_OF_SERVICE", "TRACKING", "UPDATE_INTENT");
    }

    public static HashSet A0i() {
        return AbstractC23750vr.A05("CREATOR_SEEDING_BANNER", "DAF_DISCLAIMER", "DIGITAL_COMMERCE_EQUIVALENT_MONTHLY_PRICE_NOTICE", "DIGITAL_COMMERCE_FOOTER_LEGAL_DISCLAIMER", "DIGITAL_COMMERCE_OMNIBUS_DIRECTIVE", "DIGITAL_COMMERCE_PRICE_TABLE_LEGAL_NOTICE", "DIGITAL_COMMERCE_PURCHASE_CONSENT", "EMAIL_SHARING", "GIFT_AID", "IG_DONATION_PRIVACY_SELECTOR", "MATCH_BANNER", "MONTHLY_DONATION_BANNER", "NON_PROFIT_MISSION_BANNER", "PAYMENT_BREAKDOWN_SECTION", "PRIVACY_SELECTOR", "SHOP_ORDER_SUMMARY", "TAX_EMAIL");
    }

    public static HashSet A0j() {
        return AbstractC23750vr.A05("DAWN_INBOX", "INBOX", "MK_ACTIVITY_CENTER", "MK_ACTIVITY_CENTER_SECTION_1", "MK_ACTIVITY_CENTER_SECTION_2", "MK_ACTIVITY_CENTER_SECTION_3", "MK_DAWN_ACTIVITIES_IN_THREAD", "MK_DAWN_ACTIVITIES_IN_THREAD_CONSTRAINED", "MK_DAWN_ACTIVITY_CENTER", "MK_USER_CONNECTION_SEARCH", "SIERRA_GAME_CENTER", "SIERRA_GAME_FEATURED", "SIERRA_GAME_ONE_PLAYER", "SIERRA_GAME_TWO_PLAYER", "THREAD");
    }

    public static HashSet A0k() {
        return AbstractC23750vr.A05("CHATS_FOR_GROUPS_MESSAGE", "COMMUNITY_VOICE_STATUS_UPDATE_POST", "GENERIC_COMMENT", "GROUP_CHALLENGE", "GROUP_COMMENT", "GROUP_DIRECT_MESSAGE_THREAD", "GROUP_EVENT", "GROUP_MESSENGER_CALL_INVITE_LINK", "GROUP_MESSENGER_GROUP_CHAT", "GROUP_MOMENT", "GROUP_POST", "GROUP_STORY", "POLL_OPTION", "STORY_CARD");
    }

    public static HashSet A0l() {
        return AbstractC23750vr.A05("COMPLETED", "COMPLETED_BY_OTHER_ADMIN", "COMPLETED_PENDING_DOCUMENT_REVIEW", "COMPLETED_PENDING_KYM", "FE_DOCUMENT_UPLOAD", "FE_UPDATE_CONTACT_INFO", "FE_UPDATE_CONTACT_INFO_JURISTIC", "INIT", "JURISTIC_ADDITIONAL_DOCUMENTS", "JURISTIC_REJECTED", "MMA_LINK_PAYMENT_ACCOUNT", "MMA_UPLOAD_DOCUMENT", "NEED_MORE_DOCUMENTS", "ONBOARDING_RESET_BY_KBANK", "REJECTED", "SET_SHOP_TYPE", "VERIFY_OTP");
    }

    public static HashSet A0m() {
        return AbstractC23750vr.A05("ENGINEERING", "FALLBACK_TEST", "MAINLINE_CI", "MOBICA_DEV", "OFFSHORE_TEST", "PLAYGROUND", "POISON", "PORTAL_3P_RETAIL_2P0_CHANNEL", "PORTAL_ALPHA_CANARY", "PORTAL_APPLAUSE_DATA_COLLECTION", "PORTAL_BETA_CANARY", "PORTAL_DF_PROD_HOTFIX", "PORTAL_KTLO_TESTING", "PORTAL_OTA_ALPHA", "PORTAL_OTA_BETA", "PORTAL_PRIVACY_QA", "PROD_RESTRICTED", "QA", "QA_MILESTONE_TESTS", "SIGMA_FORCED", "SOAK", "UNASSIGNED");
    }

    public static HashSet A0n() {
        return AbstractC23750vr.A05("BUTTON", "CALL_TO_ACTION_CELL", "DEFAULT", "DROPDOWN_MENU_ITEM", "DROPDOWN_MENU_SELECTED_ITEM", "EPISODE_LIST_CELL", "HEADER_PILL", "HERO_AUTOPLAY", "HERO_THUMBNAIL", "IG_GRID_ITEM", "POSTER_THUMBNAIL", "PRIMARY_BUTTON", "REELS_CELL", "REELS_INTEREST_TOPIC", "SQUARE_THUMBNAIL", "VIDEO_ITEM_AUTOPLAY", "VIDEO_LIST_CELL", "VIDEO_LIST_CELL_WITH_PROGRESS_BAR");
    }

    public static HashSet A0o() {
        return AbstractC23750vr.A05("BADGE_ANNOUNCEMENT", "BUY_MOVIE_TICKET", "COMMERCE_INTEREST", "CREATOR_KIT_CUSTOM_REACTION", "DONATE", "FAN_FUNDING_OTP", "FAN_FUNDING_SUBSCRIBE", "FAN_SUPPORT", "FRONT_ROW", "LINK_PROMOTION", "LIVE_ABOUT", "LIVE_CLIPPING", "LIVE_QA", "MESSAGE_ME", "PINNED_PRODUCTS", "SUPPORTER_ONLY_GAME", "TOGGLE_DONATE", "USER_INITIATED_AD", "VIEWER_REQUEST_TO_JOIN");
    }

    public static HashSet A0p() {
        return AbstractC23750vr.A05("ACTIVE_FAVORITE", "BIRTHDAY", "GOOGLE_ACCOUNT", "GOOGLE_PHOTOS_ALBUM", "HIDDEN_PHOTOS", "INSTAGRAM_ACCOUNT", "INSTAGRAM_ALBUM", "INSTAGRAM_UPSELL", "MEDIA_BY_OWNER_QUERY", "MEDIA_FROM_FAVORITES_QUERY", "MEDIA_OF_OWNER_QUERY", "PHOTOS_HUB_ALBUM", "PHOTOS_HUB_PENDING_ALBUM", "PHOTOS_HUB_SHARED_ALBUM", "PORTAL_ALBUM", "PORTAL_PHOTOBOOTH_ALBUM", "PORTAL_SHARED_ALBUM", "SHARED_ALBUMS_UPSELL", "TRANSITION_SPEED", "USER_ALBUM", "WEATHER");
    }

    public static HashSet A0q() {
        return AbstractC23750vr.A05("AUDIO_CONTROL_FLOATING", "AUDIO_MUTED", "BACK_BUTTON_FILL_STYLE", "DISPLAY_FDS_CTA_BUTTON", "ENABLE_SWIPE_TO_OPEN", "FORCE_DISABLE_SWIPE_TO_OPEN", "MINISHOP_COLLECTION", "MINISHOP_ITEMS_FOR_YOU_SEE_ALL", "MINISHOP_RECENTLY_VIDEWED_SEE_ALL", "MINISHOP_SORT_FILTER_PILL_DISPLAY", "MINISHOP_STOREFRONT", "MINISHOP_THEME", "MINISHOP_YOUR_ITEMS", "NEW_PRODUCT_GRID", "NO_AUDIO_MODE", "PREFETCH_SWIPE_TO_OPEN_WEBVIEW");
    }

    public static HashSet A0r() {
        return AbstractC23750vr.A05("DO_NOT_USE_NUX_TYPE_FOR_TESTS", "DO_NOT_USE_NUX_TYPE_FOR_TESTS_2", "DO_NOT_USE_NUX_TYPE_FOR_TESTS_3", "DO_NOT_USE_NUX_TYPE_FOR_TESTS_SERVER_OVERRIDE_3", "MESSENGER_KIDS_CMC_KID_UPSELL_TARGETING", "MESSENGER_KIDS_CMC_NUX_FLOW", "MESSENGER_KIDS_DAWN_ANDROID_M2_NUX_FLOW", "MESSENGER_KIDS_DAWN_ANDROID_M3_NUX_FLOW", "MESSENGER_KIDS_FOF_FRIEND_REQUESTS_REMINDER_BANNER", "MESSENGER_KIDS_FOF_KID_UPSELL_TARGETING", "MESSENGER_KIDS_FOF_KID_UPSELL_TARGETING_SERVER_OVERRIDE", "MESSENGER_KIDS_FRIEND_LIST_UPSELL_THREAD_BANNER", "MESSENGER_KIDS_FRIEND_LIST_VISIBILITY_SETTING_BOT_MESSAGE_ELIGIBILITY_ONLY", "MESSENGER_KIDS_FRIEND_LIST_VISIBILITY_SETTING_INTERSTITIAL", "MESSENGER_KIDS_FRIEND_LIST_VISIBILITY_SETTING_ROW_HIGHLIGHT", "MESSENGER_KIDS_FRIEND_LIST_VISIBILITY_SETTING_ROW_PD_HIGHLIGHT", "MESSENGER_KIDS_GDPR_FLOW", "MESSENGER_KIDS_PENDING_KIF_REQUESTS_REMINDER_BANNER", "MESSENGER_KIDS_REACTIONS_AND_REPORTING_INTRO", "MESSENGER_KIDS_SHORTCUT_NUX", "MESSENGER_KIDS_SIERRA_NUX_FLOW");
    }

    public static HashSet A0s() {
        return AbstractC23750vr.A05("ACTIVITY_ACTOR", "ACTIVITY_SUBJECT", "ACTIVITY_SUBJECT_FORMER_MEMBER", "ACTIVITY_TYPE", "ACTIVITY_TYPE_CATEGORY", "ADMIN_ASSIST_CRITERIA", "AUTOMATIC_ACTION", "COMMENT_ACTOR", "DATE_RANGE", "LAST_AND_ACTOR_IS_NOT_VIEWER", "MODERATION_ACTION", "NONE", "THREAD_ID", "WITH_NOTE");
    }

    public static HashSet A0t() {
        return AbstractC23750vr.A05("ALREADY_LOCKED", "FIELD_NOT_SYNCED", "GENERIC_ERROR", "IG_CHECKPOINTED_USER_SYNC_SKIPPED", "IG_NAME_GUARDIAN_EDIT_LIMIT_REACHED", "IG_NAME_VALIDATION_FAILED", "META_VERIFIED_SUBSCRIPTION_PROFILE_LOCKED", "MUST_SYNC_NAME", "NO_FIELDS_TO_SYNC", "PROFILE_PHOTO_UPLOAD_FAILED", "REAUTH_NEEDED", "SECURED_ACTION_REAUTH_NEEDED", "SYNC_FAILED", "UNSYNC_FAILED");
    }

    public static HashSet A0u() {
        return AbstractC23750vr.A05("NO_OP", "OPEN_EVENT", "OPEN_EVENT_GO_WITH_FRIENDS_SHEET", "OPEN_EVENT_GUEST_LIST_GOING", "OPEN_EVENT_GUEST_LIST_MAYBE", "OPEN_EVENT_GUEST_LIST_NOTGOING", "OPEN_EVENT_HOST_LIST", "OPEN_EVENT_LIST_FRIENDS_INVITED", "OPEN_EVENT_PERFORMER_LIST", "OPEN_GROUP", "OPEN_LIST", "OPEN_PAGE", "OPEN_PAGE_CHECKINS", "OPEN_PAGE_FRIEND_CHECKINS", "OPEN_PAGE_FRIEND_RECOMMENDATIONS", "OPEN_PAGE_RECOMMENDATIONS", "OPEN_PROFILE", "OPEN_SAVED_EVENTS", "OPEN_STORY", "OPEN_URL");
    }

    public static HashSet A0v() {
        return AbstractC23750vr.A05("CIVIC", "COVID_MISINFO_HATESPEECH", "COVID_RELATED", "COVID_VACCINE", "GROUP_PRIVACY_ABOUT", "GROUP_PRIVACY_ADMIN", "GROUP_PRIVACY_MEMBER", "GROUP_PRIVACY_MODERATOR", "INVALID", "PROBLEMATIC_GROUPS", "TEST", "TEST_2", "TEST_3", "VACCINE");
    }

    public static HashSet A0w() {
        return AbstractC23750vr.A05("BETWEEN", "CONTAIN", "EQUAL_TO", "FLOAT_NUMBER", "GREATER_THAN", "GREATER_THAN_OR_EQUAL_TO", "IS_DATE", "IS_NUMBER", "LESS_THAN", "LESS_THAN_OR_EQUAL_TO", "MAX_COUNT", "MAX_DATE", "MIN_COUNT", "MIN_DATE", "NOT_BETWEEN", "NOT_CONTAIN", "NOT_EQUAL_TO");
    }

    public static HashSet A0x() {
        return AbstractC23750vr.A05("GROUP_CHATS", "PREDICTED_TO_APPROVE", "PREDICTED_TO_DECLINE", "RECENT_MODERATION_HISTORY", "SIMILAR_DECLINED_LINK", "SIMILAR_DECLINED_PHOTO", "SIMILAR_DECLINED_RESHARE", "SIMILAR_DECLINED_TEXT", "SIMILAR_PENDING_POST_LINK", "SIMILAR_PENDING_POST_PHOTO", "SIMILAR_PENDING_POST_RESHARE", "SIMILAR_PENDING_POST_TEXT", "VIRTUAL_DECLINE", "VIRTUAL_IDENTICAL");
    }

    public static HashSet A0y() {
        return AbstractC23750vr.A05("EVENT_CATEGORY", "EVENT_CUSTOM_FILTER", "EVENT_FEATURE", "EVENT_FLAG", "EVENT_FOLLOWING", "EVENT_LOCATION", "EVENT_PRICE", "EVENT_SORT_BY", "EVENT_TIME", "EVENT_TIME_OF_DAY", "PLACE_CATEGORY", "PLACE_FEATURE", "PLACE_PRICE", "PLACE_SORT_BY", "PLACE_TIME");
    }

    public static HashSet A0z() {
        return AbstractC23750vr.A05("DAWN_ACTIVITIES_IN_THREAD_CONSTRAINED", "DAWN_ACTIVITIES_IN_THREAD_MAIN", "DO_NOT_USE_FALLBACK_TYPE", "DO_NOT_USE_MK_ACTIVITY_CENTER_REDESIGNED_DEFAULT", "MK_ACTIVITY_CENTER_DOGFOODING_GAMES", "MK_ACTIVITY_CENTER_ONE_PLAYER_GAMES", "MK_ACTIVITY_CENTER_REDESIGNED", "MK_ACTIVITY_CENTER_REDESIGNED_TEST", "MK_ACTIVITY_CENTER_TWO_PLAYER_GAMES", "MK_ACTIVITY_CENTER_WHATS_NEW_GAMES", "SIERRA_GAME_CENTER_DOGFOODING_GAMES", "SIERRA_GAME_CENTER_FEATURED_GAMES", "SIERRA_GAME_CENTER_ONE_PLAYER_GAMES", "SIERRA_GAME_CENTER_TWO_PLAYER_GAMES");
    }

    public static HashSet A10() {
        return AbstractC23750vr.A05("CANCELLED", "COMPLETED", "DRAFT", "EXPIRED", "INITED", "IN_CLAIM", "IN_DISPUTE", "IN_PROGRESS", "OFFSITE_PAYMENTS_PENDING_SELLER", "ORDER_CONFIRMED", "PAYMENT_FAILED", "PAYMENT_PROCESSING", "PENDING_SELLER", "RECEIVED", "REFUNDED", "REFUND_FAILED", "REFUND_INSUFFICIENT_FUND", "REFUND_PROCESSING", "RISK_QUEUED", "SHIPPED");
    }

    public static HashSet A11() {
        return AbstractC23750vr.A05("ADS_SUCCESS", "FAILURE", "INTRODUCTION", "PENDING", "PENDING_MANUAL_REVIEW", "REQUEST_ADDRESS", "REQUEST_CC_CVV", "REQUEST_CC_FIRST_SIX", "REQUEST_DATE_OF_BIRTH", "REQUEST_DATE_OF_BIRTH_AND_ADDRESS", "REQUEST_FULL_SSN", "REQUEST_ID_UPLOAD", "REQUEST_LEGAL_NAME", "REQUEST_NAME_AND_DATE_OF_BIRTH", "REQUEST_NAME_AND_DATE_OF_BIRTH_AND_ADDRESS", "REQUEST_NAME_AND_DATE_OF_BIRTH_AND_SSN_LAST_FOUR_AND_ADDRESS", "REQUEST_NATIONAL_ID", "REQUEST_SSN_LAST_FOUR", "REQUEST_VERIFICATION_DOCUMENT", "SUCCESS");
    }

    public static HashSet A12(String str, String str2, Object[] objArr, int i) {
        System.arraycopy(new String[]{str, str2}, i, objArr, 27, 2);
        return AbstractC23750vr.A05(objArr);
    }

    public static Iterator A13(C1EN c1en, Collection collection, int i, int i2) {
        c1en.A0D(i, i2, 8);
        ArrayList arrayList = new ArrayList(collection);
        Collections.reverse(arrayList);
        return arrayList.iterator();
    }

    public static List A14(MZI mzi) {
        List list = (List) mzi.A00(SX7.A0S);
        return list == null ? new ArrayList() : list;
    }

    public static C0zg A15(InterfaceC10960Sg interfaceC10960Sg, int i) {
        interfaceC10960Sg.DCf(i);
        C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
        return new C0zg();
    }

    public static void A16(int i, long[] jArr) {
        int i2 = i >> 3;
        long j = 255 << ((i & 7) << 3);
        jArr[i2] = (jArr[i2] & (j ^ (-1))) | j;
    }

    public static void A17(Paint paint) {
        paint.setColor(-7829368);
        paint.setStrokeWidth(1.0f);
        paint.setPathEffect(null);
    }

    public static void A18(BaseBundle baseBundle, TVm tVm) {
        baseBundle.putLong("time_spent", System.currentTimeMillis() - tVm.A03);
    }

    public static void A19(VestaBackupKeypairRestoreModule.C02371 c02371, String str) {
        VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerAnnotateFailure(836639441, c02371.$loggingId, null, str);
        VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerEnd(836639441, c02371.$loggingId, (short) 3);
    }

    public static void A1A(TsE tsE) {
        tsE.A04 = 2147483647L;
        tsE.A05 = -2147483648L;
    }

    public static void A1B(String str, List list, int i) {
        PollingDraftOption pollingDraftOption = (PollingDraftOption) list.get(i);
        C2N6.A06(pollingDraftOption);
        long j = pollingDraftOption.A02;
        int i2 = pollingDraftOption.A00;
        String str2 = pollingDraftOption.A04;
        boolean z = pollingDraftOption.A07;
        boolean z2 = pollingDraftOption.A08;
        boolean z3 = pollingDraftOption.A09;
        Integer num = pollingDraftOption.A03;
        int i3 = pollingDraftOption.A01;
        HashSet hashSet = new HashSet(pollingDraftOption.A06);
        C2N6.A07(str, "text");
        list.set(i, new PollingDraftOption(num, str2, str, hashSet, i2, i3, j, z, z2, z3));
    }

    public static void A1C(StringBuilder sb, float f) {
        sb.append(f);
        sb.append(", translationX=");
        sb.append(0.0f);
        sb.append(", translationY=");
        sb.append(0.0f);
        sb.append(", shadowElevation=");
        sb.append(0.0f);
        sb.append(", rotationX=");
        sb.append(0.0f);
        sb.append(", rotationY=");
        sb.append(0.0f);
        sb.append(", rotationZ=");
        sb.append(0.0f);
        sb.append(", cameraDistance=");
    }

    public static void A1D(StringBuilder sb, int i, int i2) {
        if (i < i2) {
            sb.append(',');
            sb.append(' ');
        }
    }

    public static boolean A1E(InterfaceC60213UDv interfaceC60213UDv, Snapshot snapshot, UA8 ua8, AbstractC57288SkM abstractC57288SkM, int i) {
        return TUw.A04(interfaceC60213UDv, (S5Y) TWG.A02(snapshot, ua8, abstractC57288SkM), i, true);
    }

    public static boolean A1F(Object obj, StringBuilder sb) {
        sb.append(obj);
        sb.append(", width=");
        sb.append(0);
        sb.append(", height=");
        sb.append(0);
        sb.append(", leftMargin=");
        sb.append(0);
        sb.append(", rightMargin=");
        sb.append(0);
        sb.append(", enableLongPress=");
        return false;
    }

    public static long[] A1G(int i) {
        if (i == 0) {
            return AbstractC42111su.A00;
        }
        int i2 = ((((i + 1) + 7) + 7) & (-8)) >> 3;
        long[] jArr = new long[i2];
        Arrays.fill(jArr, 0, i2, -9187201950435737472L);
        return jArr;
    }

    public static String[] A1H() {
        return new String[]{"COMMUNITY_HELP_VOLUNTEERING_PAGE_QP", "COMPLETION_SCREEN", "CONSUMER_MARKETING", "CONVERSION_CTA", "COVISIT_NOTIF", "CUSTOM_QUESTIONS", "DEEPLINKING", "DETAIL_VIEW", "EMAIL_NOTIFICATION", "EMAIL_NOTIFICATION_JOB_SEARCH_ALERT_USER", "EMAIL_NOTIFICATION_SAVED_SEARCH", "EVENT", "EVENT_REGISTRATION", "EVRGREEN_CMPG", "EXPIRATION_NOTIFICATION", "EXPIRATION_REMINDER_MEGAPHONE", "EXTERNAL_WEBSITE", "FB_BUSINESS_PAGE", "FEED_OPTION", "GOOGLE_JOB_SEARCH", "GROUP_BROWSER_NEWSFEED_CTA", "GROUP_COMPOSER", "GROUP_COMPOSER_MOBILE_SPROUT", "GROUP_COMPOSER_SPROUT", "GROUP_CONVERSION_CTA", "GROUP_CONVERSION_UPSELL", "GROUP_FEATURES_OPT_OUT_NOTIFICATION"};
    }

    public static String[] A1I() {
        return new String[]{"EVENT_CATEGORY", "EVENT_CUSTOM_FILTER_FOLLOWING", "EVENT_CUSTOM_FILTER_FRIENDS", "EVENT_CUSTOM_FILTER_MY_EVENTS", "EVENT_CUSTOM_FILTER_MY_GROUPS", "EVENT_CUSTOM_FILTER_MY_PLACES", "EVENT_FEATURE_FOLLOWING", "EVENT_FEATURE_FRIENDS", "EVENT_FEATURE_MY_EVENTS", "EVENT_FEATURE_TRENDING", "EVENT_FLAG_ONLINE", "EVENT_FLAG_PAID", "EVENT_LOCATION_CHOOSE_LOCATION", "EVENT_SORT_BY_POPULARITY", "EVENT_SORT_BY_RELEVANCE", "EVENT_SORT_BY_TIME", "EVENT_TIME_CHOOSE_DATE", "EVENT_TIME_NEXT_WEEK", "EVENT_TIME_NEXT_WEEKEND", "EVENT_TIME_OF_DAY_ANYTIME", "EVENT_TIME_OF_DAY_DAYTIME", "EVENT_TIME_OF_DAY_EVENING", "EVENT_TIME_OF_DAY_HAPPENING_NOW", "EVENT_TIME_OF_DAY_LATE_NIGHT", "EVENT_TIME_THIS_WEEK", "EVENT_TIME_THIS_WEEKEND", "EVENT_TIME_TODAY"};
    }

    public static String[] A1J() {
        return new String[]{"GAMESHOW_HOW_TO_PLAY", "GAMESHOW_RESULTS", "GAMESHOW_SETTINGS", "GAMES_VIDEO_TOP_WEEKLY_CLIPS_STREAMER", "GROUPS", "GROUPS_TAB", "GROUPS_TAB_ADMINED_GROUPS", "GROUPS_TAB_JOINED_GROUPS", "GYPSJ", "HEARTBEAT", "HOT_COMMENTS", "INTERSTITIAL", "INVITE_TO_LIKE_UPSELL", "JOBS_COMPOSER_UPSELL", "JOBS_HOME_CARD", "JOBS_TAB", "LEAD_GEN", "LEGACY_ABOUT", "LIKED_BY_PAGE", "LIKERS_LIST", "LIVE_SHOPPING", "LIVE_TAB_LIVE_NOW", "LIVE_TAB_PAST_LIVE_VIDEOS", "LIVE_TAB_SCHEDULED_LIVES", "LOCAL_DEV_PLATFORM", "LOYALTY_CARD", "MANAGE_JOBS"};
    }

    public static String[] A1K() {
        return new String[]{"AED", "ARS", "AUD", "BDT", "BOB", "BRL", "CAD", "CHF", "CLP", "CNY", "COP", "CRC", "CZK", "DKK", "DZD", "EGP", "EUR", "GBP", "GTQ", "HKD", "HNL", "HUF", "IDR", "ILS", "INR", "ISK", "JPY"};
    }

    public static String[] A1L() {
        return new String[]{"CHANGE_PIN_CONFIRM_NEW_PIN", "CHANGE_PIN_CREATE_NEW_PIN", "CHANGE_PIN_NEW_PIN_CREATED", "CONFIRM_PIN", "CONNECT_CVV_VERIFICATION", "CONNECT_PAYPAL_VERIFICATION", "CONNECT_PIN_VERIFICATION", "CONNECT_WITH_PIN_AUTH_FAILURE_CVV_FALLBACK", "CONNECT_WITH_PIN_AUTH_FAILURE_PAYPAL_FALLBACK", "CONNECT_WITH_PIN_AUTH_FAILURE_SDC_FALLBACK", "CREATE_BIO", "CREATE_PIN", "DISABLE_BIO_CONFORMATION", "DISABLE_PIN_CONFIRMATION", "FORGOT_PIN_RESET_WITH_PASSWORD", "LEAVE_WITHOUT_ENTERING_CVV_TO_CONNECT_DIALOG", "LEAVE_WITHOUT_ENTERING_PIN_TO_CONNECT_DIALOG", "LEAVE_WITHOUT_LOG_IN_PAYPAL_TO_CONNECT_DIALOG", "LEAVE_WITHOUT_RESETTING_PIN_CONFIRMATION", "PIN_CREATED", "PIN_VERIFY_TO_CHECKOUT", "RESET_CONFIRM_NEW_PIN", "RESET_CREATE_NEW_PIN", "RESET_NEW_PIN_CREATED", "RESET_PIN_WITH_PASSWORD", "SETUP_PIN_TO_CREATE_BIO_CONFIRMATION", "UNABLE_TO_CONNECT_CHECKOUT"};
    }

    public static String[] A1M() {
        return new String[]{"REPLY_TO_THE_OVERSIGHT_BOARD", "REPORTER_SEE_OPTIONS", "RESTRICT_USER", "SEE_ADVERTISER_STANDARDS", "SEE_REPORTED_AD", "SOAP_UNPUBLISH", "TEST", "UNFOLLOW", "UNFRIEND", "UNLIKE", "WHITEHAT_GIVE_TO_CHARITY", "WHITEHAT_INCOMPLETE_FIX", "WHITEHAT_PAYMENT_ISSUE", "WHITEHAT_PAYOUT_DISPUTE", "WHITEHAT_PUBLISH_REQUEST", "WHITEHAT_USE_REOPENING_CREDIT"};
    }

    public static String[] A1N() {
        return new String[]{"BANNER", "BUBBLE", "CONTACT_INFO", "COUPON_CODES", "CUSTOM_EXTENSION", "DEBUG_INFO", "DELIVERY_INFO", "DELIVERY_OPTIONS", "DELIVERY_OPTIONS_GROUP", "DESCRIPTION", "DONATION_OPTIONS", "ENTITY", "FREE_TRIAL", "FREQUENCY_SELECTOR", "INCENTIVES", "ITEM_DETAILS", "ITEM_DETAILS_BY_MERCHANT", "LOYALTY", "NATIONALITY_SELECTOR", PaymentDetailChangeTypes$Companion.OFFERS, "PAYMENT_CREDENTIAL_OPTIONS", "PAY_BUTTON", "PICKUP_LOCATION", "PRICE_SELECTOR", "PRICE_TABLE", "PROMOTIONS_OPT_IN", "PSD_AGREEMENT"};
    }

    public static String[] A1O() {
        return new String[]{"ACCIDENTAL_ORDER", "ADD_REVIEW", "ANOTHER_QUESTION", "ATTACH_NEW_RECEIPT", "BUYER_BUY_AGAIN", "BUYER_DPO_CONTACT_SUPPORT", "BUYER_MP_SEE_RETURN_DETAILS", "BUYER_MP_SEE_SELLER_MESSAGE", "BUYER_ORDER_BYO_RETURN", "BUYER_ORDER_CANCEL", "BUYER_ORDER_CANCEL_REQUEST", "BUYER_ORDER_COPY_ID", "BUYER_ORDER_INQUIRY_RECONTACT_CLAIM", "BUYER_ORDER_RETURN", "BUYER_ORDER_UPDATE", "BUYER_ORDER_UPDATE_REQUEST", "BUYER_RELIST", "BUYER_SEE_RETURN_DETAILS", "BUYER_VISIT_THIS_SHOP", "CANCEL", "CANCEL_REQUEST", "CANCEL_SUBSCRIPTION", "CHANGE_ITEM_QUANTITY", "CHANGE_SHIPPING_ADDRESS", "CHANGE_SUBSCRIPTION_CREDENTIAL", "CHECKOUT_OFFER_STATUS_BUY_FOR_LISTING_PRICE", "CHECKOUT_OFFER_STATUS_MAKE_ANOTHER_OFFER"};
    }

    public static String[] A1P() {
        return new String[]{"AD_CLICK", "ANALYTICS_LOG_EVENT", "APP_NOTIFICATION_OPT_IN_NOTIFICATION", "AR_CAMERA_FIRST", "AUTHORIZE_ASYNC", "AVERAGE_FRAME_TIME", "CAMERA_LOAD_EFFECT_ASYNC", "CAMERA_SHOW_EFFECT_ASYNC", "CAN_CREATE_SHORTCUT_ASYNC", "CG_CONNECTION_ERROR", "CG_RETRY", "CHANGE_CONTEXT_ASYNC", "CLEAR_AVATAR_EFFECTS_ASYNC", "CONTEXT_ADD_PLAYER_ASYNC", "CONTEXT_CHOOSE_ASYNC", "CONTEXT_CREATE_ASYNC", "CONTEXT_MATCH_CREATE_ASYNC", "CONTEXT_MATCH_DATA_FETCH_ASYNC", "CONTEXT_MATCH_DATA_INC_ASYNC", "CONTEXT_MATCH_DATA_SAVE_ASYNC", "CONTEXT_MATCH_END_ASYNC", "CONTEXT_MATCH_FETCH_ASYNC", "CONTEXT_PLAYERS_FETCH_ASYNC", "CONTEXT_SWITCH_ASYNC", "COPLAY_CLEAR_EFFECT_ASYNC", "COPLAY_LOAD_EFFECT_ASYNC", "COPLAY_SHOW_EFFECT_ASYNC"};
    }

    public static String[] A1Q() {
        return new String[]{"PROFILE_PLUS_COMPOSER", "PROFILE_PLUS_COMPOSER_SPROUT", "PROFILE_PLUS_FEATURED_JOBS_UNIT", "PROFILE_PLUS_PROFESSIONAL_HOME", "PROFILE_PLUS_TAB", "PROMOTIONAL_COMPLETE_RESUME_NOTIF", "PROMOTIONAL_HIGH_WAGE_JOBS_NOTIF", "PROMOTIONAL_JOB_GROUP_REENGAGEMENT_NOTIF", "PROMOTIONAL_KEYWORD_SEARCH_NOTIF", "PROMOTIONAL_PROVIDE_LOCATION_NOTIF", "PROMOTIONAL_PROVIDE_TITLE_PREFERENCE_NOTIF", "PROMOTIONAL_REALTIME_NOTIF", "PROMOTIONAL_SAME_CATEGORY_NOTIF", "PROMOTIONAL_SEEKER_REENGAGEMENT_NOTIF", "PROMOTIONAL_STALE_REENGAGEMENT_NOTIF", "QP_FEED", "QR_CODE", "QUICK_PROMOTION", "REJECTION_NOTIFICATION", "REMIND_ME_LATER_NOTIFICATION", "REMOTE_JOBS", "RENEW_POST", "RESUME", "RESUME_BUILDER", "RESUME_BUILDER_COMPLETION_SCREEN", "RESUME_BUILDER_CONVERSION_PREVIEW_SCREEN", "RESUME_HOME_SCREEN"};
    }

    public static String[] A1R() {
        return new String[]{"Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel"};
    }

    public static String[] A1S() {
        return new String[]{"STORY", "SUPPORTER_CONSIDERATION_FLOW", "SUPPORTER_HUB_EMPTY_FEED", "SUPPORTER_HUB_HEADER", "SUPPORTER_HUB_POST", "SUPPORTER_TAB_ANNOUNCEMENT_BOARD", "SYNC_JOBS_CARD", "TALENT_SHOW_CONTESTANTS", "TALENT_SHOW_EPISODES", "TALENT_SHOW_TOP_AUDITIONS", "TALENT_SHOW_TOP_WEEKLY_AUDITIONS", "TALENT_SHOW_UPGRADE_APP", "TALENT_SHOW_USE_MOBILE_APP", "TALENT_SHOW_VOTE_ON_AUDITIONS", "TALENT_SHOW_VOTING_ONLY", "TALENT_SHOW_YOUR_AUDITIONS", "THIRD_PARTY_DELIVERY_LINKS", "THIRD_PARTY_MENU", "TOP_FANS_LIST", "TOP_FANS_WEEKLY_LIST", "UPCOMING_APPOINTMENTS", "UPCOMING_EVENTS", "UPCOMING_EVENTS_LIST", "VACCINE_GENERAL_INFO", "VIDEOS", "VIDEOS_TAB_LEADING_CONTENT", "VIDEOS_TAB_VIDEO_ROW"};
    }

    public static String[] A1T() {
        return new String[]{"M_SUGGESTIONS_CORE", "NAMETAG", "OCR2GO_CREDIT_CARD", "PHOTO_CROP", "PORTAL_ASR", "PORTAL_NLU", "PORTAL_TTS", "PORTAL_WW", "PYTORCH_TEST", "RECOGNITION", "RING_TRY_ON", "SAFECHAT", "SALIENCY", "SCENE_DEPTH", "SCENE_DEPTH_WITH_FALLBACK", "SCENE_UNDERSTANDING", "SEGMENTATION", "SEGMENT_ANYTHING", "SKY_SEGMENTATION", "TARGET_RECOGNITION", "U_TWO_NET", "VIDEO_HIGHLIGHTS", "VIDEO_HIGHLIGHTS_TEMPORAL", "XRAY"};
    }

    public static String[] A1U() {
        return new String[]{"ANALYTICS", "BLOKS", "BRANDING_ELEMENT", "BUNDLE", "BUTTON", "CALL_TO_ACTION_CARD", "CALL_TO_ACTION_CARD_LIST", "CART_BUTTON", "COLOR_PICKER", "COLOR_SELECTOR", "COMPOSITE_BLOCK", "CULTURAL_MOMENT_POPULAR_MEDIA", "DAILY_DIALOGUE_FB_TIPS", "DESTINATION_SOCIAL_UNIT", "DIVIDER", "ELEMENT_GROUP", "EXPANDABLE_SECTION", "FBT_BUTTON", "FEATURED_TILE", "FOOTER", "HEADER", "ICON_ELEMENT", "INSTAGRAM_PRODUCT", "LEAD_GEN_FORM", "LOCAL_IMAGE", "NAVIGATION_TAB", PriceTableAnnotation$Companion.OFFER};
    }

    public static String[] A1V() {
        return new String[]{"MFS_MANAGE_MONEY", "MFS_OPEN_NUX", "OPEN_PURCHASE_PROTECTION_CLAIM", "OPP_UPDATE_CARD", "ORDER_CANCELED", "P2M_MARK_AS_X", "P2M_SEND_OR_REFRESH_MESSAGE", "P2P_ACCEPT_MONEY", "P2P_CANCEL_REQUEST", "P2P_DECLINE_REQUEST", "P2P_DECLINE_TRANSFER", "P2P_DISMISS_FLOW", "P2P_GENERAL_CONTINUE", "P2P_GENERAL_LINK", "P2P_OPEN_DIALOG", "P2P_OPEN_RECEIPT", "P2P_PAY_REQUEST", "P2P_TRIGGER_RECEIVE", "P2P_UPDATE_CARD", "P2P_VERIFY_INFO", "PAYMENT_CAPTURE_FAILURE", "PAY_CONFIRMATION_CONFIGURATION_DONE", "PAY_CONFIRMATION_CONFIGURATION_SETUP_FBPAY_PIN", "PAY_CONFIRMATION_CONFIGURATION_VIEW_DETAILS", "PURCHASE_PROTECTION", "RECEIPT_STATUS_COMPONENT", "REQUEST_CANCELLATION"};
    }

    public static String[] A1W() {
        return new String[]{"PAGE_HIGHLIGHTS_CARD", "PAGE_TRANSPARENCY", "PAST_EVENTS_LIST", "PAST_EVENTS_TITLE", "PEOPLE_ALSO_LIKE", "PHOTOS", "PHOTOS_BY_VISITORS", "PHOTOS_ROW", "PHOTO_BUTTONS", "PINNED_POST", "PLACE_PREVIEW_CONTENTS", "PLACE_SCORE", "PLAYLISTS_TAB_ROW", "PODCAST_ALL_SHOWS", "PODCAST_LATEST_EPISODES", "PODCAST_SHOW_SUMMARIES", "PODCAST_TAB_IMPRESSION", "POST", "POSTS_TO_PAGE", "PREMIUM_CONTENT_CARD", "PUBLIC_PERSONA_NOTICE", "RECOMMENDATIONS", "RECOMMENDATIONS_TAB_HEADER", "RECOMMENDATIONS_TAB_RECOMMEND_POST", "RECOMMENDATIONS_TAB_RECOMMEND_TO_POST", "RECOMMENDATIONS_TAB_REVIEW_POST", "RECOMMENDED_EVENT_ACTIONS"};
    }

    public static String[] A1X() {
        return new String[]{"APP", "APP_TOOL", "BUSINESS", "BUSINESS_PAGE", "CANVAS_APP_GAME", "COMBINED_APP_AND_TOOLS", "COMPANY", "COMPANY_TOOL", "DEVELOPER", "DEVELOPER_TOOL", "EVENT", "EVENT_TOOL", "FACEBOOK_APP", "FOLDER", "FOLLOWED_PAGES", "FRIEND_LIST", "FUNDRAISER", "FUNDRAISER_TOOL", "GAME", "GAMETIME_LIVE_EVENTS", "GAME_TOOL", "GAMING_VIDEO_CREATOR", "GROUP", "GROUP_TOOL", "INTEREST_AND_CURATED_LIST", "INTEREST_LIST", "LIST_TOOL"};
    }

    public static String[] A1Y() {
        return new String[]{"PAGINATION", "PHOTO", "PRODUCT", "PRODUCT_CAROUSEL", "PRODUCT_CATEGORY_PIVOT_ELEMENT", "PRODUCT_GRID", "PRODUCT_GRID_CATEGORY", "PRODUCT_HSCROLL_LIST", "PRODUCT_LIST", "PROMOTIONAL_ELEMENT", "RICH_TEXT", "SCRUBBABLE_GIF", "SECTION_HEADER", "SHOP_BANNER", "SHOP_BY_CATEGORY", "SLIDESHOW", "STATEFUL", "STORE_LOCATOR", "TEMPLATE_VIDEO", "TITLE_AND_DATE", "TOGGLE_BUTTON", "UFI", "VIDEO", "WEBVIEW"};
    }

    public static String[] A1Z(Object obj, Object obj2) {
        System.arraycopy(obj, 0, obj2, 243, 27);
        return new String[]{"TITLE_PREF_UPLOAD_RESUME_NUX", "USER_CONVERSION_CTA", "USER_TIMELINE_COMPOSER", "VALVE_BROWSER", "VALVE_JNY", "VALVE_JNY_REFRESH", "VALVE_NOTIFS", "VALVE_TEST_1", "VALVE_TEST_2", "VERIFICATION_HUB", "VIEW_APPLICATIONS_QP", "WEB_URL", "WHATSAPP", "YOUR_JOBS", "YOU_TAB"};
    }

    public static String[] A1a(Object obj, Object obj2) {
        System.arraycopy(obj, 0, obj2, 216, 27);
        return new String[]{"VIDEOS_TAB_VIEW_AS_NOT_AVAILABLE", "VIDEO_PAGE_PLAYLISTS_CARD", "VIDEO_PAGE_SCHEDULE_CARD", "VIDEO_PAGE_SERIES_CARD", "VIDEO_PAGE_SPOTLIGHT", "VIDEO_PAGE_VIDEO_LIST", "VISITATION_TRAFFIC", "VISITORS_LIST", "VOLUNTEERING", "WA_POST_ENTRY", "WA_RESOURCES_ENTRY", "WHATSAPP_AD4AD_EP", "WHATSAPP_TAB_AYMT_CHANNEL", "WHATSAPP_TAB_CREATE_AD", "WHATSAPP_TAB_CREATE_POST", "WHATSAPP_TAB_EDIT_NUMBER", "WHATSAPP_TAB_IMPRESSION", "WHATSAPP_TAB_INSIGHT", "WHATSAPP_TAB_PAGE_ACTIONS", "WHATSAPP_TAB_REACH_MORE_PEOPLE", "WHATSAPP_TAB_SMB_UPSELL", "WHATSAPP_TAB_TO_DO_LIST"};
    }

    public static String[] A1b(String str, String str2, String str3, String str4, String str5) {
        return new String[]{str, str2, str3, str4, str5, "PRIVACY_POLICY_NOTICE_USECASE_TEST_ONE_PAGE", "PRIVACY_POLICY_NOTICE_USECASE_UK_2023_ONE_PAGE", "PRIVACY_POLICY_NOTICE_USECASE_UK_2023_STEP_1", "PRIVACY_POLICY_NOTICE_USECASE_UK_2023_STEP_2", "RECONCILIATION_3PD_ACTIVITY_INFO_PAGE", "RECONCILIATION_3PD_ALL_SET", "RECONCILIATION_3PD_AUDIENCE_INFO_PAGE", "RECONCILIATION_3PD_BLOCKING_ACTIVITY_INFO_PAGE", "RECONCILIATION_3PD_BLOCKING_ALL_SET", "RECONCILIATION_3PD_BLOCKING_AUDIENCE_INFO_PAGE", "RECONCILIATION_3PD_BLOCKING_CONTROL", "RECONCILIATION_3PD_CONTROL", "RL_ARCATA_EYE_TRACKING", "RL_ARCATA_FACE_TRACKING", "RL_CHECKPOINT", "RL_CONSENTZERO_MR", "RL_FC_ENHANCED_SPATIAL_SERVICES", "RL_FC_QUEST_HAND_TRACKING", "RL_FC_QUEST_TELEMETRY", "RL_FC_SALSA_PERSONALIZATION", "RL_GENERIC_COOKIE", "RL_GENERIC_DMA"};
    }
}
