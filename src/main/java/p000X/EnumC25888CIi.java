package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25888CIi {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25888CIi[] A01;
    public static final EnumC25888CIi A02;
    public static final EnumC25888CIi A03;

    static {
        EnumC25888CIi enumC25888CIi = new EnumC25888CIi("FRONT", 0);
        A03 = enumC25888CIi;
        EnumC25888CIi enumC25888CIi2 = new EnumC25888CIi("BACK", 1);
        A02 = enumC25888CIi2;
        EnumC25888CIi[] enumC25888CIiArr = {enumC25888CIi, enumC25888CIi2};
        A01 = enumC25888CIiArr;
        A00 = AbstractC269016z.A00(enumC25888CIiArr);
    }

    public EnumC25888CIi(String str, int i) {
    }

    public static EnumC25888CIi valueOf(String str) {
        return (EnumC25888CIi) Enum.valueOf(EnumC25888CIi.class, str);
    }

    public static EnumC25888CIi[] values() {
        return (EnumC25888CIi[]) A01.clone();
    }
}
