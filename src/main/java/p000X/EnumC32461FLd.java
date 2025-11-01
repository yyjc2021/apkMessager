package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FLd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32461FLd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32461FLd[] A01;
    public static final EnumC32461FLd A02;
    public static final EnumC32461FLd A03;
    public static final EnumC32461FLd A04;
    public static final EnumC32461FLd A05;
    public final String analyticsTag;
    public final long unitId;

    static {
        EnumC32461FLd enumC32461FLd = new EnumC32461FLd(1702060250031255L, "ACTIVE_NOW", 0, "active_now");
        A02 = enumC32461FLd;
        EnumC32461FLd enumC32461FLd2 = new EnumC32461FLd(548653741981572L, "MONTAGE", 1, "montage_composer");
        A03 = enumC32461FLd2;
        EnumC32461FLd enumC32461FLd3 = new EnumC32461FLd(304459647109904L, "PEOPLE_TAB_HONEYCOMB_ACTIVE_NOW", 2, "people_tab_honeycomb_active_now");
        A04 = enumC32461FLd3;
        EnumC32461FLd enumC32461FLd4 = new EnumC32461FLd(1298339067772717L, "SEE_ALL_ACTIVE", 3, "see_all_active");
        A05 = enumC32461FLd4;
        EnumC32461FLd[] enumC32461FLdArr = {enumC32461FLd, enumC32461FLd2, enumC32461FLd3, enumC32461FLd4};
        A01 = enumC32461FLdArr;
        A00 = AbstractC269016z.A00(enumC32461FLdArr);
    }

    public EnumC32461FLd(long j, String str, int i, String str2) {
        this.analyticsTag = str2;
        this.unitId = j;
    }

    public static EnumC32461FLd valueOf(String str) {
        return (EnumC32461FLd) Enum.valueOf(EnumC32461FLd.class, str);
    }

    public static EnumC32461FLd[] values() {
        return (EnumC32461FLd[]) A01.clone();
    }
}
