package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

@Deprecated(message = "this will be removed when old search funnel logging is removed")
/* renamed from: X.FOn */
/* loaded from: classes7.dex */
public final class EnumC32537FOn extends Enum implements InterfaceC36422HSc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32537FOn[] A01;
    public static final EnumC32537FOn A02;
    public static final EnumC32537FOn A03;
    public static final EnumC32537FOn A04;
    public static final EnumC32537FOn A05;
    public static final EnumC32537FOn A06;
    public static final EnumC32537FOn A07;
    public static final EnumC32537FOn A08;
    public static final EnumC32537FOn A09;
    public static final EnumC32537FOn A0A;
    public static final EnumC32537FOn A0B;
    public static final EnumC32537FOn A0C;
    public static final EnumC32537FOn A0D;
    public static final EnumC32537FOn A0E;
    public static final EnumC32537FOn A0F;
    public static final EnumC32537FOn A0G;
    public static final EnumC32537FOn A0H;
    public static final EnumC32537FOn A0I;
    public static final EnumC32537FOn A0J;
    public static final EnumC32537FOn A0K;
    public static final EnumC32537FOn A0L;
    public static final EnumC32537FOn A0M;
    public static final EnumC32537FOn A0N;
    public static final EnumC32537FOn A0O;
    public static final EnumC32537FOn A0P;
    public static final EnumC32537FOn A0Q;
    public static final EnumC32537FOn A0R;
    public static final EnumC32537FOn A0S;
    public static final EnumC32537FOn A0T;
    public static final EnumC32537FOn A0U;
    public static final EnumC32537FOn A0V;
    public static final EnumC32537FOn A0W;
    public final boolean _isNullState;
    public final String _loggingName;

    static {
        EnumC32537FOn enumC32537FOn = new EnumC32537FOn("BLENDED", "blended", 0, false);
        A02 = enumC32537FOn;
        EnumC32537FOn enumC32537FOn2 = new EnumC32537FOn("SINGLE_SERVER_QUERY", "server_single_query", 1, false);
        A0S = enumC32537FOn2;
        EnumC32537FOn enumC32537FOn3 = new EnumC32537FOn("DOUBLE_SERVER_QUERY_PRIMARY", "server_double_query1", 2, false);
        A07 = enumC32537FOn3;
        EnumC32537FOn enumC32537FOn4 = new EnumC32537FOn("DOUBLE_SERVER_QUERY_SECONDARY", "server_double_query2", 3, false);
        A08 = enumC32537FOn4;
        EnumC32537FOn enumC32537FOn5 = new EnumC32537FOn("BLENDED_SERVER_CACHE", "blended_server_cache", 4, false);
        A04 = enumC32537FOn5;
        EnumC32537FOn enumC32537FOn6 = new EnumC32537FOn("MQTT_BLENDED_SERVER_QUERY", "mqtt_blended_server_query", 5, false);
        A0I = enumC32537FOn6;
        EnumC32537FOn enumC32537FOn7 = new EnumC32537FOn("BLENDED_LOCAL", "local_blended", 6, false);
        A03 = enumC32537FOn7;
        EnumC32537FOn enumC32537FOn8 = new EnumC32537FOn("WORKPLACE_BOTS", "workplace_bots", 7, false);
        A0W = enumC32537FOn8;
        EnumC32537FOn enumC32537FOn9 = new EnumC32537FOn("FRIENDS", "friends", 8, false);
        A0B = enumC32537FOn9;
        EnumC32537FOn enumC32537FOn10 = new EnumC32537FOn("GROUPS", "groups", 9, false);
        A0D = enumC32537FOn10;
        EnumC32537FOn enumC32537FOn11 = new EnumC32537FOn("GROUPS_LOCAL", "local_groups", 10, false);
        A0E = enumC32537FOn11;
        EnumC32537FOn enumC32537FOn12 = new EnumC32537FOn("GROUPS_SERVER", "server_groups", 11, false);
        A0F = enumC32537FOn12;
        EnumC32537FOn enumC32537FOn13 = new EnumC32537FOn("INTERNAL_BOTS", "internal_bots", 12, false);
        A0G = enumC32537FOn13;
        EnumC32537FOn enumC32537FOn14 = new EnumC32537FOn("NON_FRIENDS", "non_friends", 13, false);
        A0K = enumC32537FOn14;
        EnumC32537FOn enumC32537FOn15 = new EnumC32537FOn("NON_CONTACTS_LOCAL", "local_non_contacts", 14, false);
        A0J = enumC32537FOn15;
        EnumC32537FOn enumC32537FOn16 = new EnumC32537FOn("PAGES", "pages", 15, false);
        A0Q = enumC32537FOn16;
        EnumC32537FOn enumC32537FOn17 = new EnumC32537FOn("PAGES_LOCAL", "local_pages", 16, false);
        A0R = enumC32537FOn17;
        EnumC32537FOn enumC32537FOn18 = new EnumC32537FOn("TINCAN", "tincan", 17, false);
        A0T = enumC32537FOn18;
        EnumC32537FOn enumC32537FOn19 = new EnumC32537FOn("VC_ENDPOINTS", "vc_endpoints", 18, false);
        A0V = enumC32537FOn19;
        EnumC32537FOn enumC32537FOn20 = new EnumC32537FOn("MESSAGE_SEARCH_ENTRY_POINT", "message_search_entrypoint", 19, false);
        A0H = enumC32537FOn20;
        EnumC32537FOn enumC32537FOn21 = new EnumC32537FOn("GLOBAL_SEARCH_ENTRYPOINT", "global_search_entrypoint", 20, false);
        A0C = enumC32537FOn21;
        EnumC32537FOn enumC32537FOn22 = new EnumC32537FOn("NULL_STATE_TOP_PEOPLE", "null_state_top_people", 21, true);
        A0P = enumC32537FOn22;
        EnumC32537FOn enumC32537FOn23 = new EnumC32537FOn("NULL_STATE_RECENT_SEARCHES", "null_state_recent_searches", 22, true);
        A0N = enumC32537FOn23;
        EnumC32537FOn enumC32537FOn24 = new EnumC32537FOn("NULL_STATE_SUGGESTIONS", "null_state_suggestions", 23, true);
        A0O = enumC32537FOn24;
        EnumC32537FOn enumC32537FOn25 = new EnumC32537FOn("NULL_STATE_OMNIPICKER_SUGGESTIONS", "null_state_omnipicker_suggestions", 24, true);
        A0M = enumC32537FOn25;
        EnumC32537FOn enumC32537FOn26 = new EnumC32537FOn("NULL_STATE_GROUP_THREADS", "null_state_group_threads", 25, true);
        A0L = enumC32537FOn26;
        EnumC32537FOn enumC32537FOn27 = new EnumC32537FOn("EDIT_HISTORY_RECENT_SEARCHES", "edit_history_recent_searches", 26, false);
        A09 = enumC32537FOn27;
        EnumC32537FOn enumC32537FOn28 = new EnumC32537FOn("DIVEBAR", "divebar", 27, false);
        A05 = enumC32537FOn28;
        EnumC32537FOn enumC32537FOn29 = new EnumC32537FOn("DIVEBAR_FRIENDS_NEARBY", "friends_nearby_divebar_msg", 28, false);
        A06 = enumC32537FOn29;
        EnumC32537FOn enumC32537FOn30 = new EnumC32537FOn("FB_GROUP_CHAT_WHITELIST_USERS", "fb_group_chat_whitelist_users", 29, false);
        A0A = enumC32537FOn30;
        EnumC32537FOn enumC32537FOn31 = new EnumC32537FOn(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 30, false);
        A0U = enumC32537FOn31;
        EnumC32537FOn[] enumC32537FOnArr = new EnumC32537FOn[31];
        System.arraycopy(new EnumC32537FOn[]{enumC32537FOn, enumC32537FOn2, enumC32537FOn3, enumC32537FOn4, enumC32537FOn5, enumC32537FOn6, enumC32537FOn7, enumC32537FOn8, enumC32537FOn9, enumC32537FOn10, enumC32537FOn11, enumC32537FOn12, enumC32537FOn13, enumC32537FOn14, enumC32537FOn15, enumC32537FOn16, enumC32537FOn17, enumC32537FOn18, enumC32537FOn19, enumC32537FOn20, enumC32537FOn21, enumC32537FOn22, enumC32537FOn23, enumC32537FOn24, enumC32537FOn25, enumC32537FOn26, enumC32537FOn27}, 0, enumC32537FOnArr, 0, 27);
        System.arraycopy(new EnumC32537FOn[]{enumC32537FOn28, enumC32537FOn29, enumC32537FOn30, enumC32537FOn31}, 0, enumC32537FOnArr, 27, 4);
        A01 = enumC32537FOnArr;
        A00 = AbstractC269016z.A00(enumC32537FOnArr);
    }

    public EnumC32537FOn(String str, String str2, int i, boolean z) {
        super(str, i);
        this._loggingName = str2;
        this._isNullState = z;
    }

    public static EnumC32537FOn valueOf(String str) {
        return (EnumC32537FOn) Enum.valueOf(EnumC32537FOn.class, str);
    }

    public static EnumC32537FOn[] values() {
        return (EnumC32537FOn[]) A01.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        return this._loggingName;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this._loggingName;
    }
}
