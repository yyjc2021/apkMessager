package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iv0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39793Iv0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39793Iv0[] A01;
    public static final EnumC39793Iv0 A02;
    public static final EnumC39793Iv0 A03;
    public static final EnumC39793Iv0 A04;
    public static final EnumC39793Iv0 A05;

    static {
        EnumC39793Iv0 enumC39793Iv0 = new EnumC39793Iv0("LEVEL0", 0);
        A02 = enumC39793Iv0;
        EnumC39793Iv0 enumC39793Iv02 = new EnumC39793Iv0("LEVEL1", 1);
        A03 = enumC39793Iv02;
        EnumC39793Iv0 enumC39793Iv03 = new EnumC39793Iv0("LEVEL2", 2);
        A04 = enumC39793Iv03;
        EnumC39793Iv0 enumC39793Iv04 = new EnumC39793Iv0("LEVEL3", 3);
        A05 = enumC39793Iv04;
        EnumC39793Iv0[] enumC39793Iv0Arr = {enumC39793Iv0, enumC39793Iv02, enumC39793Iv03, enumC39793Iv04, new EnumC39793Iv0("LEVEL4", 4)};
        A01 = enumC39793Iv0Arr;
        A00 = AbstractC269016z.A00(enumC39793Iv0Arr);
    }

    public EnumC39793Iv0(String str, int i) {
    }

    public static EnumC39793Iv0 valueOf(String str) {
        return (EnumC39793Iv0) Enum.valueOf(EnumC39793Iv0.class, str);
    }

    public static EnumC39793Iv0[] values() {
        return (EnumC39793Iv0[]) A01.clone();
    }
}
