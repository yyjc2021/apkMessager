package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5eV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC116935eV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC116935eV[] A01;
    public static final EnumC116935eV A02;
    public static final EnumC116935eV A03;
    public static final EnumC116935eV A04;
    public static final EnumC116935eV A05;
    public static final EnumC116935eV A06;
    public static final EnumC116935eV A07;
    public static final EnumC116935eV A08;
    public static final EnumC116935eV A09;
    public static final EnumC116935eV A0A;
    public static final EnumC116935eV A0B;
    public static final EnumC116935eV A0C;
    public static final EnumC116935eV A0D;
    public static final EnumC116935eV A0E;
    public static final EnumC116935eV A0F;
    public static final EnumC116935eV A0G;
    public static final EnumC116935eV A0H;

    static {
        EnumC116935eV enumC116935eV = new EnumC116935eV("MEMORY_NORMAL", 0);
        A07 = enumC116935eV;
        EnumC116935eV enumC116935eV2 = new EnumC116935eV("MEMORY_RED", 1);
        A08 = enumC116935eV2;
        EnumC116935eV enumC116935eV3 = new EnumC116935eV("MEMORY_YELLOW", 2);
        A09 = enumC116935eV3;
        EnumC116935eV enumC116935eV4 = new EnumC116935eV("THERMAL_NORMAL", 3);
        A0G = enumC116935eV4;
        EnumC116935eV enumC116935eV5 = new EnumC116935eV("SEVERE_THERMAL", 4);
        A0B = enumC116935eV5;
        EnumC116935eV enumC116935eV6 = new EnumC116935eV("BATTERY_THRESHOLD", 5);
        A03 = enumC116935eV6;
        EnumC116935eV enumC116935eV7 = new EnumC116935eV("LOW_BATTERY", 6);
        A06 = enumC116935eV7;
        EnumC116935eV enumC116935eV8 = new EnumC116935eV("BATTERY_NORMAL", 7);
        A02 = enumC116935eV8;
        EnumC116935eV enumC116935eV9 = new EnumC116935eV("STORAGE_GREEN", 8);
        A0D = enumC116935eV9;
        EnumC116935eV enumC116935eV10 = new EnumC116935eV("STORAGE_YELLOW", 9);
        A0F = enumC116935eV10;
        EnumC116935eV enumC116935eV11 = new EnumC116935eV("STORAGE_RED", 10);
        A0E = enumC116935eV11;
        EnumC116935eV enumC116935eV12 = new EnumC116935eV("FAST_SCROLL", 11);
        A05 = enumC116935eV12;
        EnumC116935eV enumC116935eV13 = new EnumC116935eV("SCROLL_SPEED_THRESHOLD", 12);
        A0A = enumC116935eV13;
        EnumC116935eV enumC116935eV14 = new EnumC116935eV("SMART_AUTOPLAY_ACTIONS", 13);
        A0C = enumC116935eV14;
        EnumC116935eV enumC116935eV15 = new EnumC116935eV("CELL", 14);
        A04 = enumC116935eV15;
        EnumC116935eV enumC116935eV16 = new EnumC116935eV("WIFI", 15);
        A0H = enumC116935eV16;
        EnumC116935eV[] enumC116935eVArr = {enumC116935eV, enumC116935eV2, enumC116935eV3, enumC116935eV4, enumC116935eV5, enumC116935eV6, enumC116935eV7, enumC116935eV8, enumC116935eV9, enumC116935eV10, enumC116935eV11, enumC116935eV12, enumC116935eV13, enumC116935eV14, enumC116935eV15, enumC116935eV16};
        A01 = enumC116935eVArr;
        A00 = AbstractC269016z.A00(enumC116935eVArr);
    }

    public EnumC116935eV(String str, int i) {
    }

    public static EnumC116935eV valueOf(String str) {
        return (EnumC116935eV) Enum.valueOf(EnumC116935eV.class, str);
    }

    public static EnumC116935eV[] values() {
        return (EnumC116935eV[]) A01.clone();
    }
}
