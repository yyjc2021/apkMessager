package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32535FOl implements C4BU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32535FOl[] A01;
    public static final EnumC32535FOl A02;
    public static final EnumC32535FOl A03;
    public static final EnumC32535FOl A04;
    public static final EnumC32535FOl A05;
    public static final EnumC32535FOl A06;
    public static final EnumC32535FOl A07;
    public static final EnumC32535FOl A08;
    public static final EnumC32535FOl A09;
    public static final EnumC32535FOl A0A;
    public static final EnumC32535FOl A0B;
    public static final EnumC32535FOl A0C;
    public static final EnumC32535FOl A0D;
    public static final EnumC32535FOl A0E;
    public static final EnumC32535FOl A0F;
    public static final EnumC32535FOl A0G;
    public final String _loggingName;

    static {
        EnumC32535FOl enumC32535FOl = new EnumC32535FOl("CONTACTS_GROUPS", 0, "contacts_groups");
        A04 = enumC32535FOl;
        EnumC32535FOl enumC32535FOl2 = new EnumC32535FOl("MESSAGE_SEARCH", 1, "message_search");
        A09 = enumC32535FOl2;
        EnumC32535FOl enumC32535FOl3 = new EnumC32535FOl("NONCONTACTS", 2, "noncontacts");
        A0C = enumC32535FOl3;
        EnumC32535FOl enumC32535FOl4 = new EnumC32535FOl("IG_NONCONTACT_FOLLOWINGS", 3, "ig_noncontact_followings");
        A06 = enumC32535FOl4;
        EnumC32535FOl enumC32535FOl5 = new EnumC32535FOl("IG_NONCONTACT_NONFOLLOWINGS", 4, "ig_noncontact_nonfollowings");
        A07 = enumC32535FOl5;
        EnumC32535FOl enumC32535FOl6 = new EnumC32535FOl("PAGES", 5, "pages");
        A0D = enumC32535FOl6;
        EnumC32535FOl enumC32535FOl7 = new EnumC32535FOl("GROUPS", 6, "groups");
        A05 = enumC32535FOl7;
        EnumC32535FOl enumC32535FOl8 = new EnumC32535FOl("UNJOINED_GROUPS", 7, "unjoined_groups");
        A0F = enumC32535FOl8;
        EnumC32535FOl enumC32535FOl9 = new EnumC32535FOl("AI_BOTS", 8, "ai_bots");
        A02 = enumC32535FOl9;
        EnumC32535FOl enumC32535FOl10 = new EnumC32535FOl("CM_THREADS", 9, "cm_threads");
        A03 = enumC32535FOl10;
        EnumC32535FOl enumC32535FOl11 = new EnumC32535FOl("UNJOINED_COMMUNITIES", 10, "unjoined_communities");
        A0E = enumC32535FOl11;
        EnumC32535FOl enumC32535FOl12 = new EnumC32535FOl("UNJOINED_PUBLIC_CHANNELS", 11, "unjoined_public_channels");
        A0G = enumC32535FOl12;
        EnumC32535FOl enumC32535FOl13 = new EnumC32535FOl("MEDIA", 12, "media");
        A08 = enumC32535FOl13;
        EnumC32535FOl enumC32535FOl14 = new EnumC32535FOl("META_AI_TYPEAHEAD", 13, "meta_ai_typeahead");
        A0B = enumC32535FOl14;
        EnumC32535FOl enumC32535FOl15 = new EnumC32535FOl("META_AI_SNIPPET", 14, "meta_ai_snippet");
        A0A = enumC32535FOl15;
        EnumC32535FOl[] enumC32535FOlArr = {enumC32535FOl, enumC32535FOl2, enumC32535FOl3, enumC32535FOl4, enumC32535FOl5, enumC32535FOl6, enumC32535FOl7, enumC32535FOl8, enumC32535FOl9, enumC32535FOl10, enumC32535FOl11, enumC32535FOl12, enumC32535FOl13, enumC32535FOl14, enumC32535FOl15, new EnumC32535FOl("PHONE_CONTACTS", 15, "phone_contacts")};
        A01 = enumC32535FOlArr;
        A00 = AbstractC269016z.A00(enumC32535FOlArr);
    }

    public EnumC32535FOl(String str, int i, String str2) {
        this._loggingName = str2;
    }

    public static EnumC32535FOl valueOf(String str) {
        return (EnumC32535FOl) Enum.valueOf(EnumC32535FOl.class, str);
    }

    public static EnumC32535FOl[] values() {
        return (EnumC32535FOl[]) A01.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        return this._loggingName;
    }
}
