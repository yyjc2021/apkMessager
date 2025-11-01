package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.enums.EnumEntries;

/* renamed from: X.2B8 */
/* loaded from: classes2.dex */
public final class C2B8 extends Enum implements C4BU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C2B8[] A01;
    public static final C2B8 A02;
    public static final C2B8 A03;
    public static final C2B8 A04;
    public static final C2B8 A05;
    public static final C2B8 A06;
    public static final C2B8 A07;
    public static final C2B8 A08;
    public static final C2B8 A09;
    public static final C2B8 A0A;
    public static final C2B8 A0B;
    public static final C2B8 A0C;
    public static final C2B8 A0D;
    public static final C2B8 A0E;
    public static final C2B8 A0F;
    public static final C2B8 A0G;
    public static final C2B8 A0H;
    public static final C2B8 A0I;
    public static final C2B8 A0J;
    public static final C2B8 A0K;
    public static final C2B8 A0L;
    public static final C2B8 A0M;
    public static final C2B8 A0N;
    public static final C2B8 A0O;
    public static final C2B8 A0P;
    public static final C2B8 A0Q;
    public static final C2B8 A0R;
    public static final C2B8 A0S;
    public static final C2B8 A0T;
    public static final C2B8 A0U;
    public static final C2B8 A0V;
    public static final C2B8 A0W;
    public static final C2B8 A0X;
    public static final C2B8 A0Y;
    public static final C2B8 A0Z;
    public static final C2B8 A0a;
    public static final C2B8 A0b;
    public static final C2B8 A0c;
    public static final C2B8 A0d;
    public static final C2B8 A0e;
    public static final C2B8 A0f;
    public static final C2B8 A0g;
    public final String _loggingName;

    static {
        C2B8 c2b8 = new C2B8("UNIVERSAL", 0, "universal");
        A0S = c2b8;
        C2B8 c2b82 = new C2B8("UNIVERSAL_GLOBAL", 1, "universal_global");
        A0W = c2b82;
        C2B8 c2b83 = new C2B8("UNIVERSAL_MORE_PEOPLE", 2, "universal_more_people");
        A0X = c2b83;
        C2B8 c2b84 = new C2B8("UNIVERSAL_BUSINESS", 3, "universal_business");
        A0U = c2b84;
        C2B8 c2b85 = new C2B8("UNIVERSAL_CM_THREADS", 4, "universal_cm_threads");
        A0V = c2b85;
        C2B8 c2b86 = new C2B8("UNIVERSAL_AI_BOTS", 5, "universal_ai_bots");
        A0T = c2b86;
        C2B8 c2b87 = new C2B8("OMNIPICKER_M4", 6, "omnipicker_m4");
        A0O = c2b87;
        C2B8 c2b88 = new C2B8("OMNIPICKER_M4_GLOBAL", 7, "omnipicker_m4_global");
        A0P = c2b88;
        C2B8 c2b89 = new C2B8("OMNIPICKER_M3", 8, "omnipicker_m3");
        A0M = c2b89;
        C2B8 c2b810 = new C2B8("OMNIPICKER_M3_GLOBAL", 9, "omnipicker_m3_global");
        A0N = c2b810;
        C2B8 c2b811 = new C2B8("GROUP_CREATE", 10, "group_create");
        A0C = c2b811;
        C2B8 c2b812 = new C2B8("BROADCAST", 11, "broadcast");
        A03 = c2b812;
        C2B8 c2b813 = new C2B8("OMNIPICKER_ADD_GROUP_MEMBER", 12, "omnipicker_add_group_member");
        A0H = c2b813;
        C2B8 c2b814 = new C2B8("OMNIPICKER_GROUP_CREATE", 13, "omnipicker_group_create");
        A0K = c2b814;
        C2B8 c2b815 = new C2B8("OMNIPICKER_GROUP_WITH_AI_CREATE", 14, "omnipicker_group_with_ai_create");
        A0L = c2b815;
        C2B8 c2b816 = new C2B8("OMNIPICKER_ADD_GROUP_MEMBER_WITH_AI", 15, "omnipicker_add_group_member_with_ai");
        A0I = c2b816;
        C2B8 c2b817 = new C2B8("OMNIPICKER_START_CALL", 16, "omnipicker_start_call");
        A0Q = c2b817;
        C2B8 c2b818 = new C2B8("OMNIPICKER_ARMADILLO", 17, "omnipicker_armadillo");
        A0J = c2b818;
        C2B8 c2b819 = new C2B8("GAME_GROUP_CREATE", 18, "game_group_create");
        A0B = c2b819;
        C2B8 c2b820 = new C2B8("HIDE_ACTIVE_PEOPLE", 19, "hide_active_people");
        A0E = c2b820;
        C2B8 c2b821 = new C2B8("FRIENDS_TAB_STATUS_AUDIENCE_PICKER", 20, "friends_tab_status_audience_picker");
        A0A = c2b821;
        C2B8 c2b822 = new C2B8("BLOCK_PEOPLE_PICKER", 21, "block_people_picker");
        A02 = c2b822;
        C2B8 c2b823 = new C2B8("IMPERSONATION_EVIDENCE_PEOPLE_PICKER", 22, "impersonation_evidence_people_picker");
        A0F = c2b823;
        C2B8 c2b824 = new C2B8("CONTACT_MANAGEMENT", 23, "contact_management");
        A08 = c2b824;
        C2B8 c2b825 = new C2B8("RESTRICTED_ACCOUNTS_PICKER", 24, "restricted_accounts_picker");
        A0R = c2b825;
        C2B8 c2b826 = new C2B8("CALLS_TAB", 25, "calls_tab");
        A04 = c2b826;
        C2B8 c2b827 = new C2B8("COMMUNITIES_CHANNEL_INVITE", 26, "community_channel_invite");
        A07 = c2b827;
        C2B8 c2b828 = new C2B8("EVENTS", 27, "events");
        A09 = c2b828;
        C2B8 c2b829 = new C2B8("HIDDEN_CONTACTS_PICKER", 28, "hidden_contacts_picker");
        A0D = c2b829;
        C2B8 c2b830 = new C2B8("NETWORK_VERIFICATION_PICKER", 29, "network_verification_picker");
        A0G = c2b830;
        C2B8 c2b831 = new C2B8("CM_INVITE_FB_FRIENDS", 30, "cm_invite_fb_friends");
        A05 = c2b831;
        C2B8 c2b832 = new C2B8("COMMUNITIES_ALL", 31, "communities_all");
        A06 = c2b832;
        C2B8 c2b833 = new C2B8("UNIVERSAL_QUERY_STATE_CHANNELS_COMMUNITIES_ALL", 32, "universal_query_state_channels_communities_all");
        A0Z = c2b833;
        C2B8 c2b834 = new C2B8("UNIVERSAL_QUERY_STATE_CHANNELS", 33, "universal_query_state_channels");
        A0Y = c2b834;
        C2B8 c2b835 = new C2B8("UNIVERSAL_QUERY_STATE_PEOPLE", 34, "universal_query_state_people");
        A0e = c2b835;
        C2B8 c2b836 = new C2B8("UNIVERSAL_QUERY_STATE_MESSAGES", 35, "universal_query_state_messages");
        A0d = c2b836;
        C2B8 c2b837 = new C2B8("UNIVERSAL_QUERY_STATE_MEDIA", 36, "universal_query_state_media");
        A0b = c2b837;
        C2B8 c2b838 = new C2B8("UNIVERSAL_QUERY_STATE_MEDIA_SEE_ALL", 37, "universal_query_state_media_see_all");
        A0c = c2b838;
        C2B8 c2b839 = new C2B8("UNIVERSAL_QUERY_STATE_PHONE_CONTACTS_SEE_ALL", 38, "universal_query_state_phone_contacts_see_all");
        A0f = c2b839;
        C2B8 c2b840 = new C2B8("UNIVERSAL_QUERY_STATE_GROUPS", 39, "universal_query_state_groups");
        A0a = c2b840;
        C2B8 c2b841 = new C2B8(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 40, XplatRemoteAsset.UNKNOWN);
        A0g = c2b841;
        C2B8[] c2b8Arr = new C2B8[41];
        System.arraycopy(new C2B8[]{c2b8, c2b82, c2b83, c2b84, c2b85, c2b86, c2b87, c2b88, c2b89, c2b810, c2b811, c2b812, c2b813, c2b814, c2b815, c2b816, c2b817, c2b818, c2b819, c2b820, c2b821, c2b822, c2b823, c2b824, c2b825, c2b826, c2b827}, 0, c2b8Arr, 0, 27);
        System.arraycopy(new C2B8[]{c2b828, c2b829, c2b830, c2b831, c2b832, c2b833, c2b834, c2b835, c2b836, c2b837, c2b838, c2b839, c2b840, c2b841}, 0, c2b8Arr, 27, 14);
        A01 = c2b8Arr;
        A00 = AbstractC269016z.A00(c2b8Arr);
    }

    public C2B8(String str, int i, String str2) {
        super(str, i);
        this._loggingName = str2;
    }

    public static C2B8 valueOf(String str) {
        return (C2B8) Enum.valueOf(C2B8.class, str);
    }

    public static C2B8[] values() {
        return (C2B8[]) A01.clone();
    }

    public final int A00() {
        switch (ordinal()) {
            case 0:
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 18;
            case 5:
                return 28;
            case 11:
                return 6;
            case 17:
                return 11;
            case 30:
                return 20;
            case 31:
                return 33;
            case 32:
                return 37;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return 32;
            case 34:
                return 29;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return 30;
            case 36:
                return 31;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return 34;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return 38;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return 39;
            default:
                return 5;
        }
    }

    @Override // p000X.C4BU
    public String AxF() {
        return this._loggingName;
    }
}
