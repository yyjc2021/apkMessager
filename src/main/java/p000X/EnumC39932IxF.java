package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39932IxF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39932IxF[] A01;
    public static final EnumC39932IxF A02;
    public static final EnumC39932IxF A03;
    public final int borderWidth = 1;
    public final EnumC25909CJh fdsShapeType;
    public final int glimmerBorderRadius;

    static {
        EnumC39932IxF enumC39932IxF = new EnumC39932IxF(EnumC25909CJh.A02, "ACTOR", 0, 0);
        A02 = enumC39932IxF;
        EnumC39932IxF enumC39932IxF2 = new EnumC39932IxF(EnumC25909CJh.A04, "NON_ACTOR", 1, 8);
        A03 = enumC39932IxF2;
        EnumC39932IxF[] enumC39932IxFArr = {enumC39932IxF, enumC39932IxF2};
        A01 = enumC39932IxFArr;
        A00 = AbstractC269016z.A00(enumC39932IxFArr);
    }

    public EnumC39932IxF(EnumC25909CJh enumC25909CJh, String str, int i, int i2) {
        this.glimmerBorderRadius = i2;
        this.fdsShapeType = enumC25909CJh;
    }

    public static EnumC39932IxF valueOf(String str) {
        return (EnumC39932IxF) Enum.valueOf(EnumC39932IxF.class, str);
    }

    public static EnumC39932IxF[] values() {
        return (EnumC39932IxF[]) A01.clone();
    }
}
