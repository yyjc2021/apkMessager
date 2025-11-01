package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39805IvC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39805IvC[] A01;
    public static final EnumC39805IvC A02;
    public static final EnumC39805IvC A03;
    public static final EnumC39805IvC A04;
    public static final EnumC39805IvC A05;

    static {
        EnumC39805IvC enumC39805IvC = new EnumC39805IvC("SAVE_MEDIA", 0);
        A04 = enumC39805IvC;
        EnumC39805IvC enumC39805IvC2 = new EnumC39805IvC("FORWARD", 1);
        A02 = enumC39805IvC2;
        EnumC39805IvC enumC39805IvC3 = new EnumC39805IvC("SHARE", 2);
        A05 = enumC39805IvC3;
        EnumC39805IvC enumC39805IvC4 = new EnumC39805IvC("MAKE_PROFILE_PICTURE", 3);
        A03 = enumC39805IvC4;
        EnumC39805IvC[] enumC39805IvCArr = {enumC39805IvC, enumC39805IvC2, enumC39805IvC3, enumC39805IvC4};
        A01 = enumC39805IvCArr;
        A00 = AbstractC269016z.A00(enumC39805IvCArr);
    }

    public EnumC39805IvC(String str, int i) {
    }

    public static EnumC39805IvC valueOf(String str) {
        return (EnumC39805IvC) Enum.valueOf(EnumC39805IvC.class, str);
    }

    public static EnumC39805IvC[] values() {
        return (EnumC39805IvC[]) A01.clone();
    }
}
