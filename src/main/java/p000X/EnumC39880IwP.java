package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39880IwP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39880IwP[] A01;
    public static final EnumC39880IwP A02;
    public static final EnumC39880IwP A03;
    public static final EnumC39880IwP A04;
    public static final EnumC39880IwP A05;
    public final String value;

    static {
        EnumC39880IwP enumC39880IwP = new EnumC39880IwP("TOP", 0, "top");
        A05 = enumC39880IwP;
        EnumC39880IwP enumC39880IwP2 = new EnumC39880IwP("BOTTOM", 1, "bottom");
        A02 = enumC39880IwP2;
        EnumC39880IwP enumC39880IwP3 = new EnumC39880IwP("LEFT", 2, "left");
        A03 = enumC39880IwP3;
        EnumC39880IwP enumC39880IwP4 = new EnumC39880IwP("RIGHT", 3, "right");
        A04 = enumC39880IwP4;
        EnumC39880IwP[] enumC39880IwPArr = {enumC39880IwP, enumC39880IwP2, enumC39880IwP3, enumC39880IwP4};
        A01 = enumC39880IwPArr;
        A00 = AbstractC269016z.A00(enumC39880IwPArr);
    }

    public EnumC39880IwP(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC39880IwP valueOf(String str) {
        return (EnumC39880IwP) Enum.valueOf(EnumC39880IwP.class, str);
    }

    public static EnumC39880IwP[] values() {
        return (EnumC39880IwP[]) A01.clone();
    }
}
