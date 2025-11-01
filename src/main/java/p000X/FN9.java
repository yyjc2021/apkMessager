package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FN9 {
    public static final EG7 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ FN9[] A02;
    public static final FN9 A03;
    public static final FN9 A04;
    public static final FN9 A05;
    public static final FN9 A06;
    public static final FN9 A07;
    public static final FN9 A08;
    public static final FN9 A09;
    public static final FN9 A0A;
    public static final FN9 A0B;
    public static final FN9 A0C;
    public static final FN9 A0D;
    public static final FN9 A0E;
    public static final FN9 A0F;
    public static final FN9 A0G;
    public static final FN9 A0H;
    public static final FN9 A0I;
    public static final FN9 A0J;
    public static final FN9 A0K;
    public static final FN9 A0L;
    public static final FN9 A0M;
    public static final FN9 A0N;
    public static final FN9 A0O;
    public static final FN9 A0P;
    public static final FN9 A0Q;
    public static final FN9 A0R;
    public static final FN9 A0S;
    public static final FN9 A0T;
    public static final FN9 A0U;
    public static final FN9 A0V;
    public static final FN9 A0W;
    public static final FN9 A0X;
    public static final FN9 A0Y;
    public static final FN9 A0Z;
    public static final FN9 A0a;
    public static final FN9 A0b;
    public final String loggingName;

    static {
        FN9 fn9A00 = A00("NULL_STATE_GROUPS", "null_state_groups", 0);
        A0J = fn9A00;
        FN9 fn9A002 = A00("NULL_STATE_RECENTS", "null_state_recents", 1);
        A0O = fn9A002;
        FN9 fn9A003 = A00("NULL_STATE_SUGGESTED", "null_state_suggested", 2);
        A0P = fn9A003;
        FN9 fn9A004 = A00("NULL_STATE_PHOTOS_AND_VIDEOS", "null_state_photos_and_videos", 3);
        A0N = fn9A004;
        FN9 fn9A005 = A00("NULL_STATE_LINKS", "null_state_links", 4);
        A0K = fn9A005;
        FN9 fn9A006 = A00("NULL_STATE_FILES", "null_state_files", 5);
        A0I = fn9A006;
        FN9 fn9A007 = A00("QUERY_RESULTS_BLENDED", "query_results_blended", 6);
        A0X = fn9A007;
        FN9 fn9A008 = A00("QUERY_BLENDED", "query_blended", 7);
        A0R = fn9A008;
        FN9 fn9A009 = A00("QUERY_BUSINESSES", "query_businesses", 8);
        A0S = fn9A009;
        FN9 fn9A0010 = A00("QUERY_MORE_PEOPLE", "query_more_people", 9);
        A0V = fn9A0010;
        FN9 fn9A0011 = A00("QUERY_MESSAGES", "query_messages", 10);
        A0T = fn9A0011;
        FN9 fn9A0012 = A00("QUERY_MESSAGES_SEE_MORE", "query_messages_see_more", 11);
        A0U = fn9A0012;
        FN9 fn9A0013 = A00("QUERY_MORE_PEOPLE_ON_MESSENGER", "query_more_people_on_messenger", 12);
        A0W = fn9A0013;
        FN9 fn9A0014 = A00("COMMUNITY_CHATS", "community_chats", 13);
        A07 = fn9A0014;
        FN9 fn9A0015 = A00("MORE_COMMUNITY_CHATS", "more_community_chats", 14);
        A0G = fn9A0015;
        FN9 fn9A0016 = A00("COMMUNITIES_AND_MORE", "communities_and_more", 15);
        A06 = fn9A0016;
        FN9 fn9A0017 = A00("RECOMMENDED_COMMUNITIES", "recommended_communities", 16);
        A0Y = fn9A0017;
        FN9 fn9A0018 = A00("RECOMMENDED_COMMUNITIES_SEE_MORE", "recommended_communities_see_more", 17);
        A0Z = fn9A0018;
        FN9 fn9A0019 = A00("SUGGESTED_COMMUNITIES", "suggested_communities", 18);
        A0a = fn9A0019;
        FN9 fn9A0020 = A00("MEDIA_QUERY_STATE", "media_query_state", 19);
        A0C = fn9A0020;
        FN9 fn9A0021 = A00("DISCOVER_COMMUNITIES", "discover_communities", 20);
        A0A = fn9A0021;
        FN9 fn9A0022 = A00("DISCOVER_CHANNELS", "discover_channels", 21);
        A09 = fn9A0022;
        FN9 fn9A0023 = A00("DISCOVER_PEOPLE", "discover_people", 22);
        A0B = fn9A0023;
        FN9 fn9A0024 = A00("NULL_STATE_PEOPLE_YOU_MAY_KNOW", "null_state_people_you_may_know", 23);
        A0M = fn9A0024;
        FN9 fn9A0025 = A00("NULL_STATE_PAGES", "null_state_pages", 24);
        A0L = fn9A0025;
        FN9 fn9A0026 = A00("NULL_STATE_CONTACTS", "null_state_contacts", 25);
        A0H = fn9A0026;
        FN9 fn9A0027 = A00("AI_BOTS", "ai_bots", 26);
        A03 = fn9A0027;
        FN9 fn9A0028 = A00("AI_BOTS_SEE_MORE", "ai_bots_see_more", 27);
        A05 = fn9A0028;
        FN9 fn9A0029 = A00("AI_BOTS_PICKER", "ai_bot_picker", 28);
        A04 = fn9A0029;
        FN9 fn9A0030 = A00("NULL_STATE_SUGGESTED_PROMPT", "null_state_suggested_prompt", 29);
        A0Q = fn9A0030;
        FN9 fn9A0031 = A00("META_AI_TYPEAHEAD", "meta_ai_typeahead", 30);
        A0F = fn9A0031;
        FN9 fn9A0032 = A00("META_AI_SNIPPET", "meta_ai_snippet", 31);
        A0E = fn9A0032;
        FN9 fn9A0033 = A00("CSAM_ERROR_STATE", "csam_error_state", 32);
        A08 = fn9A0033;
        FN9 fn9A0034 = A00("MESSAGE_SEARCH_ENTRYPOINT", "message_search_entrypoint", 33);
        A0D = fn9A0034;
        FN9 fn9A0035 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 34);
        A0b = fn9A0035;
        FN9[] fn9Arr = new FN9[35];
        System.arraycopy(new FN9[]{fn9A0028, fn9A0029, fn9A0030, fn9A0031, fn9A0032, fn9A0033, fn9A0034, fn9A0035}, C18O.A1X(new FN9[]{fn9A00, fn9A002, fn9A003, fn9A004, fn9A005, fn9A006, fn9A007, fn9A008, fn9A009, fn9A0010, fn9A0011, fn9A0012, fn9A0013, fn9A0014, fn9A0015, fn9A0016, fn9A0017, fn9A0018, fn9A0019, fn9A0020, fn9A0021, fn9A0022, fn9A0023, fn9A0024, fn9A0025, fn9A0026, fn9A0027}, fn9Arr) ? 1 : 0, fn9Arr, 27, 8);
        A02 = fn9Arr;
        A01 = AbstractC269016z.A00(fn9Arr);
        A00 = new EG7();
    }

    public FN9(String str, int i, String str2) {
        this.loggingName = str2;
    }

    public static FN9 A00(String str, String str2, int i) {
        return new FN9(str, i, str2);
    }

    public static FN9 valueOf(String str) {
        return (FN9) Enum.valueOf(FN9.class, str);
    }

    public static FN9[] values() {
        return (FN9[]) A02.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.loggingName;
    }
}
