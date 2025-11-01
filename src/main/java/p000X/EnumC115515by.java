package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5by, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC115515by {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC115515by[] A01;
    public static final EnumC115515by A02;
    public static final EnumC115515by A03;
    public static final EnumC115515by A04;
    public static final EnumC115515by A05;
    public static final EnumC115515by A06;

    static {
        EnumC115515by enumC115515by = new EnumC115515by("UNDEFINED", 0);
        A06 = enumC115515by;
        EnumC115515by enumC115515by2 = new EnumC115515by("ULTRA_LOW_LATENCY", 1);
        A05 = enumC115515by2;
        EnumC115515by enumC115515by3 = new EnumC115515by("LOW_LATENCY", 2);
        A02 = enumC115515by3;
        EnumC115515by enumC115515by4 = new EnumC115515by("LOW_LATENCY_HUDDLE", 3);
        A03 = enumC115515by4;
        EnumC115515by enumC115515by5 = new EnumC115515by("REGULAR_LATENCY", 4);
        A04 = enumC115515by5;
        EnumC115515by[] enumC115515byArr = {enumC115515by, enumC115515by2, enumC115515by3, enumC115515by4, enumC115515by5};
        A01 = enumC115515byArr;
        A00 = AbstractC269016z.A00(enumC115515byArr);
    }

    public EnumC115515by(String str, int i) {
    }

    public static EnumC115515by valueOf(String str) {
        return (EnumC115515by) Enum.valueOf(EnumC115515by.class, str);
    }

    public static EnumC115515by[] values() {
        return (EnumC115515by[]) A01.clone();
    }
}
