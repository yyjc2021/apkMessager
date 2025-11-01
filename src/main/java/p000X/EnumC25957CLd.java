package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25957CLd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25957CLd[] A01;
    public static final EnumC25957CLd A02;
    public static final EnumC25957CLd A03;
    public static final EnumC25957CLd A04;
    public static final EnumC25957CLd A05;
    public final Integer intValue;
    public final String stringValue;

    static {
        EnumC25957CLd enumC25957CLd = new EnumC25957CLd(1, "CONSUMPTION_VIEW_IMPRESSION", "CONSUMPTION_VIEW_IMPRESSION", 0);
        A03 = enumC25957CLd;
        EnumC25957CLd enumC25957CLd2 = new EnumC25957CLd(2, "REPLY", "REPLY", 1);
        A05 = enumC25957CLd2;
        EnumC25957CLd enumC25957CLd3 = new EnumC25957CLd(null, "ACTIVE_NOW_TRAY_IMPRESSION", "ACTIVE_NOW_TRAY_IMPRESSION", 2);
        A02 = enumC25957CLd3;
        EnumC25957CLd enumC25957CLd4 = new EnumC25957CLd(null, "REACTION", "REACTION", 3);
        A04 = enumC25957CLd4;
        EnumC25957CLd[] enumC25957CLdArr = {enumC25957CLd, enumC25957CLd2, enumC25957CLd3, enumC25957CLd4};
        A01 = enumC25957CLdArr;
        A00 = AbstractC269016z.A00(enumC25957CLdArr);
    }

    public EnumC25957CLd(Integer num, String str, String str2, int i) {
        this.intValue = num;
        this.stringValue = str2;
    }

    public static EnumC25957CLd valueOf(String str) {
        return (EnumC25957CLd) Enum.valueOf(EnumC25957CLd.class, str);
    }

    public static EnumC25957CLd[] values() {
        return (EnumC25957CLd[]) A01.clone();
    }
}
