package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MHd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46595MHd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46595MHd[] A01;
    public static final EnumC46595MHd A02;
    public static final EnumC46595MHd A03;
    public static final EnumC46595MHd A04;
    public static final EnumC46595MHd A05;
    public static final EnumC46595MHd A06;
    public static final EnumC46595MHd A07;
    public static final EnumC46595MHd A08;
    public final String keyName;

    static {
        EnumC46595MHd enumC46595MHd = new EnumC46595MHd("MESSAGING_ADS", 0, "messaging_ads");
        A05 = enumC46595MHd;
        EnumC46595MHd enumC46595MHd2 = new EnumC46595MHd("CATALOG", 1, "catalog");
        A03 = enumC46595MHd2;
        EnumC46595MHd enumC46595MHd3 = new EnumC46595MHd("FAQ", 2, "faq");
        A04 = enumC46595MHd3;
        EnumC46595MHd enumC46595MHd4 = new EnumC46595MHd("RESPONSIVE_GUIDE", 3, "responsive_guide");
        A06 = enumC46595MHd4;
        EnumC46595MHd enumC46595MHd5 = new EnumC46595MHd("SAVED_REPLY", 4, "saved_reply");
        A07 = enumC46595MHd5;
        EnumC46595MHd enumC46595MHd6 = new EnumC46595MHd("SUGGESTED_REPLY", 5, "suggested_reply");
        A08 = enumC46595MHd6;
        EnumC46595MHd enumC46595MHd7 = new EnumC46595MHd("AUTO_REPLY", 6, "auto_reply");
        A02 = enumC46595MHd7;
        EnumC46595MHd[] enumC46595MHdArr = {enumC46595MHd, enumC46595MHd2, enumC46595MHd3, enumC46595MHd4, enumC46595MHd5, enumC46595MHd6, enumC46595MHd7};
        A01 = enumC46595MHdArr;
        A00 = AbstractC269016z.A00(enumC46595MHdArr);
    }

    public EnumC46595MHd(String str, int i, String str2) {
        this.keyName = str2;
    }

    public static EnumC46595MHd valueOf(String str) {
        return (EnumC46595MHd) Enum.valueOf(EnumC46595MHd.class, str);
    }

    public static EnumC46595MHd[] values() {
        return (EnumC46595MHd[]) A01.clone();
    }
}
