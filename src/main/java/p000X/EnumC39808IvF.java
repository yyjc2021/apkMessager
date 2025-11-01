package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39808IvF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39808IvF[] A01;
    public static final EnumC39808IvF A02;
    public static final EnumC39808IvF A03;
    public static final EnumC39808IvF A04;
    public static final EnumC39808IvF A05;

    static {
        EnumC39808IvF enumC39808IvF = new EnumC39808IvF("GRID_VERTICAL_SECTIONS", 0);
        A03 = enumC39808IvF;
        EnumC39808IvF enumC39808IvF2 = new EnumC39808IvF("GRID_HORIZONTAL_SECTIONS", 1);
        A02 = enumC39808IvF2;
        EnumC39808IvF enumC39808IvF3 = new EnumC39808IvF("HYBRID", 2);
        A04 = enumC39808IvF3;
        EnumC39808IvF enumC39808IvF4 = new EnumC39808IvF("LIST", 3);
        A05 = enumC39808IvF4;
        EnumC39808IvF[] enumC39808IvFArr = {enumC39808IvF, enumC39808IvF2, enumC39808IvF3, enumC39808IvF4};
        A01 = enumC39808IvFArr;
        A00 = AbstractC269016z.A00(enumC39808IvFArr);
    }

    public EnumC39808IvF(String str, int i) {
    }

    public static EnumC39808IvF valueOf(String str) {
        return (EnumC39808IvF) Enum.valueOf(EnumC39808IvF.class, str);
    }

    public static EnumC39808IvF[] values() {
        return (EnumC39808IvF[]) A01.clone();
    }
}
