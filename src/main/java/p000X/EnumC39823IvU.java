package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39823IvU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39823IvU[] A01;
    public static final EnumC39823IvU A02;
    public static final EnumC39823IvU A03;
    public static final EnumC39823IvU A04;
    public static final EnumC39823IvU A05;
    public static final EnumC39823IvU A06;
    public static final EnumC39823IvU A07;

    static {
        EnumC39823IvU enumC39823IvU = new EnumC39823IvU("ON_SURFACE", 0);
        A07 = enumC39823IvU;
        EnumC39823IvU enumC39823IvU2 = new EnumC39823IvU("ON_COLOR", 1);
        A02 = enumC39823IvU2;
        EnumC39823IvU enumC39823IvU3 = new EnumC39823IvU("ON_MEDIA", 2);
        A03 = enumC39823IvU3;
        EnumC39823IvU enumC39823IvU4 = new EnumC39823IvU("ON_OVERLAY", 3);
        A04 = enumC39823IvU4;
        EnumC39823IvU enumC39823IvU5 = new EnumC39823IvU("ON_OVERLAY_LIGHT", 4);
        A06 = enumC39823IvU5;
        EnumC39823IvU enumC39823IvU6 = new EnumC39823IvU("ON_OVERLAY_EXTRA_LIGHT", 5);
        A05 = enumC39823IvU6;
        EnumC39823IvU[] enumC39823IvUArr = {enumC39823IvU, enumC39823IvU2, enumC39823IvU3, enumC39823IvU4, enumC39823IvU5, enumC39823IvU6};
        A01 = enumC39823IvUArr;
        A00 = AbstractC269016z.A00(enumC39823IvUArr);
    }

    public EnumC39823IvU(String str, int i) {
    }

    public static EnumC39823IvU valueOf(String str) {
        return (EnumC39823IvU) Enum.valueOf(EnumC39823IvU.class, str);
    }

    public static EnumC39823IvU[] values() {
        return (EnumC39823IvU[]) A01.clone();
    }
}
