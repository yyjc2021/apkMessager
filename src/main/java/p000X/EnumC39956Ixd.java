package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ixd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39956Ixd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39956Ixd[] A01;
    public static final EnumC39956Ixd A02;
    public static final EnumC39956Ixd A03;
    public static final EnumC39956Ixd A04;
    public static final EnumC39956Ixd A05;
    public static final EnumC39956Ixd A06;
    public static final EnumC39956Ixd A07;
    public static final EnumC39956Ixd A08;
    public static final EnumC39956Ixd A09;

    static {
        EnumC39956Ixd enumC39956Ixd = new EnumC39956Ixd("Initial", 0);
        A03 = enumC39956Ixd;
        EnumC39956Ixd enumC39956Ixd2 = new EnumC39956Ixd("Loading", 1);
        A04 = enumC39956Ixd2;
        EnumC39956Ixd enumC39956Ixd3 = new EnumC39956Ixd("Failed", 2);
        A02 = enumC39956Ixd3;
        EnumC39956Ixd enumC39956Ixd4 = new EnumC39956Ixd("Success", 3);
        A09 = enumC39956Ixd4;
        EnumC39956Ixd enumC39956Ixd5 = new EnumC39956Ixd("RefreshLoading", 4);
        A08 = enumC39956Ixd5;
        EnumC39956Ixd enumC39956Ixd6 = new EnumC39956Ixd("NextPageLoading", 5);
        A06 = enumC39956Ixd6;
        EnumC39956Ixd enumC39956Ixd7 = new EnumC39956Ixd("NextPageSuccess", 6);
        A07 = enumC39956Ixd7;
        EnumC39956Ixd enumC39956Ixd8 = new EnumC39956Ixd("NextPageFailed", 7);
        A05 = enumC39956Ixd8;
        EnumC39956Ixd[] enumC39956IxdArr = {enumC39956Ixd, enumC39956Ixd2, enumC39956Ixd3, enumC39956Ixd4, enumC39956Ixd5, enumC39956Ixd6, enumC39956Ixd7, enumC39956Ixd8};
        A01 = enumC39956IxdArr;
        A00 = AbstractC269016z.A00(enumC39956IxdArr);
    }

    public EnumC39956Ixd(String str, int i) {
    }

    public static EnumC39956Ixd valueOf(String str) {
        return (EnumC39956Ixd) Enum.valueOf(EnumC39956Ixd.class, str);
    }

    public static EnumC39956Ixd[] values() {
        return (EnumC39956Ixd[]) A01.clone();
    }

    public final boolean A00() {
        return this == A04 || this == A08 || this == A06;
    }
}
