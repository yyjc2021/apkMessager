package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39762IuV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39762IuV[] A01;
    public static final EnumC39762IuV A02;
    public static final EnumC39762IuV A03;
    public static final EnumC39762IuV A04;

    static {
        EnumC39762IuV enumC39762IuV = new EnumC39762IuV("LARGE", 0);
        A02 = enumC39762IuV;
        EnumC39762IuV enumC39762IuV2 = new EnumC39762IuV("MEDIUM", 1);
        A03 = enumC39762IuV2;
        EnumC39762IuV enumC39762IuV3 = new EnumC39762IuV("SMALL", 2);
        A04 = enumC39762IuV3;
        EnumC39762IuV[] enumC39762IuVArr = {enumC39762IuV, enumC39762IuV2, enumC39762IuV3};
        A01 = enumC39762IuVArr;
        A00 = AbstractC269016z.A00(enumC39762IuVArr);
    }

    public EnumC39762IuV(String str, int i) {
    }

    public static EnumC39762IuV valueOf(String str) {
        return (EnumC39762IuV) Enum.valueOf(EnumC39762IuV.class, str);
    }

    public static EnumC39762IuV[] values() {
        return (EnumC39762IuV[]) A01.clone();
    }
}
