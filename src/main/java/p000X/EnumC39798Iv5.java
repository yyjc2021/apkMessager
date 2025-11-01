package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iv5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39798Iv5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39798Iv5[] A01;
    public static final EnumC39798Iv5 A02;
    public static final EnumC39798Iv5 A03;
    public static final EnumC39798Iv5 A04;
    public static final EnumC39798Iv5 A05;

    static {
        EnumC39798Iv5 enumC39798Iv5 = new EnumC39798Iv5("OPEN_FB_POPUP", 0);
        A04 = enumC39798Iv5;
        EnumC39798Iv5 enumC39798Iv52 = new EnumC39798Iv5("UPDATE_FB_POPUP", 1);
        A05 = enumC39798Iv52;
        EnumC39798Iv5 enumC39798Iv53 = new EnumC39798Iv5("DOWNLOAD_FB_POPUP", 2);
        A02 = enumC39798Iv53;
        EnumC39798Iv5 enumC39798Iv54 = new EnumC39798Iv5("LOG_IN_POPUP", 3);
        A03 = enumC39798Iv54;
        EnumC39798Iv5[] enumC39798Iv5Arr = {enumC39798Iv5, enumC39798Iv52, enumC39798Iv53, enumC39798Iv54};
        A01 = enumC39798Iv5Arr;
        A00 = AbstractC269016z.A00(enumC39798Iv5Arr);
    }

    public EnumC39798Iv5(String str, int i) {
    }

    public static EnumC39798Iv5 valueOf(String str) {
        return (EnumC39798Iv5) Enum.valueOf(EnumC39798Iv5.class, str);
    }

    public static EnumC39798Iv5[] values() {
        return (EnumC39798Iv5[]) A01.clone();
    }
}
