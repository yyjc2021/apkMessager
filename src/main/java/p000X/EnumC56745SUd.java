package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SUd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56745SUd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56745SUd[] A01;
    public static final EnumC56745SUd A02;
    public static final EnumC56745SUd A03;
    public static final EnumC56745SUd A04;
    public static final EnumC56745SUd A05;
    public static final EnumC56745SUd A06;
    public static final EnumC56745SUd A07;
    public final String value;

    static {
        EnumC56745SUd enumC56745SUd = new EnumC56745SUd("NONE", 0, "");
        A04 = enumC56745SUd;
        EnumC56745SUd enumC56745SUd2 = new EnumC56745SUd("TIMESTAMP", 1, "timestamp");
        A06 = enumC56745SUd2;
        EnumC56745SUd enumC56745SUd3 = new EnumC56745SUd("WATCH_MOVIE", 2, "watch_movie");
        A07 = enumC56745SUd3;
        EnumC56745SUd enumC56745SUd4 = new EnumC56745SUd("GET_RIDE", 3, "get_ride");
        A03 = enumC56745SUd4;
        EnumC56745SUd enumC56745SUd5 = new EnumC56745SUd("BUSINESS_PURCHASE", 4, "business_purchase");
        A02 = enumC56745SUd5;
        EnumC56745SUd enumC56745SUd6 = new EnumC56745SUd("P2P_PAYMENT", 5, "p2p_payment");
        A05 = enumC56745SUd6;
        EnumC56745SUd[] enumC56745SUdArr = {enumC56745SUd, enumC56745SUd2, enumC56745SUd3, enumC56745SUd4, enumC56745SUd5, enumC56745SUd6};
        A01 = enumC56745SUdArr;
        A00 = AbstractC269016z.A00(enumC56745SUdArr);
    }

    public EnumC56745SUd(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC56745SUd valueOf(String str) {
        return (EnumC56745SUd) Enum.valueOf(EnumC56745SUd.class, str);
    }

    public static EnumC56745SUd[] values() {
        return (EnumC56745SUd[]) A01.clone();
    }
}
