package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39753IuM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39753IuM[] A01;
    public static final EnumC39753IuM A02;
    public static final EnumC39753IuM A03;

    static {
        EnumC39753IuM enumC39753IuM = new EnumC39753IuM("SPACING", 0);
        A03 = enumC39753IuM;
        EnumC39753IuM enumC39753IuM2 = new EnumC39753IuM("LINE_DIVIDER", 1);
        A02 = enumC39753IuM2;
        EnumC39753IuM[] enumC39753IuMArr = {enumC39753IuM, enumC39753IuM2};
        A01 = enumC39753IuMArr;
        A00 = AbstractC269016z.A00(enumC39753IuMArr);
    }

    public EnumC39753IuM(String str, int i) {
    }

    public static EnumC39753IuM valueOf(String str) {
        return (EnumC39753IuM) Enum.valueOf(EnumC39753IuM.class, str);
    }

    public static EnumC39753IuM[] values() {
        return (EnumC39753IuM[]) A01.clone();
    }
}
