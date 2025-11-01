package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39832Ivd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39832Ivd[] A01;
    public static final EnumC39832Ivd A02;
    public static final EnumC39832Ivd A03;
    public static final EnumC39832Ivd A04;
    public static final EnumC39832Ivd A05;
    public static final EnumC39832Ivd A06;
    public static final EnumC39832Ivd A07;
    public static final EnumC39832Ivd A08;

    static {
        EnumC39832Ivd enumC39832Ivd = new EnumC39832Ivd("TRANSLATE", 0);
        A07 = enumC39832Ivd;
        EnumC39832Ivd enumC39832Ivd2 = new EnumC39832Ivd("SCALE", 1);
        A06 = enumC39832Ivd2;
        EnumC39832Ivd enumC39832Ivd3 = new EnumC39832Ivd("ROTATE", 2);
        A05 = enumC39832Ivd3;
        EnumC39832Ivd enumC39832Ivd4 = new EnumC39832Ivd("FLIP", 3);
        A04 = enumC39832Ivd4;
        EnumC39832Ivd enumC39832Ivd5 = new EnumC39832Ivd("VISIBILITY_CHANGED", 4);
        A08 = enumC39832Ivd5;
        EnumC39832Ivd enumC39832Ivd6 = new EnumC39832Ivd("ASSET_LOADED", 5);
        A02 = enumC39832Ivd6;
        EnumC39832Ivd enumC39832Ivd7 = new EnumC39832Ivd("DYNAMIC_COLOR_CHANGED", 6);
        A03 = enumC39832Ivd7;
        EnumC39832Ivd[] enumC39832IvdArr = {enumC39832Ivd, enumC39832Ivd2, enumC39832Ivd3, enumC39832Ivd4, enumC39832Ivd5, enumC39832Ivd6, enumC39832Ivd7};
        A01 = enumC39832IvdArr;
        A00 = AbstractC269016z.A00(enumC39832IvdArr);
    }

    public EnumC39832Ivd(String str, int i) {
    }

    public static EnumC39832Ivd valueOf(String str) {
        return (EnumC39832Ivd) Enum.valueOf(EnumC39832Ivd.class, str);
    }

    public static EnumC39832Ivd[] values() {
        return (EnumC39832Ivd[]) A01.clone();
    }
}
