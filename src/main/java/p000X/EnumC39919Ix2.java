package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ix2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39919Ix2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39919Ix2[] A01;
    public static final EnumC39919Ix2 A02;
    public static final EnumC39919Ix2 A03;
    public static final EnumC39919Ix2 A04;
    public static final EnumC39919Ix2 A05;
    public final EnumC41571rt backgroundColor;
    public final EnumC41571rt iconTextColor;

    static {
        EnumC41571rt enumC41571rt = EnumC41571rt.A1m;
        EnumC41571rt enumC41571rt2 = EnumC41571rt.A1u;
        EnumC39919Ix2 enumC39919Ix2 = new EnumC39919Ix2(enumC41571rt, enumC41571rt2, "REGULAR", 0);
        A04 = enumC39919Ix2;
        EnumC41571rt enumC41571rt3 = EnumC41571rt.A29;
        EnumC39919Ix2 enumC39919Ix22 = new EnumC39919Ix2(enumC41571rt3, enumC41571rt2, "REGULAR_TRANSPARENT", 1);
        A05 = enumC39919Ix22;
        EnumC39919Ix2 enumC39919Ix23 = new EnumC39919Ix2(EnumC41571rt.A1R, EnumC41571rt.A1T, "HIGHLIGHTED", 2);
        A03 = enumC39919Ix23;
        EnumC39919Ix2 enumC39919Ix24 = new EnumC39919Ix2(enumC41571rt3, EnumC41571rt.A20, "FLAT", 3);
        A02 = enumC39919Ix24;
        EnumC39919Ix2[] enumC39919Ix2Arr = {enumC39919Ix2, enumC39919Ix22, enumC39919Ix23, enumC39919Ix24};
        A01 = enumC39919Ix2Arr;
        A00 = AbstractC269016z.A00(enumC39919Ix2Arr);
    }

    public EnumC39919Ix2(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, String str, int i) {
        this.backgroundColor = enumC41571rt;
        this.iconTextColor = enumC41571rt2;
    }

    public static EnumC39919Ix2 valueOf(String str) {
        return (EnumC39919Ix2) Enum.valueOf(EnumC39919Ix2.class, str);
    }

    public static EnumC39919Ix2[] values() {
        return (EnumC39919Ix2[]) A01.clone();
    }
}
