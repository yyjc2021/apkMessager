package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6sZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC146436sZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC146436sZ[] A01;
    public static final EnumC146436sZ A02;
    public static final EnumC146436sZ A03;
    public static final EnumC146436sZ A04;
    public static final EnumC146436sZ A05;
    public static final EnumC146436sZ A06;
    public static final EnumC146436sZ A07;
    public static final EnumC146436sZ A08;
    public static final EnumC146436sZ A09;
    public static final EnumC146436sZ A0A;

    static {
        EnumC146436sZ enumC146436sZ = new EnumC146436sZ("SEND", 0);
        A0A = enumC146436sZ;
        EnumC146436sZ enumC146436sZ2 = new EnumC146436sZ("FAVORITE", 1);
        A06 = enumC146436sZ2;
        EnumC146436sZ enumC146436sZ3 = new EnumC146436sZ("REMOVE_FROM_FAVORITES", 2);
        A08 = enumC146436sZ3;
        EnumC146436sZ enumC146436sZ4 = new EnumC146436sZ("AI_GOOD_RESPONSE_FEEDBACK", 3);
        A05 = enumC146436sZ4;
        EnumC146436sZ enumC146436sZ5 = new EnumC146436sZ("AI_BAD_RESPONSE_FEEDBACK", 4);
        A03 = enumC146436sZ5;
        EnumC146436sZ enumC146436sZ6 = new EnumC146436sZ("REPORT", 5);
        A09 = enumC146436sZ6;
        EnumC146436sZ enumC146436sZ7 = new EnumC146436sZ("REMOVE", 6);
        A07 = enumC146436sZ7;
        EnumC146436sZ enumC146436sZ8 = new EnumC146436sZ("AI_ANIMATE", 7);
        A02 = enumC146436sZ8;
        EnumC146436sZ enumC146436sZ9 = new EnumC146436sZ("AI_DEANIMATE", 8);
        A04 = enumC146436sZ9;
        EnumC146436sZ[] enumC146436sZArr = {enumC146436sZ, enumC146436sZ2, enumC146436sZ3, enumC146436sZ4, enumC146436sZ5, enumC146436sZ6, enumC146436sZ7, enumC146436sZ8, enumC146436sZ9};
        A01 = enumC146436sZArr;
        A00 = AbstractC269016z.A00(enumC146436sZArr);
    }

    public EnumC146436sZ(String str, int i) {
    }

    public static EnumC146436sZ valueOf(String str) {
        return (EnumC146436sZ) Enum.valueOf(EnumC146436sZ.class, str);
    }

    public static EnumC146436sZ[] values() {
        return (EnumC146436sZ[]) A01.clone();
    }
}
