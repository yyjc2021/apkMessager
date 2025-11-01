package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39936IxJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39936IxJ[] A01;
    public static final EnumC39936IxJ A02;
    public static final EnumC39936IxJ A03;
    public static final EnumC39936IxJ A04;
    public static final EnumC39936IxJ A05;
    public final EnumC41571rt backgroundColor;
    public final EnumC41571rt iconColor;
    public final EnumC41571rt textColor;

    static {
        EnumC41571rt enumC41571rt = EnumC41571rt.A29;
        EnumC41571rt enumC41571rt2 = EnumC41571rt.A20;
        EnumC41571rt enumC41571rt3 = EnumC41571rt.A1x;
        EnumC39936IxJ enumC39936IxJ = new EnumC39936IxJ(enumC41571rt, enumC41571rt2, enumC41571rt3, "DEFAULT", 0);
        A03 = enumC39936IxJ;
        EnumC39936IxJ enumC39936IxJ2 = new EnumC39936IxJ(EnumC41571rt.A2U, EnumC41571rt.A1X, EnumC41571rt.A1U, "WASH", 1);
        A05 = enumC39936IxJ2;
        EnumC39936IxJ enumC39936IxJ3 = new EnumC39936IxJ(EnumC41571rt.A0G, enumC41571rt2, enumC41571rt3, "DEEMPHASIZED", 2);
        A02 = enumC39936IxJ3;
        EnumC39936IxJ enumC39936IxJ4 = new EnumC39936IxJ(EnumC41571rt.A0X, EnumC41571rt.A1Y, EnumC41571rt.A1V, "ON_DEVICE_BACKGROUND", 3);
        A04 = enumC39936IxJ4;
        EnumC39936IxJ[] enumC39936IxJArr = {enumC39936IxJ, enumC39936IxJ2, enumC39936IxJ3, enumC39936IxJ4};
        A01 = enumC39936IxJArr;
        A00 = AbstractC269016z.A00(enumC39936IxJArr);
    }

    public EnumC39936IxJ(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, EnumC41571rt enumC41571rt3, String str, int i) {
        this.backgroundColor = enumC41571rt;
        this.textColor = enumC41571rt2;
        this.iconColor = enumC41571rt3;
    }

    public static EnumC39936IxJ valueOf(String str) {
        return (EnumC39936IxJ) Enum.valueOf(EnumC39936IxJ.class, str);
    }

    public static EnumC39936IxJ[] values() {
        return (EnumC39936IxJ[]) A01.clone();
    }
}
