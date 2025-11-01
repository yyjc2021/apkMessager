package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC57382hd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC57382hd[] A01;
    public static final EnumC57382hd A02;
    public static final EnumC57382hd A03;
    public static final EnumC57382hd A04;
    public static final EnumC57382hd A05;
    public static final EnumC57382hd A06;
    public static final EnumC57382hd A07;
    public static final EnumC57382hd A08;
    public static final EnumC57382hd A09;
    public static final EnumC57382hd A0A;
    public static final EnumC57382hd A0B;
    public static final EnumC57382hd A0C;
    public static final EnumC57382hd A0D;
    public static final EnumC57382hd A0E;
    public static final EnumC57382hd A0F;
    public static final EnumC57382hd A0G;
    public static final EnumC57382hd A0H;
    public static final EnumC57382hd A0I;
    public final String dbName;

    static {
        EnumC57382hd enumC57382hd = new EnumC57382hd("NONE", 0, "none");
        A0E = enumC57382hd;
        EnumC57382hd enumC57382hd2 = new EnumC57382hd("GROUPS", 1, "groups");
        A09 = enumC57382hd2;
        EnumC57382hd enumC57382hd3 = new EnumC57382hd("ONE_TO_ONE", 2, "one_to_one");
        A0F = enumC57382hd3;
        EnumC57382hd enumC57382hd4 = new EnumC57382hd("UNREAD", 3, "unread");
        A0I = enumC57382hd4;
        EnumC57382hd enumC57382hd5 = new EnumC57382hd("PINNED", 4, "pinned");
        A0G = enumC57382hd5;
        EnumC57382hd enumC57382hd6 = new EnumC57382hd("READ_BUT_UNRESPONDED", 5, "read_but_unresponded");
        A0H = enumC57382hd6;
        EnumC57382hd enumC57382hd7 = new EnumC57382hd("BUSINESS_INBOX_FOLLOW_UP", 6, "business_inbox_follow_up");
        A05 = enumC57382hd7;
        EnumC57382hd enumC57382hd8 = new EnumC57382hd("FAVORITED_THREADS", 7, "favorited_threads");
        A07 = enumC57382hd8;
        EnumC57382hd enumC57382hd9 = new EnumC57382hd("DRAFTS", 8, "drafts");
        A06 = enumC57382hd9;
        EnumC57382hd enumC57382hd10 = new EnumC57382hd("FROM_ADS", 9, "from_ads");
        A08 = enumC57382hd10;
        EnumC57382hd enumC57382hd11 = new EnumC57382hd("BIIM_PRIORITY", 10, "biim_priority");
        A04 = enumC57382hd11;
        EnumC57382hd enumC57382hd12 = new EnumC57382hd("BIIM_HIGH_INTENT", 11, "biim_high_intent");
        A02 = enumC57382hd12;
        EnumC57382hd enumC57382hd13 = new EnumC57382hd("BIIM_OUTBOUND", 12, "biim_outbound");
        A03 = enumC57382hd13;
        EnumC57382hd enumC57382hd14 = new EnumC57382hd("MARKETPLACE_UNRESPONDED", 13, "marketplace_unresponded");
        A0C = enumC57382hd14;
        EnumC57382hd enumC57382hd15 = new EnumC57382hd("MARKETPLACE_RESPONDED", 14, "marketplace_responded");
        A0B = enumC57382hd15;
        EnumC57382hd enumC57382hd16 = new EnumC57382hd("MARKETPLACE_VERY_RESPONSIVE", 15, "marketplace_very_responsive");
        A0D = enumC57382hd16;
        EnumC57382hd enumC57382hd17 = new EnumC57382hd("MARKETPLACE_HIGHLY_RATED", 16, "marketplace_highly_rated");
        A0A = enumC57382hd17;
        EnumC57382hd[] enumC57382hdArr = {enumC57382hd, enumC57382hd2, enumC57382hd3, enumC57382hd4, enumC57382hd5, enumC57382hd6, enumC57382hd7, enumC57382hd8, enumC57382hd9, enumC57382hd10, enumC57382hd11, enumC57382hd12, enumC57382hd13, enumC57382hd14, enumC57382hd15, enumC57382hd16, enumC57382hd17};
        A01 = enumC57382hdArr;
        A00 = AbstractC269016z.A00(enumC57382hdArr);
    }

    public EnumC57382hd(String str, int i, String str2) {
        this.dbName = str2;
    }

    public static EnumC57382hd valueOf(String str) {
        return (EnumC57382hd) Enum.valueOf(EnumC57382hd.class, str);
    }

    public static EnumC57382hd[] values() {
        return (EnumC57382hd[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.dbName;
    }
}
