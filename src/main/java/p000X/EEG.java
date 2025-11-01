package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class EEG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EEG[] A01;
    public static final EEG A02;
    public static final EEG A03;
    public static final EEG A04;
    public static final EEG A05;
    public static final EEG A06;
    public static final EEG A07;
    public static final EEG A08;
    public static final EEG A09;
    public static final EEG A0A;
    public static final EEG A0B;
    public static final EEG A0C;
    public static final EEG A0D;
    public static final EEG A0E;
    public static final EEG A0F;
    public static final EEG A0G;
    public static final EEG A0H;
    public static final EEG A0I;
    public static final EEG A0J;
    public static final EEG A0K;
    public static final EEG A0L;
    public static final EEG A0M;
    public static final EEG A0N;
    public static final EEG A0O;
    public static final EEG A0P;
    public static final EEG A0Q;
    public static final EEG A0R;
    public static final EEG A0S;
    public static final EEG A0T;
    public static final EEG A0U;
    public static final EEG A0V;
    public static final EEG A0W;
    public static final EEG A0X;
    public static final EEG A0Y;
    public static final EEG A0Z;
    public final String destinationName;
    public final String sourceName;

    static {
        String str = C0RG.A00.intValue() != 0 ? "threadview" : "inbox";
        A0Z = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, str, 0);
        A0L = A00("HOME", "home", str, 1);
        A0M = A00("IA_DRAWER", "ia_drawer", str, 2);
        A0R = A00("MTOUCH_DIODE", "mtouch_diode", str, 3);
        A0X = A00("SETTINGS", "settings", str, 4);
        A0P = A00("LOCAL_SWITCH_NOTIF", "local_switch_notif", str, 5);
        A0S = A00("NEW_MESSAGES_NOTIF", "new_messages_notif", str, 6);
        A0T = A00("PAGE_AGGREGATED_REMINDER_NOTIFICATION", "page_aggregated_reminder_notification", str, 7);
        A0V = A00("QUICK_ACCOUNT_SWITCHER", "quick_account_switcher", str, 8);
        A04 = A00("CHAT_HEAD_PROFILE_SHORTCUT", "chat_head_profile_shortcut", str, 9);
        A03 = A00("CHAT_HEAD_DRAWER_SHORTCUT", "chat_head_drawer_shortcut", str, 10);
        A0U = A00("PAGE_SESSION_EXPIRATION", "page_session_expiration", str, 11);
        A0W = A00("ROOMS", "rooms", str, 12);
        A02 = A00("BUSINESS_INBOX_HOME_SCREEN_SHORTCUT", "business_inbox_home_screen_shortcut", str, 13);
        A0Q = A00("ME_SETTINGS_ACCOUNT_ROW", "me_settings_account_row", str, 14);
        A0A = A00("FB_INBOX_PILL", "fb_inbox_pill", str, 15);
        A09 = A00("FBLITE_PROFILE_PLUS_INBOX_ENTRY", "fblite_profile_plus_inbox_entry", str, 16);
        A0K = A00("FB_UPDATE_CARD", "fb_update_card", str, 17);
        A0C = A00("FB_MORE_MENU", "fb_more_menu", str, 18);
        A0I = A00("FB_PROFILE_PLUS_INBOX_ENTRY", "fb_profile_plus_inbox_entry", str, 19);
        A0N = A00("IG_STORY_VIEWER_LIST", "ig_story_viewer_list", str, 20);
        A0O = A00("INTER_APP_IDENTITY_SWITCH", "inter_app_identity_switch", str, 21);
        A05 = A00("COMPANY_IDENTITY_SWITCHER", "company_identity_switcher", str, 22);
        A0G = A00("FB_PAGE_USER_ACTIVITY", "fb_page_user_activity", str, 23);
        A0D = A00("FB_MP_SOAP_REDIRECTION", "fb_mp_soap_redirection", str, 24);
        String str2 = C0RG.A01.intValue() != 0 ? "threadview" : "inbox";
        EEG eegA00 = A00("FB_PRIVATE_REPLY", "fb_private_reply", str2, 25);
        A0H = eegA00;
        EEG eegA002 = A00("DYNAMIC_SHORTCUT", "dynamic_shortcut", str2, 26);
        A06 = eegA002;
        EEG eegA003 = A00("SILENT_ACCOUNT_SWITCH_NOTIFICATION_INTENT_WRAPPER", "silent_account_switch_notification_intent_wrapper", str2, 27);
        A0Y = eegA003;
        EEG eegA004 = A00("FB_JEWEL_NOTIFICATION", "fb_jewel_notification", str2, 28);
        A0B = eegA004;
        EEG eegA005 = A00("FBLITE_JEWEL_NOTIFICATION", "fblite_jewel_notification", str2, 29);
        A08 = eegA005;
        EEG eegA006 = A00("FB_PAGE_RESPOND_MESSAGES_REMINDER_TIP", "fb_page_respond_messages_reminder_tip", str2, 30);
        A0F = eegA006;
        EEG eegA007 = A00("FB_PROFILE_PLUS_JEWEL_NOTIFICATION", "fb_profile_plus_jewel_notification", str2, 31);
        A0J = eegA007;
        EEG eegA008 = A00("FB_PAGE_PUBLIC_CHAT_CONSUMPTION", "fb_page_public_chat_consumption", str2, 32);
        A0E = eegA008;
        EEG eegA009 = A00("ENCRYPTED_BACKUP_STORAGE_SETTINGS", "encrypted_backup_settings", str, 33);
        A07 = eegA009;
        EEG[] eegArr = new EEG[34];
        System.arraycopy(new EEG[]{eegA003, eegA004, eegA005, eegA006, eegA007, eegA008, eegA009}, C18O.A1X(new EEG[]{A0Z, A0L, A0M, A0R, A0X, A0P, A0S, A0T, A0V, A04, A03, A0U, A0W, A02, A0Q, A0A, A09, A0K, A0C, A0I, A0N, A0O, A05, A0G, A0D, eegA00, eegA002}, eegArr) ? 1 : 0, eegArr, 27, 7);
        A01 = eegArr;
        A00 = AbstractC269016z.A00(eegArr);
    }

    public EEG(String str, int i, String str2, String str3) {
        this.sourceName = str2;
        this.destinationName = str3;
    }

    public static EEG A00(String str, String str2, String str3, int i) {
        return new EEG(str, i, str2, str3);
    }

    public static EEG valueOf(String str) {
        return (EEG) Enum.valueOf(EEG.class, str);
    }

    public static EEG[] values() {
        return (EEG[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.sourceName;
    }
}
