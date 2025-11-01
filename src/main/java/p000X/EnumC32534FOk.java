package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32534FOk implements C4BU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32534FOk[] A01;
    public static final EnumC32534FOk A02;
    public static final EnumC32534FOk A03;
    public static final EnumC32534FOk A04;
    public static final EnumC32534FOk A05;
    public static final EnumC32534FOk A06;
    public static final EnumC32534FOk A07;
    public static final EnumC32534FOk A08;
    public static final EnumC32534FOk A09;
    public static final EnumC32534FOk A0A;
    public static final EnumC32534FOk A0B;
    public final String _loggingName;

    static {
        EnumC32534FOk enumC32534FOk = new EnumC32534FOk("SERVER_ENTITIES_NAMED_DSQ1_CONTACT_AND_GROUP", 0, "sdk_server_entities_named_dsq1_contact_and_group");
        A04 = enumC32534FOk;
        EnumC32534FOk enumC32534FOk2 = new EnumC32534FOk("SERVER_ENTITIES_NAMED_DSQ1_NON_CONTACT", 1, "sdk_server_entities_named_dsq1_non_contact");
        A08 = enumC32534FOk2;
        EnumC32534FOk enumC32534FOk3 = new EnumC32534FOk("SERVER_ENTITIES_NAMED_DSQ1_MESSAGE_SEARCH", 2, "sdk_server_entities_named_dsq1_message_search");
        A06 = enumC32534FOk3;
        EnumC32534FOk enumC32534FOk4 = new EnumC32534FOk("SERVER_ENTITIES_NAMED_DSQ1_PAGE_AND_GAME", 3, "sdk_server_entities_named_dsq1_page_and_game");
        A09 = enumC32534FOk4;
        EnumC32534FOk enumC32534FOk5 = new EnumC32534FOk("SERVER_ENTITIES_NAMED_DSQ1_COMMUNITY_MESSAGING_THREAD", 4, "sdk_server_entities_named_dsq1_community_messaging_thread");
        A03 = enumC32534FOk5;
        EnumC32534FOk enumC32534FOk6 = new EnumC32534FOk("SERVER_ENTITIES_NAMED_DSQ1_RECOMMENDED_COMMUNITIES", 5, "sdk_server_entities_named_dsq1_recommended_communities");
        A0A = enumC32534FOk6;
        EnumC32534FOk enumC32534FOk7 = new EnumC32534FOk("SERVER_ENTITIES_NAMED_DSQ1_AI_BOTS", 6, "sdk_server_entities_named_dsq1_ai_bots");
        A02 = enumC32534FOk7;
        EnumC32534FOk enumC32534FOk8 = new EnumC32534FOk("SERVER_ENTITIES_NAMED_DSQ1_UNJOINED_COMMUNITIES", 7, "sdk_server_entities_named_dsq1_unjoined_communities");
        A0B = enumC32534FOk8;
        EnumC32534FOk enumC32534FOk9 = new EnumC32534FOk("SERVER_ENTITIES_NAMED_DSQ1_MEDIA_QUERY_STATE", 8, "sdk_server_entities_named_dsq1_media_query_state");
        A05 = enumC32534FOk9;
        EnumC32534FOk enumC32534FOk10 = new EnumC32534FOk("SERVER_ENTITIES_NAMED_DSQ1_META_AI_TYPEAHEAD", 9, "sdk_server_entities_named_dsq1_meta_ai_typeahead");
        A07 = enumC32534FOk10;
        EnumC32534FOk[] enumC32534FOkArr = {enumC32534FOk, enumC32534FOk2, enumC32534FOk3, enumC32534FOk4, enumC32534FOk5, enumC32534FOk6, enumC32534FOk7, enumC32534FOk8, enumC32534FOk9, enumC32534FOk10, new EnumC32534FOk("SERVER_ENTITIES_NAMED_DSQ1_PHONE_CONTACTS_SECTION", 10, "sdk_server_entities_named_dsq1_phone_contacts_section")};
        A01 = enumC32534FOkArr;
        A00 = AbstractC269016z.A00(enumC32534FOkArr);
    }

    public EnumC32534FOk(String str, int i, String str2) {
        this._loggingName = str2;
    }

    public static EnumC32534FOk valueOf(String str) {
        return (EnumC32534FOk) Enum.valueOf(EnumC32534FOk.class, str);
    }

    public static EnumC32534FOk[] values() {
        return (EnumC32534FOk[]) A01.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        return this._loggingName;
    }
}
