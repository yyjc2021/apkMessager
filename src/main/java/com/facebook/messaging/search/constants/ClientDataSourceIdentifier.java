package com.facebook.messaging.search.constants;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;
import p000X.AbstractC1721982k;
import p000X.AbstractC269016z;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C268916y;
import p000X.EGL;
import p000X.Fn4;

/* loaded from: classes7.dex */
public final class ClientDataSourceIdentifier extends Enum implements DataSourceIdentifier {
    public static final ClientDataSourceIdentifier[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ ClientDataSourceIdentifier[] A02;
    public static final ClientDataSourceIdentifier A03;
    public static final ClientDataSourceIdentifier A04;
    public static final ClientDataSourceIdentifier A05;
    public static final ClientDataSourceIdentifier A06;
    public static final ClientDataSourceIdentifier A07;
    public static final ClientDataSourceIdentifier A08;
    public static final ClientDataSourceIdentifier A09;
    public static final ClientDataSourceIdentifier A0A;
    public static final ClientDataSourceIdentifier A0B;
    public static final ClientDataSourceIdentifier A0C;
    public static final ClientDataSourceIdentifier A0D;
    public static final ClientDataSourceIdentifier A0E;
    public static final ClientDataSourceIdentifier A0F;
    public static final ClientDataSourceIdentifier A0G;
    public static final ClientDataSourceIdentifier A0H;
    public static final ClientDataSourceIdentifier A0I;
    public static final ClientDataSourceIdentifier A0J;
    public static final ClientDataSourceIdentifier A0K;
    public static final ClientDataSourceIdentifier A0L;
    public static final ClientDataSourceIdentifier A0M;
    public static final ClientDataSourceIdentifier A0N;
    public static final ClientDataSourceIdentifier A0O;
    public static final ClientDataSourceIdentifier A0P;
    public static final ClientDataSourceIdentifier A0Q;
    public static final ClientDataSourceIdentifier A0R;
    public static final ClientDataSourceIdentifier A0S;
    public static final ClientDataSourceIdentifier A0T;
    public static final ClientDataSourceIdentifier A0U;
    public static final ClientDataSourceIdentifier A0V;
    public static final ClientDataSourceIdentifier A0W;
    public static final ClientDataSourceIdentifier A0X;
    public static final ClientDataSourceIdentifier A0Y;
    public static final ClientDataSourceIdentifier A0Z;
    public static final ClientDataSourceIdentifier A0a;
    public static final ClientDataSourceIdentifier A0b;
    public static final ClientDataSourceIdentifier A0c;
    public static final ClientDataSourceIdentifier A0d;
    public static final ClientDataSourceIdentifier A0e;
    public static final ClientDataSourceIdentifier A0f;
    public static final ClientDataSourceIdentifier A0g;
    public static final ClientDataSourceIdentifier A0h;
    public static final ClientDataSourceIdentifier A0i;
    public static final ClientDataSourceIdentifier A0j;
    public static final ClientDataSourceIdentifier A0k;
    public static final ClientDataSourceIdentifier A0l;
    public static final ClientDataSourceIdentifier A0m;
    public static final ClientDataSourceIdentifier A0n;
    public static final ClientDataSourceIdentifier A0o;
    public static final ClientDataSourceIdentifier A0p;
    public static final ClientDataSourceIdentifier A0q;
    public static final ClientDataSourceIdentifier A0r;
    public static final ClientDataSourceIdentifier A0s;
    public static final ClientDataSourceIdentifier A0t;
    public static final ClientDataSourceIdentifier A0u;
    public static final ClientDataSourceIdentifier A0v;
    public static final ClientDataSourceIdentifier A0w;
    public static final ClientDataSourceIdentifier A0x;
    public static final ClientDataSourceIdentifier A0y;
    public static final ClientDataSourceIdentifier A0z;
    public static final ClientDataSourceIdentifier A10;
    public static final Parcelable.Creator CREATOR;
    public final String _loggingName;

    static {
        ClientDataSourceIdentifier clientDataSourceIdentifierA00 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 0);
        A10 = clientDataSourceIdentifierA00;
        ClientDataSourceIdentifier clientDataSourceIdentifierA002 = A00("NONE", "none", 1);
        A0l = clientDataSourceIdentifierA002;
        ClientDataSourceIdentifier clientDataSourceIdentifierA003 = A00("OMNISTORE", "local_omnistore", 2);
        A0n = clientDataSourceIdentifierA003;
        ClientDataSourceIdentifier clientDataSourceIdentifierA004 = A00("OMNISTORE_FUZZY", "local_omnistore_fuzzy", 3);
        A0o = clientDataSourceIdentifierA004;
        ClientDataSourceIdentifier clientDataSourceIdentifierA005 = A00("THREADS_CACHE", "local_threads_cache", 4);
        A0y = clientDataSourceIdentifierA005;
        ClientDataSourceIdentifier clientDataSourceIdentifierA006 = A00("TINCAN", "local_tincan", 5);
        A0z = clientDataSourceIdentifierA006;
        ClientDataSourceIdentifier clientDataSourceIdentifierA007 = A00("ARMADILLO", "local_armadillo", 6);
        A03 = clientDataSourceIdentifierA007;
        ClientDataSourceIdentifier clientDataSourceIdentifierA008 = A00("MSYS_CONTACT", "local_msys_contact", 7);
        A0j = clientDataSourceIdentifierA008;
        ClientDataSourceIdentifier clientDataSourceIdentifierA009 = A00("MSYS_THREADS", "local_msys_threads", 8);
        A0k = clientDataSourceIdentifierA009;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0010 = A00("LOCAL_MSYS_SDK", "local_msys_sdk", 9);
        A0K = clientDataSourceIdentifierA0010;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0011 = A00("SEARCH_DB", "local_search_db", 10);
        A0r = clientDataSourceIdentifierA0011;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0012 = A00("SEARCH_ROOM_FTS_DB", "local_search_room_fts_db", 11);
        A0s = clientDataSourceIdentifierA0012;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0013 = A00("LOCAL_BLENDED", "local_blended", 12);
        A0J = clientDataSourceIdentifierA0013;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0014 = A00("LOCAL_RECENT_SEARCHES", "local_recent_searches", 13);
        A0f = clientDataSourceIdentifierA0014;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0015 = A00("MEM_CACHE", "local_memory_trie_cache", 14);
        A0h = clientDataSourceIdentifierA0015;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0016 = A00("QUERY_CACHE", "local_query_cache", 15);
        A0q = clientDataSourceIdentifierA0016;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0017 = A00("LOCAL_SEARCH_DB_CLICKSTREAM", "local_search_db_clickstream", 16);
        A0g = clientDataSourceIdentifierA0017;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0018 = A00("SERVER_META_AI_TYPE_AHEAD", "server_meta_ai_type_ahead", 17);
        A0v = clientDataSourceIdentifierA0018;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0019 = A00("SERVER_META_AI_SEARCH_SNIPPET", "server_meta_ai_search_snippet", 18);
        A0u = clientDataSourceIdentifierA0019;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0020 = A00("SERVER_AI_SUGGESTIONS", "server_ai_suggestions", 19);
        A0t = clientDataSourceIdentifierA0020;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0021 = A00("ENTITIES_NAMED_BLENDED", "server_entities_named_blended", 20);
        A06 = clientDataSourceIdentifierA0021;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0022 = A00("ENTITIES_NAMED_SSQ", "server_entities_named_ssq", 21);
        A0C = clientDataSourceIdentifierA0022;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0023 = A00("ENTITIES_NAMED_DSQ_PRIMARY", "server_entities_named_dsq1", 22);
        A07 = clientDataSourceIdentifierA0023;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0024 = A00("ENTITIES_NAMED_DSQ_SECONDARY", "server_entities_named_dsq2", 23);
        A08 = clientDataSourceIdentifierA0024;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0025 = A00("ENTITIES_NAMED_GROUPS", "server_entities_named_groups", 24);
        A09 = clientDataSourceIdentifierA0025;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0026 = A00("ENTITIES_NAMED_PAGES", "server_entities_named_pages", 25);
        A0B = clientDataSourceIdentifierA0026;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0027 = A00("ENTITIES_NAMED_MORE_PEOPLE", "server_entities_named_more_people", 26);
        A0A = clientDataSourceIdentifierA0027;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0028 = A00("OVERALL", "overall", 27);
        A0p = clientDataSourceIdentifierA0028;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0029 = A00("LOCAL_ALL_CHATS", "local_all_chats", 28);
        A0E = clientDataSourceIdentifierA0029;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0030 = A00("LOCAL_ALL_CONTACTS", "local_all_contacts", 29);
        A0F = clientDataSourceIdentifierA0030;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0031 = A00("LOCAL_ALL_GROUPS", "local_all_groups", 30);
        A0G = clientDataSourceIdentifierA0031;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0032 = A00("LOCAL_ALL_NON_CONTACT_USERS", "local_all_non_contact_users", 31);
        A0H = clientDataSourceIdentifierA0032;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0033 = A00("LOCAL_ALL_PAGES", "local_all_pages", 32);
        A0I = clientDataSourceIdentifierA0033;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0034 = A00("LOCAL_NULL_STATE_RECENTS", "local_null_state_recents", 33);
        A0X = clientDataSourceIdentifierA0034;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0035 = A00("LOCAL_NULL_STATE_SUGGESTIONS", "local_null_state_suggestions", 34);
        A0c = clientDataSourceIdentifierA0035;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0036 = A00("LOCAL_NULL_STATE_GROUP_CHATS", "local_null_state_group_chats", 35);
        A0S = clientDataSourceIdentifierA0036;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0037 = A00("LOCAL_NULL_STATE_COMMUNITY_THREADS", "local_null_state_community_threads", 36);
        A0O = clientDataSourceIdentifierA0037;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0038 = A00("LOCAL_NULL_STATE_DISCOVER_PEOPLE", "local_null_state_people", 37);
        A0R = clientDataSourceIdentifierA0038;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0039 = A00("LOCAL_NULL_STATE_DISCOVER_CHANNELS", "local_null_state_discover_channels", 38);
        A0P = clientDataSourceIdentifierA0039;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0040 = A00("LOCAL_NULL_STATE_DISCOVER_COMMUNITIES", "local_null_state_discover_communities", 39);
        A0Q = clientDataSourceIdentifierA0040;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0041 = A00("LOCAL_NULL_STATE_AI_BOTS", "local_null_state_ai_bots", 40);
        A0M = clientDataSourceIdentifierA0041;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0042 = A00("LOCAL_NULL_STATE_AI_AGENT_PROMPTS", "local_null_state_ai_agent_prompts", 41);
        A0L = clientDataSourceIdentifierA0042;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0043 = A00("LOCAL_NULL_STATE_RECOMMENDED_FOR_YOU", "local_null_state_recommended_for_you", 42);
        A0Y = clientDataSourceIdentifierA0043;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0044 = A00("LOCAL_NULL_STATE_YOUR_CHANNELS", "local_null_state_your_channels", 43);
        A0d = clientDataSourceIdentifierA0044;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0045 = A00("LOCAL_NULL_STATE_SUGGESTED_CHANNELS", "local_null_state_suggested_channels", 44);
        A0b = clientDataSourceIdentifierA0045;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0046 = A00("LOCAL_NULL_STATE_MEDIA", "local_null_state_media", 45);
        A0T = clientDataSourceIdentifierA0046;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0047 = A00("LOCAL_NULL_STATE_SUGGESTED_BROADCAST_CHANNELS_CHANNELS_TAB", "local_null_state_suggested_broadcast_channels_channels_tab", 46);
        A0a = clientDataSourceIdentifierA0047;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0048 = A00("LOCAL_NULL_STATE_YOUR_CHANNELS_CHANNELS_TAB", "local_null_state_your_channels_channels_tab", 47);
        A0e = clientDataSourceIdentifierA0048;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0049 = A00("LOCAL_NULL_STATE_RECOMMENDED_FOR_YOU_CHANNELS_TAB", "local_null_state_recommended_for_you_channels_tab", 48);
        A0Z = clientDataSourceIdentifierA0049;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0050 = A00("LOCAL_NULL_STATE_CHATS_IN_YOUR_COMMUNITIES_CHANNELS_TAB", "local_null_state_chats_in_your_communities_channels_tab", 49);
        A0N = clientDataSourceIdentifierA0050;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0051 = A00("LOCAL_NULL_STATE_PEOPLE_YOU_MAY_KNOW", "local_null_state_people_you_may_know", 50);
        A0V = clientDataSourceIdentifierA0051;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0052 = A00("LOCAL_NULL_STATE_MSPLIT_CONVERSATION_STARTERS", "local_null_state_msplit_conversation_starters", 51);
        A0U = clientDataSourceIdentifierA0052;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0053 = A00("LOCAL_NULL_STATE_RECENTLY_VIEWED_REELS", "local_null_state_recently_viewed_reels", 52);
        A0W = clientDataSourceIdentifierA0053;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0054 = A00("NULL_STATE_NOTIFICATIONS", "null_state_notifications", 53);
        A0m = clientDataSourceIdentifierA0054;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0055 = A00("MESSAGE_SEARCH_ENTRYPOINT", "message_search_entrypoint", 54);
        A0i = clientDataSourceIdentifierA0055;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0056 = A00("GLOBAL_SEARCH_ENTRYPOINT", "global_search_entrypoint", 55);
        A0D = clientDataSourceIdentifierA0056;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0057 = A00("EMPLOYEE_ONLY_SERVER_VC_ENDPOINTS", "server_vc_endpoints", 56);
        A05 = clientDataSourceIdentifierA0057;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0058 = A00("EMPLOYEE_ONLY_SERVER_INTERNAL_BOTS", "server_internal_bots", 57);
        A04 = clientDataSourceIdentifierA0058;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0059 = A00("SERVER_MQTT_BLENDED_RESULTS", "server_mqtt_blended_results", 58);
        A0w = clientDataSourceIdentifierA0059;
        ClientDataSourceIdentifier clientDataSourceIdentifierA0060 = A00("SERVER_MQTT_CONTACTS", "server_mqtt_contacts", 59);
        A0x = clientDataSourceIdentifierA0060;
        ClientDataSourceIdentifier[] clientDataSourceIdentifierArr = new ClientDataSourceIdentifier[60];
        System.arraycopy(new ClientDataSourceIdentifier[]{clientDataSourceIdentifierA00, clientDataSourceIdentifierA002, clientDataSourceIdentifierA003, clientDataSourceIdentifierA004, clientDataSourceIdentifierA005, clientDataSourceIdentifierA006, clientDataSourceIdentifierA007, clientDataSourceIdentifierA008, clientDataSourceIdentifierA009, clientDataSourceIdentifierA0010, clientDataSourceIdentifierA0011, clientDataSourceIdentifierA0012, clientDataSourceIdentifierA0013, clientDataSourceIdentifierA0014, clientDataSourceIdentifierA0015, clientDataSourceIdentifierA0016, clientDataSourceIdentifierA0017, clientDataSourceIdentifierA0018, clientDataSourceIdentifierA0019, clientDataSourceIdentifierA0020, clientDataSourceIdentifierA0021, clientDataSourceIdentifierA0022, clientDataSourceIdentifierA0023, clientDataSourceIdentifierA0024, clientDataSourceIdentifierA0025, clientDataSourceIdentifierA0026, clientDataSourceIdentifierA0027}, 0, clientDataSourceIdentifierArr, 0, 27);
        System.arraycopy(new ClientDataSourceIdentifier[]{clientDataSourceIdentifierA0028, clientDataSourceIdentifierA0029, clientDataSourceIdentifierA0030, clientDataSourceIdentifierA0031, clientDataSourceIdentifierA0032, clientDataSourceIdentifierA0033, clientDataSourceIdentifierA0034, clientDataSourceIdentifierA0035, clientDataSourceIdentifierA0036, clientDataSourceIdentifierA0037, clientDataSourceIdentifierA0038, clientDataSourceIdentifierA0039, clientDataSourceIdentifierA0040, clientDataSourceIdentifierA0041, clientDataSourceIdentifierA0042, clientDataSourceIdentifierA0043, clientDataSourceIdentifierA0044, clientDataSourceIdentifierA0045, clientDataSourceIdentifierA0046, clientDataSourceIdentifierA0047, clientDataSourceIdentifierA0048, clientDataSourceIdentifierA0049, clientDataSourceIdentifierA0050, clientDataSourceIdentifierA0051, clientDataSourceIdentifierA0052, clientDataSourceIdentifierA0053, clientDataSourceIdentifierA0054}, 0, clientDataSourceIdentifierArr, 27, 27);
        System.arraycopy(new ClientDataSourceIdentifier[]{clientDataSourceIdentifierA0055, clientDataSourceIdentifierA0056, clientDataSourceIdentifierA0057, clientDataSourceIdentifierA0058, clientDataSourceIdentifierA0059, clientDataSourceIdentifierA0060}, 0, clientDataSourceIdentifierArr, 54, 6);
        A02 = clientDataSourceIdentifierArr;
        C268916y c268916yA00 = AbstractC269016z.A00(clientDataSourceIdentifierArr);
        A01 = c268916yA00;
        CREATOR = EGL.A00(70);
        A00 = (ClientDataSourceIdentifier[]) c268916yA00.toArray(new ClientDataSourceIdentifier[0]);
    }

    public ClientDataSourceIdentifier(String str, int i, String str2) {
        super(str, i);
        this._loggingName = str2;
    }

    public static ClientDataSourceIdentifier A00(String str, String str2, int i) {
        return new ClientDataSourceIdentifier(str, i, str2);
    }

    public static ClientDataSourceIdentifier valueOf(String str) {
        return (ClientDataSourceIdentifier) Enum.valueOf(ClientDataSourceIdentifier.class, str);
    }

    public static ClientDataSourceIdentifier[] values() {
        return (ClientDataSourceIdentifier[]) A02.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        return this._loggingName;
    }

    @Override // p000X.HNT
    public String BJC() {
        Fn4 fn4 = Fn4.$redex_init_class;
        int iOrdinal = ordinal();
        return AbstractC1721982k.A00(iOrdinal != 5 ? iOrdinal != 6 ? C0RG.A00 : C0RG.A0C : C0RG.A01);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this._loggingName);
    }
}
